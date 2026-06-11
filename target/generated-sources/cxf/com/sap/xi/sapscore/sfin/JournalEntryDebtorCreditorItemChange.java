
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JournalEntryDebtorCreditorItemChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JournalEntryDebtorCreditorItemChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="MessageHeader" type="{http://sap.com/xi/SAPSCORE/SFIN}BusinessDocumentMessageHeader"/&gt;
 *         &lt;element name="ItemKey" type="{http://sap.com/xi/SAPSCORE/SFIN}ItemKey"/&gt;
 *         &lt;element name="DocumentItemTextChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DocumentItemTextChange" minOccurs="0"/&gt;
 *         &lt;element name="AssignmentReferenceChange" type="{http://sap.com/xi/SAPSCORE/SFIN}AssignmentReferenceChange" minOccurs="0"/&gt;
 *         &lt;element name="SpecialGLAccountAssignmentChange" type="{http://sap.com/xi/SAPSCORE/SFIN}SpecialGLAccountAssignmentChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference1IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference1IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference2IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference2IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="Reference3IDByBusinessPartnerChange" type="{http://sap.com/xi/SAPSCORE/SFIN}Reference3IDByBusinessPartnerChange" minOccurs="0"/&gt;
 *         &lt;element name="BPBankAccountInternalIDChange" type="{http://sap.com/xi/SAPSCORE/SFIN}BPBankAccountInternalIDChange" minOccurs="0"/&gt;
 *         &lt;element name="HouseBankChange" type="{http://sap.com/xi/SAPSCORE/SFIN}HouseBankChange" minOccurs="0"/&gt;
 *         &lt;element name="HouseBankAccountChange" type="{http://sap.com/xi/SAPSCORE/SFIN}HouseBankAccountChange" minOccurs="0"/&gt;
 *         &lt;element name="InvoiceReferenceChange" type="{http://sap.com/xi/SAPSCORE/SFIN}InvoiceReferenceChange" minOccurs="0"/&gt;
 *         &lt;element name="InvoiceReferenceFiscalYearChange" type="{http://sap.com/xi/SAPSCORE/SFIN}InvoiceReferenceFiscalYearChange" minOccurs="0"/&gt;
 *         &lt;element name="InvoiceItemReferenceChange" type="{http://sap.com/xi/SAPSCORE/SFIN}InvoiceItemReferenceChange" minOccurs="0"/&gt;
 *         &lt;element name="AmountInPaymentCurrencyChange" type="{http://sap.com/xi/SAPSCORE/SFIN}AmountInPaymentCurrencyChange" minOccurs="0"/&gt;
 *         &lt;element name="LastDunningDateChange" type="{http://sap.com/xi/SAPSCORE/SFIN}LastDunningDateChange" minOccurs="0"/&gt;
 *         &lt;element name="DunningBlockingReasonCodeChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DunningBlockingReasonCodeChange" minOccurs="0"/&gt;
 *         &lt;element name="DunningLevelChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DunningLevelChange" minOccurs="0"/&gt;
 *         &lt;element name="DunningKeyChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DunningKeyChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentTermsChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentTermsChange" minOccurs="0"/&gt;
 *         &lt;element name="DueCalculationBaseDateChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DueCalculationBaseDateChange" minOccurs="0"/&gt;
 *         &lt;element name="CashDiscount1DaysChange" type="{http://sap.com/xi/SAPSCORE/SFIN}CashDiscount1DaysChange" minOccurs="0"/&gt;
 *         &lt;element name="CashDiscount2DaysChange" type="{http://sap.com/xi/SAPSCORE/SFIN}CashDiscount2DaysChange" minOccurs="0"/&gt;
 *         &lt;element name="NetPaymentDaysChange" type="{http://sap.com/xi/SAPSCORE/SFIN}NetPaymentDaysChange" minOccurs="0"/&gt;
 *         &lt;element name="CashDiscount1PercentChange" type="{http://sap.com/xi/SAPSCORE/SFIN}CashDiscount1PercentChange" minOccurs="0"/&gt;
 *         &lt;element name="CashDiscount2PercentChange" type="{http://sap.com/xi/SAPSCORE/SFIN}CashDiscount2PercentChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentMethodChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentMethodChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentBlockingReasonCodeChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentBlockingReasonCodeChange" minOccurs="0"/&gt;
 *         &lt;element name="FixedCashDiscountChange" type="{http://sap.com/xi/SAPSCORE/SFIN}FixedCashDiscountChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentDifferenceReasonChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentDifferenceReasonChange" minOccurs="0"/&gt;
 *         &lt;element name="PaymentReasonChange" type="{http://sap.com/xi/SAPSCORE/SFIN}PaymentReasonChange" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JournalEntryDebtorCreditorItemChange", propOrder = {
    "messageHeader",
    "itemKey",
    "documentItemTextChange",
    "assignmentReferenceChange",
    "specialGLAccountAssignmentChange",
    "reference1IDByBusinessPartnerChange",
    "reference2IDByBusinessPartnerChange",
    "reference3IDByBusinessPartnerChange",
    "bpBankAccountInternalIDChange",
    "houseBankChange",
    "houseBankAccountChange",
    "invoiceReferenceChange",
    "invoiceReferenceFiscalYearChange",
    "invoiceItemReferenceChange",
    "amountInPaymentCurrencyChange",
    "lastDunningDateChange",
    "dunningBlockingReasonCodeChange",
    "dunningLevelChange",
    "dunningKeyChange",
    "paymentTermsChange",
    "dueCalculationBaseDateChange",
    "cashDiscount1DaysChange",
    "cashDiscount2DaysChange",
    "netPaymentDaysChange",
    "cashDiscount1PercentChange",
    "cashDiscount2PercentChange",
    "paymentMethodChange",
    "paymentBlockingReasonCodeChange",
    "fixedCashDiscountChange",
    "paymentDifferenceReasonChange",
    "paymentReasonChange"
})
public class JournalEntryDebtorCreditorItemChange {

    @XmlElement(name = "MessageHeader", required = true)
    protected BusinessDocumentMessageHeader messageHeader;
    @XmlElement(name = "ItemKey", required = true)
    protected ItemKey itemKey;
    @XmlElement(name = "DocumentItemTextChange")
    protected DocumentItemTextChange documentItemTextChange;
    @XmlElement(name = "AssignmentReferenceChange")
    protected AssignmentReferenceChange assignmentReferenceChange;
    @XmlElement(name = "SpecialGLAccountAssignmentChange")
    protected SpecialGLAccountAssignmentChange specialGLAccountAssignmentChange;
    @XmlElement(name = "Reference1IDByBusinessPartnerChange")
    protected Reference1IDByBusinessPartnerChange reference1IDByBusinessPartnerChange;
    @XmlElement(name = "Reference2IDByBusinessPartnerChange")
    protected Reference2IDByBusinessPartnerChange reference2IDByBusinessPartnerChange;
    @XmlElement(name = "Reference3IDByBusinessPartnerChange")
    protected Reference3IDByBusinessPartnerChange reference3IDByBusinessPartnerChange;
    @XmlElement(name = "BPBankAccountInternalIDChange")
    protected BPBankAccountInternalIDChange bpBankAccountInternalIDChange;
    @XmlElement(name = "HouseBankChange")
    protected HouseBankChange houseBankChange;
    @XmlElement(name = "HouseBankAccountChange")
    protected HouseBankAccountChange houseBankAccountChange;
    @XmlElement(name = "InvoiceReferenceChange")
    protected InvoiceReferenceChange invoiceReferenceChange;
    @XmlElement(name = "InvoiceReferenceFiscalYearChange")
    protected InvoiceReferenceFiscalYearChange invoiceReferenceFiscalYearChange;
    @XmlElement(name = "InvoiceItemReferenceChange")
    protected InvoiceItemReferenceChange invoiceItemReferenceChange;
    @XmlElement(name = "AmountInPaymentCurrencyChange")
    protected AmountInPaymentCurrencyChange amountInPaymentCurrencyChange;
    @XmlElement(name = "LastDunningDateChange")
    protected LastDunningDateChange lastDunningDateChange;
    @XmlElement(name = "DunningBlockingReasonCodeChange")
    protected DunningBlockingReasonCodeChange dunningBlockingReasonCodeChange;
    @XmlElement(name = "DunningLevelChange")
    protected DunningLevelChange dunningLevelChange;
    @XmlElement(name = "DunningKeyChange")
    protected DunningKeyChange dunningKeyChange;
    @XmlElement(name = "PaymentTermsChange")
    protected PaymentTermsChange paymentTermsChange;
    @XmlElement(name = "DueCalculationBaseDateChange")
    protected DueCalculationBaseDateChange dueCalculationBaseDateChange;
    @XmlElement(name = "CashDiscount1DaysChange")
    protected CashDiscount1DaysChange cashDiscount1DaysChange;
    @XmlElement(name = "CashDiscount2DaysChange")
    protected CashDiscount2DaysChange cashDiscount2DaysChange;
    @XmlElement(name = "NetPaymentDaysChange")
    protected NetPaymentDaysChange netPaymentDaysChange;
    @XmlElement(name = "CashDiscount1PercentChange")
    protected CashDiscount1PercentChange cashDiscount1PercentChange;
    @XmlElement(name = "CashDiscount2PercentChange")
    protected CashDiscount2PercentChange cashDiscount2PercentChange;
    @XmlElement(name = "PaymentMethodChange")
    protected PaymentMethodChange paymentMethodChange;
    @XmlElement(name = "PaymentBlockingReasonCodeChange")
    protected PaymentBlockingReasonCodeChange paymentBlockingReasonCodeChange;
    @XmlElement(name = "FixedCashDiscountChange")
    protected FixedCashDiscountChange fixedCashDiscountChange;
    @XmlElement(name = "PaymentDifferenceReasonChange")
    protected PaymentDifferenceReasonChange paymentDifferenceReasonChange;
    @XmlElement(name = "PaymentReasonChange")
    protected PaymentReasonChange paymentReasonChange;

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
     * Obtém o valor da propriedade specialGLAccountAssignmentChange.
     * 
     * @return
     *     possible object is
     *     {@link SpecialGLAccountAssignmentChange }
     *     
     */
    public SpecialGLAccountAssignmentChange getSpecialGLAccountAssignmentChange() {
        return specialGLAccountAssignmentChange;
    }

    /**
     * Define o valor da propriedade specialGLAccountAssignmentChange.
     * 
     * @param value
     *     allowed object is
     *     {@link SpecialGLAccountAssignmentChange }
     *     
     */
    public void setSpecialGLAccountAssignmentChange(SpecialGLAccountAssignmentChange value) {
        this.specialGLAccountAssignmentChange = value;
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
     * Obtém o valor da propriedade bpBankAccountInternalIDChange.
     * 
     * @return
     *     possible object is
     *     {@link BPBankAccountInternalIDChange }
     *     
     */
    public BPBankAccountInternalIDChange getBPBankAccountInternalIDChange() {
        return bpBankAccountInternalIDChange;
    }

    /**
     * Define o valor da propriedade bpBankAccountInternalIDChange.
     * 
     * @param value
     *     allowed object is
     *     {@link BPBankAccountInternalIDChange }
     *     
     */
    public void setBPBankAccountInternalIDChange(BPBankAccountInternalIDChange value) {
        this.bpBankAccountInternalIDChange = value;
    }

    /**
     * Obtém o valor da propriedade houseBankChange.
     * 
     * @return
     *     possible object is
     *     {@link HouseBankChange }
     *     
     */
    public HouseBankChange getHouseBankChange() {
        return houseBankChange;
    }

    /**
     * Define o valor da propriedade houseBankChange.
     * 
     * @param value
     *     allowed object is
     *     {@link HouseBankChange }
     *     
     */
    public void setHouseBankChange(HouseBankChange value) {
        this.houseBankChange = value;
    }

    /**
     * Obtém o valor da propriedade houseBankAccountChange.
     * 
     * @return
     *     possible object is
     *     {@link HouseBankAccountChange }
     *     
     */
    public HouseBankAccountChange getHouseBankAccountChange() {
        return houseBankAccountChange;
    }

    /**
     * Define o valor da propriedade houseBankAccountChange.
     * 
     * @param value
     *     allowed object is
     *     {@link HouseBankAccountChange }
     *     
     */
    public void setHouseBankAccountChange(HouseBankAccountChange value) {
        this.houseBankAccountChange = value;
    }

    /**
     * Obtém o valor da propriedade invoiceReferenceChange.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceReferenceChange }
     *     
     */
    public InvoiceReferenceChange getInvoiceReferenceChange() {
        return invoiceReferenceChange;
    }

    /**
     * Define o valor da propriedade invoiceReferenceChange.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceReferenceChange }
     *     
     */
    public void setInvoiceReferenceChange(InvoiceReferenceChange value) {
        this.invoiceReferenceChange = value;
    }

    /**
     * Obtém o valor da propriedade invoiceReferenceFiscalYearChange.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceReferenceFiscalYearChange }
     *     
     */
    public InvoiceReferenceFiscalYearChange getInvoiceReferenceFiscalYearChange() {
        return invoiceReferenceFiscalYearChange;
    }

    /**
     * Define o valor da propriedade invoiceReferenceFiscalYearChange.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceReferenceFiscalYearChange }
     *     
     */
    public void setInvoiceReferenceFiscalYearChange(InvoiceReferenceFiscalYearChange value) {
        this.invoiceReferenceFiscalYearChange = value;
    }

    /**
     * Obtém o valor da propriedade invoiceItemReferenceChange.
     * 
     * @return
     *     possible object is
     *     {@link InvoiceItemReferenceChange }
     *     
     */
    public InvoiceItemReferenceChange getInvoiceItemReferenceChange() {
        return invoiceItemReferenceChange;
    }

    /**
     * Define o valor da propriedade invoiceItemReferenceChange.
     * 
     * @param value
     *     allowed object is
     *     {@link InvoiceItemReferenceChange }
     *     
     */
    public void setInvoiceItemReferenceChange(InvoiceItemReferenceChange value) {
        this.invoiceItemReferenceChange = value;
    }

    /**
     * Obtém o valor da propriedade amountInPaymentCurrencyChange.
     * 
     * @return
     *     possible object is
     *     {@link AmountInPaymentCurrencyChange }
     *     
     */
    public AmountInPaymentCurrencyChange getAmountInPaymentCurrencyChange() {
        return amountInPaymentCurrencyChange;
    }

    /**
     * Define o valor da propriedade amountInPaymentCurrencyChange.
     * 
     * @param value
     *     allowed object is
     *     {@link AmountInPaymentCurrencyChange }
     *     
     */
    public void setAmountInPaymentCurrencyChange(AmountInPaymentCurrencyChange value) {
        this.amountInPaymentCurrencyChange = value;
    }

    /**
     * Obtém o valor da propriedade lastDunningDateChange.
     * 
     * @return
     *     possible object is
     *     {@link LastDunningDateChange }
     *     
     */
    public LastDunningDateChange getLastDunningDateChange() {
        return lastDunningDateChange;
    }

    /**
     * Define o valor da propriedade lastDunningDateChange.
     * 
     * @param value
     *     allowed object is
     *     {@link LastDunningDateChange }
     *     
     */
    public void setLastDunningDateChange(LastDunningDateChange value) {
        this.lastDunningDateChange = value;
    }

    /**
     * Obtém o valor da propriedade dunningBlockingReasonCodeChange.
     * 
     * @return
     *     possible object is
     *     {@link DunningBlockingReasonCodeChange }
     *     
     */
    public DunningBlockingReasonCodeChange getDunningBlockingReasonCodeChange() {
        return dunningBlockingReasonCodeChange;
    }

    /**
     * Define o valor da propriedade dunningBlockingReasonCodeChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DunningBlockingReasonCodeChange }
     *     
     */
    public void setDunningBlockingReasonCodeChange(DunningBlockingReasonCodeChange value) {
        this.dunningBlockingReasonCodeChange = value;
    }

    /**
     * Obtém o valor da propriedade dunningLevelChange.
     * 
     * @return
     *     possible object is
     *     {@link DunningLevelChange }
     *     
     */
    public DunningLevelChange getDunningLevelChange() {
        return dunningLevelChange;
    }

    /**
     * Define o valor da propriedade dunningLevelChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DunningLevelChange }
     *     
     */
    public void setDunningLevelChange(DunningLevelChange value) {
        this.dunningLevelChange = value;
    }

    /**
     * Obtém o valor da propriedade dunningKeyChange.
     * 
     * @return
     *     possible object is
     *     {@link DunningKeyChange }
     *     
     */
    public DunningKeyChange getDunningKeyChange() {
        return dunningKeyChange;
    }

    /**
     * Define o valor da propriedade dunningKeyChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DunningKeyChange }
     *     
     */
    public void setDunningKeyChange(DunningKeyChange value) {
        this.dunningKeyChange = value;
    }

    /**
     * Obtém o valor da propriedade paymentTermsChange.
     * 
     * @return
     *     possible object is
     *     {@link PaymentTermsChange }
     *     
     */
    public PaymentTermsChange getPaymentTermsChange() {
        return paymentTermsChange;
    }

    /**
     * Define o valor da propriedade paymentTermsChange.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentTermsChange }
     *     
     */
    public void setPaymentTermsChange(PaymentTermsChange value) {
        this.paymentTermsChange = value;
    }

    /**
     * Obtém o valor da propriedade dueCalculationBaseDateChange.
     * 
     * @return
     *     possible object is
     *     {@link DueCalculationBaseDateChange }
     *     
     */
    public DueCalculationBaseDateChange getDueCalculationBaseDateChange() {
        return dueCalculationBaseDateChange;
    }

    /**
     * Define o valor da propriedade dueCalculationBaseDateChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DueCalculationBaseDateChange }
     *     
     */
    public void setDueCalculationBaseDateChange(DueCalculationBaseDateChange value) {
        this.dueCalculationBaseDateChange = value;
    }

    /**
     * Obtém o valor da propriedade cashDiscount1DaysChange.
     * 
     * @return
     *     possible object is
     *     {@link CashDiscount1DaysChange }
     *     
     */
    public CashDiscount1DaysChange getCashDiscount1DaysChange() {
        return cashDiscount1DaysChange;
    }

    /**
     * Define o valor da propriedade cashDiscount1DaysChange.
     * 
     * @param value
     *     allowed object is
     *     {@link CashDiscount1DaysChange }
     *     
     */
    public void setCashDiscount1DaysChange(CashDiscount1DaysChange value) {
        this.cashDiscount1DaysChange = value;
    }

    /**
     * Obtém o valor da propriedade cashDiscount2DaysChange.
     * 
     * @return
     *     possible object is
     *     {@link CashDiscount2DaysChange }
     *     
     */
    public CashDiscount2DaysChange getCashDiscount2DaysChange() {
        return cashDiscount2DaysChange;
    }

    /**
     * Define o valor da propriedade cashDiscount2DaysChange.
     * 
     * @param value
     *     allowed object is
     *     {@link CashDiscount2DaysChange }
     *     
     */
    public void setCashDiscount2DaysChange(CashDiscount2DaysChange value) {
        this.cashDiscount2DaysChange = value;
    }

    /**
     * Obtém o valor da propriedade netPaymentDaysChange.
     * 
     * @return
     *     possible object is
     *     {@link NetPaymentDaysChange }
     *     
     */
    public NetPaymentDaysChange getNetPaymentDaysChange() {
        return netPaymentDaysChange;
    }

    /**
     * Define o valor da propriedade netPaymentDaysChange.
     * 
     * @param value
     *     allowed object is
     *     {@link NetPaymentDaysChange }
     *     
     */
    public void setNetPaymentDaysChange(NetPaymentDaysChange value) {
        this.netPaymentDaysChange = value;
    }

    /**
     * Obtém o valor da propriedade cashDiscount1PercentChange.
     * 
     * @return
     *     possible object is
     *     {@link CashDiscount1PercentChange }
     *     
     */
    public CashDiscount1PercentChange getCashDiscount1PercentChange() {
        return cashDiscount1PercentChange;
    }

    /**
     * Define o valor da propriedade cashDiscount1PercentChange.
     * 
     * @param value
     *     allowed object is
     *     {@link CashDiscount1PercentChange }
     *     
     */
    public void setCashDiscount1PercentChange(CashDiscount1PercentChange value) {
        this.cashDiscount1PercentChange = value;
    }

    /**
     * Obtém o valor da propriedade cashDiscount2PercentChange.
     * 
     * @return
     *     possible object is
     *     {@link CashDiscount2PercentChange }
     *     
     */
    public CashDiscount2PercentChange getCashDiscount2PercentChange() {
        return cashDiscount2PercentChange;
    }

    /**
     * Define o valor da propriedade cashDiscount2PercentChange.
     * 
     * @param value
     *     allowed object is
     *     {@link CashDiscount2PercentChange }
     *     
     */
    public void setCashDiscount2PercentChange(CashDiscount2PercentChange value) {
        this.cashDiscount2PercentChange = value;
    }

    /**
     * Obtém o valor da propriedade paymentMethodChange.
     * 
     * @return
     *     possible object is
     *     {@link PaymentMethodChange }
     *     
     */
    public PaymentMethodChange getPaymentMethodChange() {
        return paymentMethodChange;
    }

    /**
     * Define o valor da propriedade paymentMethodChange.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentMethodChange }
     *     
     */
    public void setPaymentMethodChange(PaymentMethodChange value) {
        this.paymentMethodChange = value;
    }

    /**
     * Obtém o valor da propriedade paymentBlockingReasonCodeChange.
     * 
     * @return
     *     possible object is
     *     {@link PaymentBlockingReasonCodeChange }
     *     
     */
    public PaymentBlockingReasonCodeChange getPaymentBlockingReasonCodeChange() {
        return paymentBlockingReasonCodeChange;
    }

    /**
     * Define o valor da propriedade paymentBlockingReasonCodeChange.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentBlockingReasonCodeChange }
     *     
     */
    public void setPaymentBlockingReasonCodeChange(PaymentBlockingReasonCodeChange value) {
        this.paymentBlockingReasonCodeChange = value;
    }

    /**
     * Obtém o valor da propriedade fixedCashDiscountChange.
     * 
     * @return
     *     possible object is
     *     {@link FixedCashDiscountChange }
     *     
     */
    public FixedCashDiscountChange getFixedCashDiscountChange() {
        return fixedCashDiscountChange;
    }

    /**
     * Define o valor da propriedade fixedCashDiscountChange.
     * 
     * @param value
     *     allowed object is
     *     {@link FixedCashDiscountChange }
     *     
     */
    public void setFixedCashDiscountChange(FixedCashDiscountChange value) {
        this.fixedCashDiscountChange = value;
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

    /**
     * Obtém o valor da propriedade paymentReasonChange.
     * 
     * @return
     *     possible object is
     *     {@link PaymentReasonChange }
     *     
     */
    public PaymentReasonChange getPaymentReasonChange() {
        return paymentReasonChange;
    }

    /**
     * Define o valor da propriedade paymentReasonChange.
     * 
     * @param value
     *     allowed object is
     *     {@link PaymentReasonChange }
     *     
     */
    public void setPaymentReasonChange(PaymentReasonChange value) {
        this.paymentReasonChange = value;
    }

}
