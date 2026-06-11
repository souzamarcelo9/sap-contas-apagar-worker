package com.paytrack.integration.worker;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;

import com.paytrack.integration.model.DocumentoCompensacao;
// Imports das classes geradas pelo CXF (Ajuste o pacote se necessário baseado no target)
import com.sap.xi.sapscore.sfin.BusinessDocumentMessageHeader;
import com.sap.xi.sapscore.sfin.BusinessDocumentMessageID;
import com.sap.xi.sapscore.sfin.DocumentHeaderTextChange;
import com.sap.xi.sapscore.sfin.DocumentItemTextChange;
import com.sap.xi.sapscore.sfin.ItemKey;
import com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestIn;
import com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestMsg;
import com.sap.xi.sapscore.sfin.JournalEntryDebtorCreditorItemChange;
import com.sap.xi.sapscore.sfin.JournalEntryGLItemChange;
import com.sap.xi.sapscore.sfin.JournalEntryHeaderChange;
import com.sap.xi.sapscore.sfin.JournalEntryHeaderReference;
import com.sap.xi.sapscore.sfin.UUID;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ContasAPagarWorker {

	private static final String ODATA_URL = "https://my423731-api.s4hana.cloud.sap/sap/opu/odata/sap/API_OPLACCTGDOCITEMCUBE_SRV/A_OperationalAcctgDocItemCube";
    private static final String AUTH_HEADER = "Basic VVNFUl9URVNURVI6JEppNDZKfWFlMiRdRitFQnBGditzRSNKLS9sWUByLzl6cWlSUE04aA==";

    public static void main(String[] args) {
    	
        ContasAPagarWorker worker = new ContasAPagarWorker();
        
        try {
            System.out.println("--- [ETAPA 1] Buscando pagamentos (KZ/ZP) do dia sem texto ---");
            List<DocumentoCompensacao> pagamentos = worker.consultarPagamentosDoDia();
            System.out.println("Encontrados " + pagamentos.size() + " documentos para processar.");

            for (DocumentoCompensacao pag : pagamentos) {
                System.out.println("\nProcessando Doc Compensacao: " + pag.getAccountingDocument());

                System.out.println("--- [ETAPA 2] Buscando texto no documento de origem: " + pag.getClearingAccountingDocument());
                String textoOrigem = worker.obterTextoOrigem(pag.getCompanyCode(), pag.getClearingAccountingDocument(), pag.getFiscalYear());
                
                System.out.println("Texto encontrado na origem: \"" + textoOrigem + "\"");

                System.out.println("--- [ETAPA 3] Atualizando linhas do documento via SOAP (WS-RM) ---");
                worker.atualizarDocumentoCompensacao(pag, textoOrigem);
                System.out.println("Doc " + pag.getAccountingDocument() + " enviado para atualização com sucesso.");
            }

        } catch (Exception e) {
            System.err.println("Erro crítico na execução do Worker:");
            e.printStackTrace();
        }
    }

    // ETAPA 1: Busca KZ e ZP sem texto
    public List<DocumentoCompensacao> consultarPagamentosDoDia() throws Exception {
    	List<DocumentoCompensacao> lista = new ArrayList<>();
        OkHttpClient client = new OkHttpClient();

        // 1. Defina o usuário e senha reais 
        String usuarioSap = "USER_TESTER"; 
        String senhaSap = "$Ji46J}ae2$]R+EBpFv+sE#J-/lY@r/9zqiRPM8hh";

        // 2. O próprio OkHttp gera o hash Base64 correto para você
        String credential = okhttp3.Credentials.basic(usuarioSap, senhaSap);

        String dataAtual = "2026-02-24"; 
        String filter = String.format(
            "(AccountingDocumentType eq 'KZ' or AccountingDocumentType eq 'ZP') " +
            "and CompanyCode eq 'BR01' and AccountingDocument eq '2000000077' and FiscalYear eq '2026'  " +
            "and PostingDate eq datetime'%sT00:00:00'", dataAtual);
        
        String url = ODATA_URL + "?$filter=" + URLEncoder.encode(filter, StandardCharsets.UTF_8) + "&$select=AccountingDocument,CompanyCode,FiscalYear,ClearingAccountingDocument";
        //String url = ODATA_URL + "?$filter=" + URLEncoder.encode(filter, StandardCharsets.UTF_8) + "&$select=AccountingDocument,CompanyCode,FiscalYear,ClearingJournalEntry";

        // 3. Injeta a credencial gerada automaticamente
        Request request = new Request.Builder()
                .url(url)
                .addHeader("Authorization", "Basic VVNFUl9URVNURVI6JEppNDZKfWFlMiRdRitFQnBGditzRSNKLS9sWUByLzl6cWlSUE04aA==") // <--- Usando a credencial dinâmica aqui
                .addHeader("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new RuntimeException("Erro OData Etapa 1: " + response.code());
            
            JSONObject json = new JSONObject(response.body().string());
            JSONArray results = json.getJSONObject("d").getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject obj = results.getJSONObject(i);
                if (!obj.isNull("ClearingAccountingDocument") && !obj.getString("ClearingAccountingDocument").isEmpty()) {
                    lista.add(new DocumentoCompensacao(
                        obj.getString("CompanyCode"),
                        obj.getString("AccountingDocument"),
                        obj.getString("FiscalYear"),
                        obj.getString("ClearingAccountingDocument")
                    ));
                }
            }
        }
        return lista.stream().distinct().collect(Collectors.toList());
    }

    // ETAPA 2: Busca texto do documento original (AUGBL)
    public String obterTextoOrigem(String companyCode, String docOrigem, String fiscalYear) throws Exception {
        OkHttpClient client = new OkHttpClient();

        String filter = String.format(
            "ClearingAccountingDocument eq '%s' and CompanyCode eq '%s' and FiscalYear eq '%s' and DocumentItemText ne '' "
            + "and AccountingDocumentType ne 'ZP' and AccountingDocumentType ne 'KZ' "
            + "and AccountingDocumentType ne 'KA'",
            docOrigem, companyCode, fiscalYear);

        String url = ODATA_URL + "?$filter=" + URLEncoder.encode(filter, StandardCharsets.UTF_8) + "&$top=1&$select=DocumentItemText,AccountingDocument";

        Request request = new Request.Builder()
                .url(url)
                .addHeader("Authorization", AUTH_HEADER)
                .addHeader("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                JSONObject json = new JSONObject(response.body().string());
                JSONArray results = json.getJSONObject("d").getJSONArray("results");
                if (results.length() > 0) {
                	System.out.println("Encontrado documento: " + results.getJSONObject(0).getString("AccountingDocument"));
                    return results.getJSONObject(0).getString("DocumentItemText");
                }
            }
        }
        return "Ref. Auto Pgto Doc: " + docOrigem; // Fallback se a origem não tiver texto
    }

    // ETAPA 3: Envia o SOAP usando as classes do CXF que você acabou de gerar
    public void atualizarDocumentoCompensacao(DocumentoCompensacao pag, String novoTexto) throws Exception {
        
        // 1. Inicialização do serviço JAX-WS
        javax.xml.namespace.QName qname = new javax.xml.namespace.QName("http://sap.com/xi/SAPSCORE/SFIN", "service");
        java.net.URL wsdlURL = ContasAPagarWorker.class.getClassLoader().getResource("JOURNALENTRYBULKCHANGEREQUEST.wsdl");
        
        jakarta.xml.ws.Service service = jakarta.xml.ws.Service.create(wsdlURL, qname);
        
        com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestIn port = service.getPort(
            new javax.xml.namespace.QName("http://sap.com/xi/SAPSCORE/SFIN", "binding"),
            com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestIn.class
        );
        
        org.apache.cxf.endpoint.Client cxfClient = org.apache.cxf.frontend.ClientProxy.getClient(port);
        
        // 2. Configuração do barramento WS-RM e WS-Addressing
        org.apache.cxf.ws.rm.RMManager rmManager = cxfClient.getBus().getExtension(org.apache.cxf.ws.rm.RMManager.class);
        if (rmManager == null) {
            rmManager = new org.apache.cxf.ws.rm.RMManager();
            rmManager.setBus(cxfClient.getBus());
            cxfClient.getBus().setExtension(rmManager, org.apache.cxf.ws.rm.RMManager.class);
        }

        cxfClient.getOutInterceptors().add(new org.apache.cxf.ws.addressing.soap.MAPCodec());
        cxfClient.getOutInterceptors().add(new org.apache.cxf.ws.addressing.MAPAggregator());

        org.apache.cxf.ws.rm.RMOutInterceptor rmOut = new org.apache.cxf.ws.rm.RMOutInterceptor();
        rmOut.setBus(cxfClient.getBus());
        cxfClient.getOutInterceptors().add(rmOut);
        
        // 3. Configuração do contexto HTTP e URL do Tenant
        java.util.Map<String, Object> requestContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
        requestContext.put(jakarta.xml.ws.BindingProvider.ENDPOINT_ADDRESS_PROPERTY, "https://my423731-api.s4hana.cloud.sap/sap/bc/srt/scs_ext/sap/journalentrybulkchangerequest_");             

        // 4. Injeção manual do cabeçalho Authorization
        java.util.Map<String, java.util.List<String>> headers = new java.util.HashMap<>();
        headers.put("Authorization", java.util.Arrays.asList("Basic VVNFUl9URVNURVI6JEppNDZKfWFlMiRdRitFQnBGditzRSNKLS9sWUByLzl6cWlSUE04aA=="));
        requestContext.put(org.apache.cxf.message.Message.PROTOCOL_HEADERS, headers);

        org.apache.cxf.transport.Conduit conduit = cxfClient.getConduit();
        
        // Fábrica para criar a data no formato XML correto
        java.util.GregorianCalendar gCal = new java.util.GregorianCalendar();
        gCal.setTime(new java.util.Date());
        gCal.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        javax.xml.datatype.XMLGregorianCalendar creationDateTime = 
            javax.xml.datatype.DatatypeFactory.newInstance().newXMLGregorianCalendar(gCal);

        // 5. Montagem do Objeto Principal (Request SOAP)
        JournalEntryBulkChangeRequestMsg msg = new JournalEntryBulkChangeRequestMsg();                 
        
        // ---> HEADER 1: Header Principal da Mensagem
        BusinessDocumentMessageHeader msgHeaderMain = new BusinessDocumentMessageHeader();
        BusinessDocumentMessageID idMain = new BusinessDocumentMessageID();
        idMain.setValue("MSG_MARCELO_WORKER_" + java.util.UUID.randomUUID().toString().substring(0, 8));
        msgHeaderMain.setID(idMain);
        msgHeaderMain.setCreationDateTime(creationDateTime);
        msg.setMessageHeader(msgHeaderMain);

        // 6. Definição do Documento (Cabeçalho)
        JournalEntryHeaderChange jeHeader = new JournalEntryHeaderChange();
        
        // ---> HEADER 2: Header do Bloco JournalEntryHeader (O que estava faltando!)
        BusinessDocumentMessageHeader msgHeaderHdr = new BusinessDocumentMessageHeader();
        BusinessDocumentMessageID idHdr = new BusinessDocumentMessageID();
        idHdr.setValue("HDR_CHANGE_" + java.util.UUID.randomUUID().toString().substring(0, 8));
        msgHeaderHdr.setID(idHdr);
        msgHeaderHdr.setCreationDateTime(creationDateTime);
        jeHeader.setMessageHeader(msgHeaderHdr);
        
        JournalEntryHeaderReference key = new JournalEntryHeaderReference();
        key.setAccountingDocument(pag.getAccountingDocument());
        key.setCompanyCode(pag.getCompanyCode());
        key.setFiscalYear(pag.getFiscalYear());
        jeHeader.setHeaderKey(key);

        DocumentHeaderTextChange docTextChange = new DocumentHeaderTextChange();
        docTextChange.setDocumentHeaderText("Alterado via API");
        docTextChange.setFieldValueChangeIsRequested(true);
        jeHeader.setDocumentHeaderTextChange(docTextChange);
        msg.getJournalEntryHeader().add(jeHeader);

        // 7. Linha 001: Linha de Parceiro/Fornecedor (DebtorCreditorItem)
        JournalEntryDebtorCreditorItemChange itemCredor = new JournalEntryDebtorCreditorItemChange();
        
        // ---> HEADER 3: Header do Bloco DebtorCreditorItem
        BusinessDocumentMessageHeader msgHeaderItm = new BusinessDocumentMessageHeader();
        BusinessDocumentMessageID idItm = new BusinessDocumentMessageID();
        idItm.setValue("ITM_CHANGE_" + java.util.UUID.randomUUID().toString().substring(0, 8));
        msgHeaderItm.setID(idItm);
        msgHeaderItm.setCreationDateTime(creationDateTime);
        itemCredor.setMessageHeader(msgHeaderItm);
        
        ItemKey keyCredor = new ItemKey();
        keyCredor.setAccountingDocument(pag.getAccountingDocument());
        keyCredor.setCompanyCode(pag.getCompanyCode());
        keyCredor.setFiscalYear(pag.getFiscalYear());
        // Alinhando o ID da linha com precisão decimal para o banco SAP (000001)
        keyCredor.setAccountingDocumentItemID(new BigDecimal("1.00000").setScale(5));
        itemCredor.setItemKey(keyCredor);

        DocumentItemTextChange textChangeCredor = new DocumentItemTextChange();
        textChangeCredor.setDocumentItemText("TESTE_SOAP" +novoTexto);
        textChangeCredor.setFieldValueChangeIsRequested(true);
        itemCredor.setDocumentItemTextChange(textChangeCredor);
        msg.getJournalEntryDebtorCreditorItem().add(itemCredor);

        // 8. Disparo definitivo do WebService
        port.journalEntryBulkChangeRequestIn(msg);
    }
}