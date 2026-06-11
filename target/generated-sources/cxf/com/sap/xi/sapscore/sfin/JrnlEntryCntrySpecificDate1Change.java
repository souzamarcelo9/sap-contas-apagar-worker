
package com.sap.xi.sapscore.sfin;

import javax.xml.datatype.XMLGregorianCalendar;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JrnlEntryCntrySpecificDate1Change complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JrnlEntryCntrySpecificDate1Change"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="JrnlEntryCntrySpecificDate1" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificDate"/&gt;
 *         &lt;element name="FieldValueChangeIsRequested" type="{http://sap.com/xi/SAPSCORE/SFIN}Indicator"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "JrnlEntryCntrySpecificDate1Change", propOrder = {
    "jrnlEntryCntrySpecificDate1",
    "fieldValueChangeIsRequested"
})
public class JrnlEntryCntrySpecificDate1Change {

    @XmlElement(name = "JrnlEntryCntrySpecificDate1", required = true)
    @XmlSchemaType(name = "date")
    protected XMLGregorianCalendar jrnlEntryCntrySpecificDate1;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificDate1.
     * 
     * @return
     *     possible object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public XMLGregorianCalendar getJrnlEntryCntrySpecificDate1() {
        return jrnlEntryCntrySpecificDate1;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificDate1.
     * 
     * @param value
     *     allowed object is
     *     {@link XMLGregorianCalendar }
     *     
     */
    public void setJrnlEntryCntrySpecificDate1(XMLGregorianCalendar value) {
        this.jrnlEntryCntrySpecificDate1 = value;
    }

    /**
     * Obtém o valor da propriedade fieldValueChangeIsRequested.
     * 
     */
    public boolean isFieldValueChangeIsRequested() {
        return fieldValueChangeIsRequested;
    }

    /**
     * Define o valor da propriedade fieldValueChangeIsRequested.
     * 
     */
    public void setFieldValueChangeIsRequested(boolean value) {
        this.fieldValueChangeIsRequested = value;
    }

}
