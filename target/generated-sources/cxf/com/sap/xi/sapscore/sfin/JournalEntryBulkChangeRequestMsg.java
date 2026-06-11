
package com.sap.xi.sapscore.sfin;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JournalEntryBulkChangeRequestMsg complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JournalEntryBulkChangeRequestMsg"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="MessageHeader" type="{http://sap.com/xi/SAPSCORE/SFIN}BusinessDocumentMessageHeader"/&gt;
 *         &lt;element name="JournalEntryHeader" type="{http://sap.com/xi/SAPSCORE/SFIN}JournalEntryHeaderChange" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="JournalEntryGLItem" type="{http://sap.com/xi/SAPSCORE/SFIN}JournalEntryGLItemChange" maxOccurs="unbounded" minOccurs="0"/&gt;
 *         &lt;element name="JournalEntryDebtorCreditorItem" type="{http://sap.com/xi/SAPSCORE/SFIN}JournalEntryDebtorCreditorItemChange" maxOccurs="unbounded" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JournalEntryBulkChangeRequestMsg", propOrder = {
    "messageHeader",
    "journalEntryHeader",
    "journalEntryGLItem",
    "journalEntryDebtorCreditorItem"
})
public class JournalEntryBulkChangeRequestMsg {

    @XmlElement(name = "MessageHeader", required = true)
    protected BusinessDocumentMessageHeader messageHeader;
    @XmlElement(name = "JournalEntryHeader")
    protected List<JournalEntryHeaderChange> journalEntryHeader;
    @XmlElement(name = "JournalEntryGLItem")
    protected List<JournalEntryGLItemChange> journalEntryGLItem;
    @XmlElement(name = "JournalEntryDebtorCreditorItem")
    protected List<JournalEntryDebtorCreditorItemChange> journalEntryDebtorCreditorItem;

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
     * Gets the value of the journalEntryHeader property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the journalEntryHeader property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getJournalEntryHeader().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link JournalEntryHeaderChange }
     * 
     * 
     */
    public List<JournalEntryHeaderChange> getJournalEntryHeader() {
        if (journalEntryHeader == null) {
            journalEntryHeader = new ArrayList<JournalEntryHeaderChange>();
        }
        return this.journalEntryHeader;
    }

    /**
     * Gets the value of the journalEntryGLItem property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the journalEntryGLItem property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getJournalEntryGLItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link JournalEntryGLItemChange }
     * 
     * 
     */
    public List<JournalEntryGLItemChange> getJournalEntryGLItem() {
        if (journalEntryGLItem == null) {
            journalEntryGLItem = new ArrayList<JournalEntryGLItemChange>();
        }
        return this.journalEntryGLItem;
    }

    /**
     * Gets the value of the journalEntryDebtorCreditorItem property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the journalEntryDebtorCreditorItem property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getJournalEntryDebtorCreditorItem().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link JournalEntryDebtorCreditorItemChange }
     * 
     * 
     */
    public List<JournalEntryDebtorCreditorItemChange> getJournalEntryDebtorCreditorItem() {
        if (journalEntryDebtorCreditorItem == null) {
            journalEntryDebtorCreditorItem = new ArrayList<JournalEntryDebtorCreditorItemChange>();
        }
        return this.journalEntryDebtorCreditorItem;
    }

}
