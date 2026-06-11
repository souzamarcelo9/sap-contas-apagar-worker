
package com.sap.xi.sapscore.sfin;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the com.sap.xi.sapscore.sfin package. 
 * <p>An ObjectFactory allows you to programatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private final static QName _JournalEntryBulkChangeRequestMessage_QNAME = new QName("http://sap.com/xi/SAPSCORE/SFIN", "JournalEntryBulkChangeRequestMessage");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: com.sap.xi.sapscore.sfin
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link JournalEntryBulkChangeRequestMsg }
     * 
     */
    public JournalEntryBulkChangeRequestMsg createJournalEntryBulkChangeRequestMsg() {
        return new JournalEntryBulkChangeRequestMsg();
    }

    /**
     * Create an instance of {@link Amount }
     * 
     */
    public Amount createAmount() {
        return new Amount();
    }

    /**
     * Create an instance of {@link AmountInPaymentCurrencyChange }
     * 
     */
    public AmountInPaymentCurrencyChange createAmountInPaymentCurrencyChange() {
        return new AmountInPaymentCurrencyChange();
    }

    /**
     * Create an instance of {@link AssignmentReferenceChange }
     * 
     */
    public AssignmentReferenceChange createAssignmentReferenceChange() {
        return new AssignmentReferenceChange();
    }

    /**
     * Create an instance of {@link BPBankAccountInternalIDChange }
     * 
     */
    public BPBankAccountInternalIDChange createBPBankAccountInternalIDChange() {
        return new BPBankAccountInternalIDChange();
    }

    /**
     * Create an instance of {@link BusinessDocumentMessageHeader }
     * 
     */
    public BusinessDocumentMessageHeader createBusinessDocumentMessageHeader() {
        return new BusinessDocumentMessageHeader();
    }

    /**
     * Create an instance of {@link BusinessDocumentMessageHeaderParty }
     * 
     */
    public BusinessDocumentMessageHeaderParty createBusinessDocumentMessageHeaderParty() {
        return new BusinessDocumentMessageHeaderParty();
    }

    /**
     * Create an instance of {@link BusinessDocumentMessageHeaderPartyContactPerson }
     * 
     */
    public BusinessDocumentMessageHeaderPartyContactPerson createBusinessDocumentMessageHeaderPartyContactPerson() {
        return new BusinessDocumentMessageHeaderPartyContactPerson();
    }

    /**
     * Create an instance of {@link BusinessDocumentMessageID }
     * 
     */
    public BusinessDocumentMessageID createBusinessDocumentMessageID() {
        return new BusinessDocumentMessageID();
    }

    /**
     * Create an instance of {@link BusinessScope }
     * 
     */
    public BusinessScope createBusinessScope() {
        return new BusinessScope();
    }

    /**
     * Create an instance of {@link BusinessScopeID }
     * 
     */
    public BusinessScopeID createBusinessScopeID() {
        return new BusinessScopeID();
    }

    /**
     * Create an instance of {@link BusinessScopeInstanceID }
     * 
     */
    public BusinessScopeInstanceID createBusinessScopeInstanceID() {
        return new BusinessScopeInstanceID();
    }

    /**
     * Create an instance of {@link BusinessScopeTypeCode }
     * 
     */
    public BusinessScopeTypeCode createBusinessScopeTypeCode() {
        return new BusinessScopeTypeCode();
    }

    /**
     * Create an instance of {@link CashDiscount1DaysChange }
     * 
     */
    public CashDiscount1DaysChange createCashDiscount1DaysChange() {
        return new CashDiscount1DaysChange();
    }

    /**
     * Create an instance of {@link CashDiscount1PercentChange }
     * 
     */
    public CashDiscount1PercentChange createCashDiscount1PercentChange() {
        return new CashDiscount1PercentChange();
    }

    /**
     * Create an instance of {@link CashDiscount2DaysChange }
     * 
     */
    public CashDiscount2DaysChange createCashDiscount2DaysChange() {
        return new CashDiscount2DaysChange();
    }

    /**
     * Create an instance of {@link CashDiscount2PercentChange }
     * 
     */
    public CashDiscount2PercentChange createCashDiscount2PercentChange() {
        return new CashDiscount2PercentChange();
    }

    /**
     * Create an instance of {@link ContactPersonInternalID }
     * 
     */
    public ContactPersonInternalID createContactPersonInternalID() {
        return new ContactPersonInternalID();
    }

    /**
     * Create an instance of {@link DocumentHeaderTextChange }
     * 
     */
    public DocumentHeaderTextChange createDocumentHeaderTextChange() {
        return new DocumentHeaderTextChange();
    }

    /**
     * Create an instance of {@link DocumentItemTextChange }
     * 
     */
    public DocumentItemTextChange createDocumentItemTextChange() {
        return new DocumentItemTextChange();
    }

    /**
     * Create an instance of {@link DocumentReferenceIDChange }
     * 
     */
    public DocumentReferenceIDChange createDocumentReferenceIDChange() {
        return new DocumentReferenceIDChange();
    }

    /**
     * Create an instance of {@link DueCalculationBaseDateChange }
     * 
     */
    public DueCalculationBaseDateChange createDueCalculationBaseDateChange() {
        return new DueCalculationBaseDateChange();
    }

    /**
     * Create an instance of {@link DunningBlockingReasonCode }
     * 
     */
    public DunningBlockingReasonCode createDunningBlockingReasonCode() {
        return new DunningBlockingReasonCode();
    }

    /**
     * Create an instance of {@link DunningBlockingReasonCodeChange }
     * 
     */
    public DunningBlockingReasonCodeChange createDunningBlockingReasonCodeChange() {
        return new DunningBlockingReasonCodeChange();
    }

    /**
     * Create an instance of {@link DunningKey }
     * 
     */
    public DunningKey createDunningKey() {
        return new DunningKey();
    }

    /**
     * Create an instance of {@link DunningKeyChange }
     * 
     */
    public DunningKeyChange createDunningKeyChange() {
        return new DunningKeyChange();
    }

    /**
     * Create an instance of {@link DunningLevelChange }
     * 
     */
    public DunningLevelChange createDunningLevelChange() {
        return new DunningLevelChange();
    }

    /**
     * Create an instance of {@link DunningLevelTypeCode }
     * 
     */
    public DunningLevelTypeCode createDunningLevelTypeCode() {
        return new DunningLevelTypeCode();
    }

    /**
     * Create an instance of {@link EmailURI }
     * 
     */
    public EmailURI createEmailURI() {
        return new EmailURI();
    }

    /**
     * Create an instance of {@link ExchangeFaultData }
     * 
     */
    public ExchangeFaultData createExchangeFaultData() {
        return new ExchangeFaultData();
    }

    /**
     * Create an instance of {@link ExchangeLogData }
     * 
     */
    public ExchangeLogData createExchangeLogData() {
        return new ExchangeLogData();
    }

    /**
     * Create an instance of {@link FixedCashDiscountChange }
     * 
     */
    public FixedCashDiscountChange createFixedCashDiscountChange() {
        return new FixedCashDiscountChange();
    }

    /**
     * Create an instance of {@link HouseBankAccountChange }
     * 
     */
    public HouseBankAccountChange createHouseBankAccountChange() {
        return new HouseBankAccountChange();
    }

    /**
     * Create an instance of {@link HouseBankChange }
     * 
     */
    public HouseBankChange createHouseBankChange() {
        return new HouseBankChange();
    }

    /**
     * Create an instance of {@link InvoiceItemReferenceChange }
     * 
     */
    public InvoiceItemReferenceChange createInvoiceItemReferenceChange() {
        return new InvoiceItemReferenceChange();
    }

    /**
     * Create an instance of {@link InvoiceReferenceChange }
     * 
     */
    public InvoiceReferenceChange createInvoiceReferenceChange() {
        return new InvoiceReferenceChange();
    }

    /**
     * Create an instance of {@link InvoiceReferenceFiscalYearChange }
     * 
     */
    public InvoiceReferenceFiscalYearChange createInvoiceReferenceFiscalYearChange() {
        return new InvoiceReferenceFiscalYearChange();
    }

    /**
     * Create an instance of {@link ItemKey }
     * 
     */
    public ItemKey createItemKey() {
        return new ItemKey();
    }

    /**
     * Create an instance of {@link JournalEntryDebtorCreditorItemChange }
     * 
     */
    public JournalEntryDebtorCreditorItemChange createJournalEntryDebtorCreditorItemChange() {
        return new JournalEntryDebtorCreditorItemChange();
    }

    /**
     * Create an instance of {@link JournalEntryGLItemChange }
     * 
     */
    public JournalEntryGLItemChange createJournalEntryGLItemChange() {
        return new JournalEntryGLItemChange();
    }

    /**
     * Create an instance of {@link JournalEntryHeaderChange }
     * 
     */
    public JournalEntryHeaderChange createJournalEntryHeaderChange() {
        return new JournalEntryHeaderChange();
    }

    /**
     * Create an instance of {@link JournalEntryHeaderReference }
     * 
     */
    public JournalEntryHeaderReference createJournalEntryHeaderReference() {
        return new JournalEntryHeaderReference();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificBp1Change }
     * 
     */
    public JrnlEntryCntrySpecificBp1Change createJrnlEntryCntrySpecificBp1Change() {
        return new JrnlEntryCntrySpecificBp1Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificBp2Change }
     * 
     */
    public JrnlEntryCntrySpecificBp2Change createJrnlEntryCntrySpecificBp2Change() {
        return new JrnlEntryCntrySpecificBp2Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificDate1Change }
     * 
     */
    public JrnlEntryCntrySpecificDate1Change createJrnlEntryCntrySpecificDate1Change() {
        return new JrnlEntryCntrySpecificDate1Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificDate2Change }
     * 
     */
    public JrnlEntryCntrySpecificDate2Change createJrnlEntryCntrySpecificDate2Change() {
        return new JrnlEntryCntrySpecificDate2Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificDate3Change }
     * 
     */
    public JrnlEntryCntrySpecificDate3Change createJrnlEntryCntrySpecificDate3Change() {
        return new JrnlEntryCntrySpecificDate3Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificDate4Change }
     * 
     */
    public JrnlEntryCntrySpecificDate4Change createJrnlEntryCntrySpecificDate4Change() {
        return new JrnlEntryCntrySpecificDate4Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificDate5Change }
     * 
     */
    public JrnlEntryCntrySpecificDate5Change createJrnlEntryCntrySpecificDate5Change() {
        return new JrnlEntryCntrySpecificDate5Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificRef1Change }
     * 
     */
    public JrnlEntryCntrySpecificRef1Change createJrnlEntryCntrySpecificRef1Change() {
        return new JrnlEntryCntrySpecificRef1Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificRef2Change }
     * 
     */
    public JrnlEntryCntrySpecificRef2Change createJrnlEntryCntrySpecificRef2Change() {
        return new JrnlEntryCntrySpecificRef2Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificRef3Change }
     * 
     */
    public JrnlEntryCntrySpecificRef3Change createJrnlEntryCntrySpecificRef3Change() {
        return new JrnlEntryCntrySpecificRef3Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificRef4Change }
     * 
     */
    public JrnlEntryCntrySpecificRef4Change createJrnlEntryCntrySpecificRef4Change() {
        return new JrnlEntryCntrySpecificRef4Change();
    }

    /**
     * Create an instance of {@link JrnlEntryCntrySpecificRef5Change }
     * 
     */
    public JrnlEntryCntrySpecificRef5Change createJrnlEntryCntrySpecificRef5Change() {
        return new JrnlEntryCntrySpecificRef5Change();
    }

    /**
     * Create an instance of {@link LastDunningDateChange }
     * 
     */
    public LastDunningDateChange createLastDunningDateChange() {
        return new LastDunningDateChange();
    }

    /**
     * Create an instance of {@link MEDIUMName }
     * 
     */
    public MEDIUMName createMEDIUMName() {
        return new MEDIUMName();
    }

    /**
     * Create an instance of {@link NetPaymentDaysChange }
     * 
     */
    public NetPaymentDaysChange createNetPaymentDaysChange() {
        return new NetPaymentDaysChange();
    }

    /**
     * Create an instance of {@link PartyInternalID }
     * 
     */
    public PartyInternalID createPartyInternalID() {
        return new PartyInternalID();
    }

    /**
     * Create an instance of {@link PartyStandardID }
     * 
     */
    public PartyStandardID createPartyStandardID() {
        return new PartyStandardID();
    }

    /**
     * Create an instance of {@link PaymentBlockingReasonCode }
     * 
     */
    public PaymentBlockingReasonCode createPaymentBlockingReasonCode() {
        return new PaymentBlockingReasonCode();
    }

    /**
     * Create an instance of {@link PaymentBlockingReasonCodeChange }
     * 
     */
    public PaymentBlockingReasonCodeChange createPaymentBlockingReasonCodeChange() {
        return new PaymentBlockingReasonCodeChange();
    }

    /**
     * Create an instance of {@link PaymentDifferenceReasonChange }
     * 
     */
    public PaymentDifferenceReasonChange createPaymentDifferenceReasonChange() {
        return new PaymentDifferenceReasonChange();
    }

    /**
     * Create an instance of {@link PaymentMethodChange }
     * 
     */
    public PaymentMethodChange createPaymentMethodChange() {
        return new PaymentMethodChange();
    }

    /**
     * Create an instance of {@link PaymentReasonChange }
     * 
     */
    public PaymentReasonChange createPaymentReasonChange() {
        return new PaymentReasonChange();
    }

    /**
     * Create an instance of {@link PaymentTermsChange }
     * 
     */
    public PaymentTermsChange createPaymentTermsChange() {
        return new PaymentTermsChange();
    }

    /**
     * Create an instance of {@link PhoneNumber }
     * 
     */
    public PhoneNumber createPhoneNumber() {
        return new PhoneNumber();
    }

    /**
     * Create an instance of {@link Reference1IDByBusinessPartnerChange }
     * 
     */
    public Reference1IDByBusinessPartnerChange createReference1IDByBusinessPartnerChange() {
        return new Reference1IDByBusinessPartnerChange();
    }

    /**
     * Create an instance of {@link Reference2IDByBusinessPartnerChange }
     * 
     */
    public Reference2IDByBusinessPartnerChange createReference2IDByBusinessPartnerChange() {
        return new Reference2IDByBusinessPartnerChange();
    }

    /**
     * Create an instance of {@link Reference3IDByBusinessPartnerChange }
     * 
     */
    public Reference3IDByBusinessPartnerChange createReference3IDByBusinessPartnerChange() {
        return new Reference3IDByBusinessPartnerChange();
    }

    /**
     * Create an instance of {@link SpecialGLAccountAssignmentChange }
     * 
     */
    public SpecialGLAccountAssignmentChange createSpecialGLAccountAssignmentChange() {
        return new SpecialGLAccountAssignmentChange();
    }

    /**
     * Create an instance of {@link StateCentralBankPaymentReasonChange }
     * 
     */
    public StateCentralBankPaymentReasonChange createStateCentralBankPaymentReasonChange() {
        return new StateCentralBankPaymentReasonChange();
    }

    /**
     * Create an instance of {@link SupplyingCountryChange }
     * 
     */
    public SupplyingCountryChange createSupplyingCountryChange() {
        return new SupplyingCountryChange();
    }

    /**
     * Create an instance of {@link UUID }
     * 
     */
    public UUID createUUID() {
        return new UUID();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link JournalEntryBulkChangeRequestMsg }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link JournalEntryBulkChangeRequestMsg }{@code >}
     */
    @XmlElementDecl(namespace = "http://sap.com/xi/SAPSCORE/SFIN", name = "JournalEntryBulkChangeRequestMessage")
    public JAXBElement<JournalEntryBulkChangeRequestMsg> createJournalEntryBulkChangeRequestMessage(JournalEntryBulkChangeRequestMsg value) {
        return new JAXBElement<JournalEntryBulkChangeRequestMsg>(_JournalEntryBulkChangeRequestMessage_QNAME, JournalEntryBulkChangeRequestMsg.class, null, value);
    }

}
