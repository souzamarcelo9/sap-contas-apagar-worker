
package com.sap.xi.sapscore.sfin;

import java.math.BigDecimal;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;


/**
 * <p>Classe Java de ItemKey complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="ItemKey"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="AccountingDocument" type="{http://sap.com/xi/SAPSCORE/SFIN}AccountingDocument"/&gt;
 *         &lt;element name="CompanyCode" type="{http://sap.com/xi/SAPSCORE/SFIN}CompanyCodeID"/&gt;
 *         &lt;element name="FiscalYear" type="{http://sap.com/xi/SAPSCORE/SFIN}FiscalYearID"/&gt;
 *         &lt;element name="AccountingDocumentItemID" type="{http://sap.com/xi/SAPSCORE/SFIN}AccountingDocumentItemID"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ItemKey", propOrder = {
    "accountingDocument",
    "companyCode",
    "fiscalYear",
    "accountingDocumentItemID"
})
public class ItemKey {

    @XmlElement(name = "AccountingDocument", required = true)
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    @XmlSchemaType(name = "token")
    protected String accountingDocument;
    @XmlElement(name = "CompanyCode", required = true)
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    @XmlSchemaType(name = "token")
    protected String companyCode;
    @XmlElement(name = "FiscalYear", required = true)
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    @XmlSchemaType(name = "token")
    protected String fiscalYear;
    @XmlElement(name = "AccountingDocumentItemID", required = true)
    protected BigDecimal accountingDocumentItemID;

    /**
     * Obtém o valor da propriedade accountingDocument.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getAccountingDocument() {
        return accountingDocument;
    }

    /**
     * Define o valor da propriedade accountingDocument.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setAccountingDocument(String value) {
        this.accountingDocument = value;
    }

    /**
     * Obtém o valor da propriedade companyCode.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getCompanyCode() {
        return companyCode;
    }

    /**
     * Define o valor da propriedade companyCode.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setCompanyCode(String value) {
        this.companyCode = value;
    }

    /**
     * Obtém o valor da propriedade fiscalYear.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFiscalYear() {
        return fiscalYear;
    }

    /**
     * Define o valor da propriedade fiscalYear.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setFiscalYear(String value) {
        this.fiscalYear = value;
    }

    /**
     * Obtém o valor da propriedade accountingDocumentItemID.
     * 
     * @return
     *     possible object is
     *     {@link BigDecimal }
     *     
     */
    public BigDecimal getAccountingDocumentItemID() {
        return accountingDocumentItemID;
    }

    /**
     * Define o valor da propriedade accountingDocumentItemID.
     * 
     * @param value
     *     allowed object is
     *     {@link BigDecimal }
     *     
     */
    public void setAccountingDocumentItemID(BigDecimal value) {
        this.accountingDocumentItemID = value;
    }

}
