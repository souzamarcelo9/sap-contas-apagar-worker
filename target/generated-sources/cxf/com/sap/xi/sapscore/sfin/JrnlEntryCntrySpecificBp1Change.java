
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JrnlEntryCntrySpecificBp1Change complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JrnlEntryCntrySpecificBp1Change"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="JrnlEntryCntrySpecificBp1" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificBp1"/&gt;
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
@XmlType(name = "JrnlEntryCntrySpecificBp1Change", propOrder = {
    "jrnlEntryCntrySpecificBp1",
    "fieldValueChangeIsRequested"
})
public class JrnlEntryCntrySpecificBp1Change {

    @XmlElement(name = "JrnlEntryCntrySpecificBp1", required = true)
    protected String jrnlEntryCntrySpecificBp1;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificBp1.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJrnlEntryCntrySpecificBp1() {
        return jrnlEntryCntrySpecificBp1;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificBp1.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJrnlEntryCntrySpecificBp1(String value) {
        this.jrnlEntryCntrySpecificBp1 = value;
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
