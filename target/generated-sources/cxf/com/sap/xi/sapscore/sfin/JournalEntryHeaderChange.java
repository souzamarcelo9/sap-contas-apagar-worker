
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JournalEntryHeaderChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JournalEntryHeaderChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="MessageHeader" type="{http://sap.com/xi/SAPSCORE/SFIN}BusinessDocumentMessageHeader"/&gt;
 *         &lt;element name="HeaderKey" type="{http://sap.com/xi/SAPSCORE/SFIN}JournalEntryHeaderReference"/&gt;
 *         &lt;element name="DocumentHeaderTextChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DocumentHeaderTextChange" minOccurs="0"/&gt;
 *         &lt;element name="DocumentReferenceIDChange" type="{http://sap.com/xi/SAPSCORE/SFIN}DocumentReferenceIDChange" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef1Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef1Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate1Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate1Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef2Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef2Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate2Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate2Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef3Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef3Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate3Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate3Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef4Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef4Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate4Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate4Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef5Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef5Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate5Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate5Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificBp1Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificBp1Change" minOccurs="0"/&gt;
 *         &lt;element name="JrnlEntryCntrySpecificBp2Change" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificBp2Change" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JournalEntryHeaderChange", propOrder = {
    "messageHeader",
    "headerKey",
    "documentHeaderTextChange",
    "documentReferenceIDChange",
    "jrnlEntryCntrySpecificRef1Change",
    "jrnlEntryCntrySpecificDate1Change",
    "jrnlEntryCntrySpecificRef2Change",
    "jrnlEntryCntrySpecificDate2Change",
    "jrnlEntryCntrySpecificRef3Change",
    "jrnlEntryCntrySpecificDate3Change",
    "jrnlEntryCntrySpecificRef4Change",
    "jrnlEntryCntrySpecificDate4Change",
    "jrnlEntryCntrySpecificRef5Change",
    "jrnlEntryCntrySpecificDate5Change",
    "jrnlEntryCntrySpecificBp1Change",
    "jrnlEntryCntrySpecificBp2Change"
})
public class JournalEntryHeaderChange {

    @XmlElement(name = "MessageHeader", required = true)
    protected BusinessDocumentMessageHeader messageHeader;
    @XmlElement(name = "HeaderKey", required = true)
    protected JournalEntryHeaderReference headerKey;
    @XmlElement(name = "DocumentHeaderTextChange")
    protected DocumentHeaderTextChange documentHeaderTextChange;
    @XmlElement(name = "DocumentReferenceIDChange")
    protected DocumentReferenceIDChange documentReferenceIDChange;
    @XmlElement(name = "JrnlEntryCntrySpecificRef1Change")
    protected JrnlEntryCntrySpecificRef1Change jrnlEntryCntrySpecificRef1Change;
    @XmlElement(name = "JrnlEntryCntrySpecificDate1Change")
    protected JrnlEntryCntrySpecificDate1Change jrnlEntryCntrySpecificDate1Change;
    @XmlElement(name = "JrnlEntryCntrySpecificRef2Change")
    protected JrnlEntryCntrySpecificRef2Change jrnlEntryCntrySpecificRef2Change;
    @XmlElement(name = "JrnlEntryCntrySpecificDate2Change")
    protected JrnlEntryCntrySpecificDate2Change jrnlEntryCntrySpecificDate2Change;
    @XmlElement(name = "JrnlEntryCntrySpecificRef3Change")
    protected JrnlEntryCntrySpecificRef3Change jrnlEntryCntrySpecificRef3Change;
    @XmlElement(name = "JrnlEntryCntrySpecificDate3Change")
    protected JrnlEntryCntrySpecificDate3Change jrnlEntryCntrySpecificDate3Change;
    @XmlElement(name = "JrnlEntryCntrySpecificRef4Change")
    protected JrnlEntryCntrySpecificRef4Change jrnlEntryCntrySpecificRef4Change;
    @XmlElement(name = "JrnlEntryCntrySpecificDate4Change")
    protected JrnlEntryCntrySpecificDate4Change jrnlEntryCntrySpecificDate4Change;
    @XmlElement(name = "JrnlEntryCntrySpecificRef5Change")
    protected JrnlEntryCntrySpecificRef5Change jrnlEntryCntrySpecificRef5Change;
    @XmlElement(name = "JrnlEntryCntrySpecificDate5Change")
    protected JrnlEntryCntrySpecificDate5Change jrnlEntryCntrySpecificDate5Change;
    @XmlElement(name = "JrnlEntryCntrySpecificBp1Change")
    protected JrnlEntryCntrySpecificBp1Change jrnlEntryCntrySpecificBp1Change;
    @XmlElement(name = "JrnlEntryCntrySpecificBp2Change")
    protected JrnlEntryCntrySpecificBp2Change jrnlEntryCntrySpecificBp2Change;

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
     * Obtém o valor da propriedade headerKey.
     * 
     * @return
     *     possible object is
     *     {@link JournalEntryHeaderReference }
     *     
     */
    public JournalEntryHeaderReference getHeaderKey() {
        return headerKey;
    }

    /**
     * Define o valor da propriedade headerKey.
     * 
     * @param value
     *     allowed object is
     *     {@link JournalEntryHeaderReference }
     *     
     */
    public void setHeaderKey(JournalEntryHeaderReference value) {
        this.headerKey = value;
    }

    /**
     * Obtém o valor da propriedade documentHeaderTextChange.
     * 
     * @return
     *     possible object is
     *     {@link DocumentHeaderTextChange }
     *     
     */
    public DocumentHeaderTextChange getDocumentHeaderTextChange() {
        return documentHeaderTextChange;
    }

    /**
     * Define o valor da propriedade documentHeaderTextChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentHeaderTextChange }
     *     
     */
    public void setDocumentHeaderTextChange(DocumentHeaderTextChange value) {
        this.documentHeaderTextChange = value;
    }

    /**
     * Obtém o valor da propriedade documentReferenceIDChange.
     * 
     * @return
     *     possible object is
     *     {@link DocumentReferenceIDChange }
     *     
     */
    public DocumentReferenceIDChange getDocumentReferenceIDChange() {
        return documentReferenceIDChange;
    }

    /**
     * Define o valor da propriedade documentReferenceIDChange.
     * 
     * @param value
     *     allowed object is
     *     {@link DocumentReferenceIDChange }
     *     
     */
    public void setDocumentReferenceIDChange(DocumentReferenceIDChange value) {
        this.documentReferenceIDChange = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef1Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificRef1Change }
     *     
     */
    public JrnlEntryCntrySpecificRef1Change getJrnlEntryCntrySpecificRef1Change() {
        return jrnlEntryCntrySpecificRef1Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef1Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificRef1Change }
     *     
     */
    public void setJrnlEntryCntrySpecificRef1Change(JrnlEntryCntrySpecificRef1Change value) {
        this.jrnlEntryCntrySpecificRef1Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate1Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificDate1Change }
     *     
     */
    public JrnlEntryCntrySpecificDate1Change getJrnlEntryCntrySpecificDate1Change() {
        return jrnlEntryCntrySpecificDate1Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate1Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificDate1Change }
     *     
     */
    public void setJrnlEntryCntrySpecificDate1Change(JrnlEntryCntrySpecificDate1Change value) {
        this.jrnlEntryCntrySpecificDate1Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef2Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificRef2Change }
     *     
     */
    public JrnlEntryCntrySpecificRef2Change getJrnlEntryCntrySpecificRef2Change() {
        return jrnlEntryCntrySpecificRef2Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef2Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificRef2Change }
     *     
     */
    public void setJrnlEntryCntrySpecificRef2Change(JrnlEntryCntrySpecificRef2Change value) {
        this.jrnlEntryCntrySpecificRef2Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate2Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificDate2Change }
     *     
     */
    public JrnlEntryCntrySpecificDate2Change getJrnlEntryCntrySpecificDate2Change() {
        return jrnlEntryCntrySpecificDate2Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate2Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificDate2Change }
     *     
     */
    public void setJrnlEntryCntrySpecificDate2Change(JrnlEntryCntrySpecificDate2Change value) {
        this.jrnlEntryCntrySpecificDate2Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef3Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificRef3Change }
     *     
     */
    public JrnlEntryCntrySpecificRef3Change getJrnlEntryCntrySpecificRef3Change() {
        return jrnlEntryCntrySpecificRef3Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef3Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificRef3Change }
     *     
     */
    public void setJrnlEntryCntrySpecificRef3Change(JrnlEntryCntrySpecificRef3Change value) {
        this.jrnlEntryCntrySpecificRef3Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate3Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificDate3Change }
     *     
     */
    public JrnlEntryCntrySpecificDate3Change getJrnlEntryCntrySpecificDate3Change() {
        return jrnlEntryCntrySpecificDate3Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate3Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificDate3Change }
     *     
     */
    public void setJrnlEntryCntrySpecificDate3Change(JrnlEntryCntrySpecificDate3Change value) {
        this.jrnlEntryCntrySpecificDate3Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef4Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificRef4Change }
     *     
     */
    public JrnlEntryCntrySpecificRef4Change getJrnlEntryCntrySpecificRef4Change() {
        return jrnlEntryCntrySpecificRef4Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef4Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificRef4Change }
     *     
     */
    public void setJrnlEntryCntrySpecificRef4Change(JrnlEntryCntrySpecificRef4Change value) {
        this.jrnlEntryCntrySpecificRef4Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate4Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificDate4Change }
     *     
     */
    public JrnlEntryCntrySpecificDate4Change getJrnlEntryCntrySpecificDate4Change() {
        return jrnlEntryCntrySpecificDate4Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate4Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificDate4Change }
     *     
     */
    public void setJrnlEntryCntrySpecificDate4Change(JrnlEntryCntrySpecificDate4Change value) {
        this.jrnlEntryCntrySpecificDate4Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef5Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificRef5Change }
     *     
     */
    public JrnlEntryCntrySpecificRef5Change getJrnlEntryCntrySpecificRef5Change() {
        return jrnlEntryCntrySpecificRef5Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef5Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificRef5Change }
     *     
     */
    public void setJrnlEntryCntrySpecificRef5Change(JrnlEntryCntrySpecificRef5Change value) {
        this.jrnlEntryCntrySpecificRef5Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate5Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificDate5Change }
     *     
     */
    public JrnlEntryCntrySpecificDate5Change getJrnlEntryCntrySpecificDate5Change() {
        return jrnlEntryCntrySpecificDate5Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate5Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificDate5Change }
     *     
     */
    public void setJrnlEntryCntrySpecificDate5Change(JrnlEntryCntrySpecificDate5Change value) {
        this.jrnlEntryCntrySpecificDate5Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificBp1Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificBp1Change }
     *     
     */
    public JrnlEntryCntrySpecificBp1Change getJrnlEntryCntrySpecificBp1Change() {
        return jrnlEntryCntrySpecificBp1Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificBp1Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificBp1Change }
     *     
     */
    public void setJrnlEntryCntrySpecificBp1Change(JrnlEntryCntrySpecificBp1Change value) {
        this.jrnlEntryCntrySpecificBp1Change = value;
    }

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificBp2Change.
     * 
     * @return
     *     possible object is
     *     {@link JrnlEntryCntrySpecificBp2Change }
     *     
     */
    public JrnlEntryCntrySpecificBp2Change getJrnlEntryCntrySpecificBp2Change() {
        return jrnlEntryCntrySpecificBp2Change;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificBp2Change.
     * 
     * @param value
     *     allowed object is
     *     {@link JrnlEntryCntrySpecificBp2Change }
     *     
     */
    public void setJrnlEntryCntrySpecificBp2Change(JrnlEntryCntrySpecificBp2Change value) {
        this.jrnlEntryCntrySpecificBp2Change = value;
    }

}
