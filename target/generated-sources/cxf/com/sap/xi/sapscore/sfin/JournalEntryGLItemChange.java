
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JournalEntryGLItemChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JournalEntryGLItemChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="MessageHeader" type="{http://sap.com/xi/SAPSCORE/SFIN}BusinessDocumentMessageHeader"/&gt;
 *         &lt;element name="ItemKey" type="{http://sap.com/xi/SAPSCORE/SFIN}ItemKey"/&gt;
 *         &lt;element name="DocumentItemTextChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DocumentItemTextChange" minOccurs="0"/&gt;
 *         &lt;element name="AssignmentReferenceChange" type="{http://sap.com/xi/SAPSCORE/SFIN}AssignmentReferenceChange" minOccurs="0"/&gt;
 *         &lt;element name="StateCentralBankPaymentReasonChange" type="{http://sap.com/xi/SAPSCORE/SFIN}StateCentralBankPaymentReasonChange" minOccurs="0"/&gt;
 *         &lt;element name="SupplyingCountryChange" type="{http://sap.com/xi/SAPSCORE/SFIN}SupplyingCountryChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference1IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference1IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference2IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference2IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference3IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference3IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentDifferenceReasonChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentDifferenceReasonChange" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JournalEntryGLItemChange", propOrder = {
    "messageHeader",
    "itemKey",
    "documentItemTextChange",
    "assignmentReferenceChange",
    "stateCentralBankPaymentReasonChange",
    "supplyingCountryChange",
    "reference1IDByBusinessPartnerChange",
    "reference2IDByBusinessPartnerChange",
    "reference3IDByBusinessPartnerChange",
    "paymentDifferenceReasonChange"
})
public class JournalEntryGLItemChange {

    @XmlElement(name = "MessageHeader", required = true)
    protected BusinessDocumentMessageHeader messageHeader;
    @XmlElement(name = "ItemKey", required = true)
    protected ItemKey itemKey;
    @XmlElement(name = "DocumentItemTextChange")
    protected DocumentItemTextChange documentItemTextChange;
    @XmlElement(name = "AssignmentReferenceChange")
    protected AssignmentReferenceChange assignmentReferenceChange;
    @XmlElement(name = "StateCentralBankPaymentReasonChange")
    protected StateCentralBankPaymentReasonChange stateCentralBankPaymentReasonChange;
    @XmlElement(name = "SupplyingCountryChange")
    protected SupplyingCountryChange supplyingCountryChange;
    @XmlElement(name = "Reference1IDByBusinessPartnerChange")
    protected Reference1IDByBusinessPartnerChange reference1IDByBusinessPartnerChange;
    @XmlElement(name = "Reference2IDByBusinessPartnerChange")
    protected Reference2IDByBusinessPartnerChange reference2IDByBusinessPartnerChange;
    @XmlElement(name = "Reference3IDByBusinessPartnerChange")
    protected Reference3IDByBusinessPartnerChange reference3IDByBusinessPartnerChange;
    @XmlElement(name = "PaymentDifferenceReasonChange")
    protected PaymentDifferenceReasonChange paymentDifferenceReasonChange;

    /**
     * Obtém o valor da propriedade messageHeader.
     * 
     * @return
     *     possible object is
     *     {@link BusinessDocumentMessageHeader }
     *     
     */
    public BusinessDocumentMessageHeader getMessageHeader() {
        return messageHeader;
    }

    /**
     * Define o valor da propriedade messageHeader.
     * 
     * @param value
     *     allowed object is
     *     {@link BusinessDocumentMessageHeader }
     *     
     */
    public void setMessageHeader(BusinessDocumentMessageHeader value) {
        this.messageHeader = value;
    }

    /**
     * Obtém o valor da propriedade itemKey.
     * 
     * @return
     *     possible object is
     *     {@link ItemKey }
     *     
     */
    public ItemKey getItemKey() {
        return itemKey;
    }

    /**
     * Define o valor da propriedade itemKey.
     * 
     * @param value
     *     allowed object is
     *     {@link ItemKey }
     *     
     */
    public void setItemKey(ItemKey value) {
        this.itemKey = value;
    }

    /**
     * Obtém o valor da propriedade documentItemTextChange.
     * 
     * @return
     *     possible object is
     *     {@link DocumentItemTextChange }
     *     
     */
    public DocumentItemTextChange getDocumentItemTextChange() {
        return documentItemTextChange;
    }

    /**
     * Define o valor da propriedade documentItemTextChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentItemTextChange }
     *     
     */
    public void setDocumentItemTextChange(DocumentItemTextChange value) {
        this.documentItemTextChange = value;
    }

    /**
     * Obtém o valor da propriedade assignmentReferenceChange.
     * 
     * @return
     *     possible object is
     *     {@link AssignmentReferenceChange }
     *     
     */
    public AssignmentReferenceChange getAssignmentReferenceChange() {
        return assignmentReferenceChange;
    }

    /**
     * Define o valor da propriedade assignmentReferenceChange.
     * 
     * @param value
     *     allowed object is
     *     {@link AssignmentReferenceChange }
     *     
     */
    public void setAssignmentReferenceChange(AssignmentReferenceChange value) {
        this.assignmentReferenceChange = value;
    }

    /**
     * Obtém o valor da propriedade stateCentralBankPaymentReasonChange.
     * 
     * @return
     *     possible object is
     *     {@link StateCentralBankPaymentReasonChange }
     *     
     */
    public StateCentralBankPaymentReasonChange getStateCentralBankPaymentReasonChange() {
        return stateCentralBankPaymentReasonChange;
    }

    /**
     * Define o valor da propriedade stateCentralBankPaymentReasonChange.
     * 
     * @param value
     *     allowed object is
     *     {@link StateCentralBankPaymentReasonChange }
     *     
     */
    public void setStateCentralBankPaymentReasonChange(StateCentralBankPaymentReasonChange value) {
        this.stateCentralBankPaymentReasonChange = value;
    }

    /**
     * Obtém o valor da propriedade supplyingCountryChange.
     * 
     * @return
     *     possible object is
     *     {@link SupplyingCountryChange }
     *     
     */
    public SupplyingCountryChange getSupplyingCountryChange() {
        return supplyingCountryChange;
    }

    /**
     * Define o valor da propriedade supplyingCountryChange.
     * 
     * @param value
     *     allowed object is
     *     {@link SupplyingCountryChange }
     *     
     */
    public void setSupplyingCountryChange(SupplyingCountryChange value) {
        this.supplyingCountryChange = value;
    }

    /**
     * Obtém o valor da propriedade reference1IDByBusinessPartnerChange.
     * 
     * @return
     *     possible object is
     *     {@link Reference1IDByBusinessPartnerChange }
     *     
     */
    public Reference1IDByBusinessPartnerChange getReference1IDByBusinessPartnerChange() {
        return reference1IDByBusinessPartnerChange;
    }

    /**
     * Define o valor da propriedade reference1IDByBusinessPartnerChange.
     * 
     * @param value
     *     allowed object is
     *     {@link Reference1IDByBusinessPartnerChange }
     *     
     */
    public void setReference1IDByBusinessPartnerChange(Reference1IDByBusinessPartnerChange value) {
        this.reference1IDByBusinessPartnerChange = value;
    }

    /**
     * Obtém o valor da propriedade reference2IDByBusinessPartnerChange.
     * 
     * @return
     *     possible object is
     *     {@link Reference2IDByBusinessPartnerChange }
     *     
     */
    public Reference2IDByBusinessPartnerChange getReference2IDByBusinessPartnerChange() {
        return reference2IDByBusinessPartnerChange;
    }

    /**
     * Define o valor da propriedade reference2IDByBusinessPartnerChange.
     * 
     * @param value
     *     allowed object is
     *     {@link Reference2IDByBusinessPartnerChange }
     *     
     */
    public void setReference2IDByBusinessPartnerChange(Reference2IDByBusinessPartnerChange value) {
        this.reference2IDByBusinessPartnerChange = value;
    }

    /**
     * Obtém o valor da propriedade reference3IDByBusinessPartnerChange.
     * 
     * @return
     *     possible object is
     *     {@link Reference3IDByBusinessPartnerChange }
     *     
     */
    public Reference3IDByBusinessPartnerChange getReference3IDByBusinessPartnerChange() {
        return reference3IDByBusinessPartnerChange;
    }

    /**
     * Define o valor da propriedade reference3IDByBusinessPartnerChange.
     * 
     * @param value
     *     allowed object is
     *     {@link Reference3IDByBusinessPartnerChange }
     *     
     */
    public void setReference3IDByBusinessPartnerChange(Reference3IDByBusinessPartnerChange value) {
        this.reference3IDByBusinessPartnerChange = value;
    }

    /**
     * Obtém o valor da propriedade paymentDifferenceReasonChange.
     * 
     * @return
     *     possible object is
     *     {@link PaymentDifferenceReasonChange }
     *     
     */
    public PaymentDifferenceReasonChange getPaymentDifferenceReasonChange() {
        return paymentDifferenceReasonChange;
    }

    /**
     * Define o valor da propriedade paymentDifferenceReasonChange.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentDifferenceReasonChange }
     *     
     */
    public void setPaymentDifferenceReasonChange(PaymentDifferenceReasonChange value) {
        this.paymentDifferenceReasonChange = value;
    }

}
