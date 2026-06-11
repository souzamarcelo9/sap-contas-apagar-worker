package com.paytrack.integration.model;

import java.util.Objects;

public class DocumentoCompensacao {
    private String companyCode;
    private String accountingDocument;
    private String fiscalYear;
    private String clearingAccountingDocument;

    public DocumentoCompensacao(String companyCode, String accountingDocument, String fiscalYear, String clearingAccountingDocument) {
        this.companyCode = companyCode;
        this.accountingDocument = accountingDocument;
        this.fiscalYear = fiscalYear;
        this.clearingAccountingDocument = clearingAccountingDocument;
    }

    // Getters e Setters
    public String getCompanyCode() { return companyCode; }
    public String getAccountingDocument() { return accountingDocument; }
    public String getFiscalYear() { return fiscalYear; }
    public String getClearingAccountingDocument() { return clearingAccountingDocument; }

    // Equals e HashCode estruturados para o .distinct() do Stream funcionar (De-duplicação)
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        DocumentoCompensacao that = (DocumentoCompensacao) o;
        return Objects.equals(companyCode, that.companyCode) &&
               Objects.equals(accountingDocument, that.accountingDocument) &&
               Objects.equals(fiscalYear, that.fiscalYear);
    }

    @Override
    public int hashCode() {
        return Objects.hash(companyCode, accountingDocument, fiscalYear);
    }
}