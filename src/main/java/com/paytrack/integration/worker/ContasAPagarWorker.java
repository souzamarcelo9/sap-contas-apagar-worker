package com.paytrack.integration.worker;

import java.math.BigDecimal;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.json.JSONArray;
import org.json.JSONObject;

import com.paytrack.integration.model.DocumentoCompensacao;
import com.sap.xi.sapscore.sfin.BusinessDocumentMessageHeader;
import com.sap.xi.sapscore.sfin.BusinessDocumentMessageID;
import com.sap.xi.sapscore.sfin.DocumentHeaderTextChange;
import com.sap.xi.sapscore.sfin.DocumentItemTextChange;
import com.sap.xi.sapscore.sfin.ItemKey;
import com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestMsg;
import com.sap.xi.sapscore.sfin.JournalEntryDebtorCreditorItemChange;
import com.sap.xi.sapscore.sfin.JournalEntryGLItemChange;
import com.sap.xi.sapscore.sfin.JournalEntryHeaderChange;
import com.sap.xi.sapscore.sfin.JournalEntryHeaderReference;

import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;

public class ContasAPagarWorker {

	private static final String ODATA_URL = "https://my423731-api.s4hana.cloud.sap/sap/opu/odata/sap/API_OPLACCTGDOCITEMCUBE_SRV/A_OperationalAcctgDocItemCube";
    private static final String AUTH_HEADER_FIXO = "Basic VVNFUl9URVNURVI6JEppNDZKfWFlMiRdRitFQnBGditzRSNKLS9sWUByLzl6cWlSUE04aA==";

    public static void main(String[] args) {
    	
        ContasAPagarWorker worker = new ContasAPagarWorker();
        
        try {
            System.out.println("--- [ETAPA 1] Buscando pagamentos (KZ/ZP) do dia e agrupando linhas ---");
            
            Map<DocumentoCompensacao, List<ItemLancamento>> documentosAgrupados = worker.consultarPagamentosDoDia();
            System.out.println("Encontrados " + documentosAgrupados.size() + " documentos únicos para processar.");

            for (Map.Entry<DocumentoCompensacao, List<ItemLancamento>> entry : documentosAgrupados.entrySet()) {
                DocumentoCompensacao pag = entry.getKey();
                List<ItemLancamento> linhasDoDocumento = entry.getValue();

                System.out.println("\n------------------------------------------------------------");
                System.out.println("Processando Doc Compensacao: " + pag.getAccountingDocument() + " | Linhas encontradas: " + linhasDoDocumento);

                System.out.println("--- [ETAPA 2] Buscando texto no documento de origem: " + pag.getClearingAccountingDocument());
                String textoOrigem = worker.obterTextoOrigem(pag.getCompanyCode(), pag.getClearingAccountingDocument(), pag.getFiscalYear());
                System.out.println("Texto encontrado na origem: \"" + textoOrigem + "\"");

                System.out.println("--- [ETAPA 3] Atualizando as " + linhasDoDocumento.size() + " linhas via SOAP (WS-RM) ---");
                worker.atualizarDocumentoCompensacao(pag, linhasDoDocumento, textoOrigem);
                System.out.println("Doc " + pag.getAccountingDocument() + " enviado para atualização com sucesso.");
            }

            System.out.println("\n--- Fim do processamento diário com sucesso! ---");

        } catch (Exception e) {
            System.err.println("Erro crítico na execução do Worker:");
            e.printStackTrace();
        }
    }

 // ETAPA 1: Busca KZ/ZP trazendo os itens, tipos de conta e agrupando pelo seu Modelo
    public Map<DocumentoCompensacao, List<ItemLancamento>> consultarPagamentosDoDia() throws Exception {
        OkHttpClient client = new OkHttpClient();
        List<JSONObject> listaBruta = new ArrayList<>();

        String dataAtual = java.time.LocalDate.now().toString(); 
        
        String filter = String.format(
            "(AccountingDocumentType eq 'KZ' or AccountingDocumentType eq 'ZP') " +
            "and CompanyCode eq 'BR01' " +
            "and PostingDate eq datetime'%sT00:00:00'", dataAtual);
        
        // ADICIONADO: FinancialAccountType no select para sabermos se é K (Fornecedor) ou S (Banco)
        String url = ODATA_URL + "?$filter=" + URLEncoder.encode(filter, StandardCharsets.UTF_8) + "&$select=AccountingDocument,CompanyCode,FiscalYear,ClearingAccountingDocument,AccountingDocumentItem,FinancialAccountType";

        Request request = new Request.Builder()
                .url(url)
                .addHeader("Authorization", AUTH_HEADER_FIXO)
                .addHeader("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) throw new RuntimeException("Erro OData Etapa 1: " + response.code());
            
            JSONObject json = new JSONObject(response.body().string());
            JSONArray results = json.getJSONObject("d").getJSONArray("results");

            for (int i = 0; i < results.length(); i++) {
                JSONObject obj = results.getJSONObject(i);
                if (!obj.isNull("AccountingDocument") && !obj.getString("AccountingDocument").isEmpty()) {
                    listaBruta.add(obj);
                }
            }
        }

        // Agrupa mapeando para o nosso POJO de Item contendo a linha e o tipo de conta real do SAP
        return listaBruta.stream().collect(Collectors.groupingBy(
            obj -> new DocumentoCompensacao(
                obj.getString("CompanyCode"),
                obj.getString("AccountingDocument"),
                obj.getString("FiscalYear"),
                obj.getString("ClearingAccountingDocument")
            ),
            Collectors.mapping(
                obj -> new ItemLancamento(obj.getString("AccountingDocumentItem"), obj.getString("FinancialAccountType")),
                Collectors.toList()
            )
        ));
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
                .addHeader("Authorization", AUTH_HEADER_FIXO)
                .addHeader("Accept", "application/json")
                .build();

        try (Response response = client.newCall(request).execute()) {
            if (response.isSuccessful()) {
                JSONObject json = new JSONObject(response.body().string());
                JSONArray MathResults = json.getJSONObject("d").getJSONArray("results");
                if (MathResults.length() > 0) {
                	System.out.println("Encontrado documento de origem: " + MathResults.getJSONObject(0).getString("AccountingDocument"));
                    return MathResults.getJSONObject(0).getString("DocumentItemText");
                }
            }
        }
        return "Ref. Auto Pgto Doc: " + docOrigem;
    }

    // ETAPA 3: SOAP modificado para processar a lista dinâmica de linhas do documento
    public void atualizarDocumentoCompensacao(DocumentoCompensacao pag, List<ItemLancamento> linhas, String novoTexto) throws Exception {
    	
        javax.xml.namespace.QName qname = new javax.xml.namespace.QName("http://sap.com/xi/SAPSCORE/SFIN", "service");
        java.net.URL wsdlURL = ContasAPagarWorker.class.getClassLoader().getResource("JOURNALENTRYBULKCHANGEREQUEST.wsdl");
        
        jakarta.xml.ws.Service service = jakarta.xml.ws.Service.create(wsdlURL, qname);
        
        com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestIn port = service.getPort(
            new javax.xml.namespace.QName("http://sap.com/xi/SAPSCORE/SFIN", "binding"),
            com.sap.xi.sapscore.sfin.JournalEntryBulkChangeRequestIn.class
        );
        
        org.apache.cxf.endpoint.Client cxfClient = org.apache.cxf.frontend.ClientProxy.getClient(port);
        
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
        
        java.util.Map<String, Object> requestContext = ((jakarta.xml.ws.BindingProvider) port).getRequestContext();
        requestContext.put(jakarta.xml.ws.BindingProvider.ENDPOINT_ADDRESS_PROPERTY, "https://my423731-api.s4hana.cloud.sap/sap/bc/srt/scs_ext/sap/journalentrybulkchangerequest_");             

        java.util.Map<String, java.util.List<String>> headers = new java.util.HashMap<>();
        headers.put("Authorization", java.util.Arrays.asList(AUTH_HEADER_FIXO));
        requestContext.put(org.apache.cxf.message.Message.PROTOCOL_HEADERS, headers);

        org.apache.cxf.transport.Conduit conduit = cxfClient.getConduit();
        
        java.util.GregorianCalendar gCal = new java.util.GregorianCalendar();
        gCal.setTime(new java.util.Date());
        gCal.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
        javax.xml.datatype.XMLGregorianCalendar creationDateTime = 
            javax.xml.datatype.DatatypeFactory.newInstance().newXMLGregorianCalendar(gCal);

        JournalEntryBulkChangeRequestMsg msg = new JournalEntryBulkChangeRequestMsg();                 
        
        // HEADER 1: Header Principal da Mensagem
        BusinessDocumentMessageHeader msgHeaderMain = new BusinessDocumentMessageHeader();
        BusinessDocumentMessageID idMain = new BusinessDocumentMessageID();
        idMain.setValue("MSG_BRQ_WORKER_" + java.util.UUID.randomUUID().toString().substring(0, 8));
        msgHeaderMain.setID(idMain);
        msgHeaderMain.setCreationDateTime(creationDateTime);
        msg.setMessageHeader(msgHeaderMain);

        // Header do Documento
        JournalEntryHeaderChange jeHeader = new JournalEntryHeaderChange();
        
        // HEADER 2: Header do Bloco JournalEntryHeader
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

        //DocumentHeaderTextChange docTextChange = new DocumentHeaderTextChange();
        //docTextChange.setDocumentHeaderText("Alterado via API");
        //docTextChange.setFieldValueChangeIsRequested(true);
        //jeHeader.setDocumentHeaderTextChange(docTextChange);
        //msg.getJournalEntryHeader().add(jeHeader);

     // LOOP DINÂMICO BASEADO NO FINANCIAL ACCOUNT TYPE (100% ASSERTIVO)
        int contador = 1;
        for (ItemLancamento item : linhas) {
            
            BigDecimal linhaFormatada = new BigDecimal(item.getLinha()).setScale(5);
            String tipoConta = item.getTipoConta(); // 'K' ou 'S'

            if ("K".equalsIgnoreCase(tipoConta)) {
                // Se for conta de Fornecedor (Tipo K), joga no bloco DebtorCreditorItem
                JournalEntryDebtorCreditorItemChange itemCredor = new JournalEntryDebtorCreditorItemChange();
                
                BusinessDocumentMessageHeader msgHeaderItm = new BusinessDocumentMessageHeader();
                BusinessDocumentMessageID idItm = new BusinessDocumentMessageID();
                idItm.setValue("ITM_CRED_" + contador + "_" + java.util.UUID.randomUUID().toString().substring(0, 5));
                msgHeaderItm.setID(idItm);
                msgHeaderItm.setCreationDateTime(creationDateTime);
                itemCredor.setMessageHeader(msgHeaderItm);
                
                ItemKey keyCredor = new ItemKey();
                keyCredor.setAccountingDocument(pag.getAccountingDocument());
                keyCredor.setCompanyCode(pag.getCompanyCode());
                keyCredor.setFiscalYear(pag.getFiscalYear());
                keyCredor.setAccountingDocumentItemID(linhaFormatada);
                itemCredor.setItemKey(keyCredor);

                DocumentItemTextChange textChangeCredor = new DocumentItemTextChange();
                textChangeCredor.setDocumentItemText(novoTexto);
                textChangeCredor.setFieldValueChangeIsRequested(true);
                itemCredor.setDocumentItemTextChange(textChangeCredor);
                
                msg.getJournalEntryDebtorCreditorItem().add(itemCredor);
                
            } else if ("S".equalsIgnoreCase(tipoConta)) {
                // Se for conta de Razão/Banco (Tipo S), joga no bloco GLItem
                JournalEntryGLItemChange itemGL = new JournalEntryGLItemChange();
                
                BusinessDocumentMessageHeader msgHeaderGL = new BusinessDocumentMessageHeader();
                BusinessDocumentMessageID idGL = new BusinessDocumentMessageID();
                idGL.setValue("ITM_GL_" + contador + "_" + java.util.UUID.randomUUID().toString().substring(0, 5));
                msgHeaderGL.setID(idGL);
                msgHeaderGL.setCreationDateTime(creationDateTime);
                itemGL.setMessageHeader(msgHeaderGL);
                
                ItemKey keyGL = new ItemKey();
                keyGL.setAccountingDocument(pag.getAccountingDocument());
                keyGL.setCompanyCode(pag.getCompanyCode());
                keyGL.setFiscalYear(pag.getFiscalYear());
                keyGL.setAccountingDocumentItemID(linhaFormatada);
                itemGL.setItemKey(keyGL);

                DocumentItemTextChange textChangeGL = new DocumentItemTextChange();
                textChangeGL.setDocumentItemText(novoTexto);
                textChangeGL.setFieldValueChangeIsRequested(true);
                itemGL.setDocumentItemTextChange(textChangeGL);
                
                msg.getJournalEntryGLItem().add(itemGL);
            }
            
            contador++;
        }

        // Disparo final para o barramento assíncrono
        port.journalEntryBulkChangeRequestIn(msg);
    }
    
 // Classe auxiliar para mapear as linhas com seus respectivos tipos de conta
    public static class ItemLancamento {
        private String linha;            // ex: "1", "2"
        private String tipoConta;        // ex: "K" (Fornecedor), "S" (Banco)

        public ItemLancamento(String linha, String tipoConta) {
            this.linha = linha;
            this.tipoConta = tipoConta;
        }
        public String getLinha() { return linha; }
        public String getTipoConta() { return tipoConta; }
    }
}
