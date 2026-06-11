
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JrnlEntryCntrySpecificRef4Change complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JrnlEntryCntrySpecificRef4Change"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef4" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef4"/&gt;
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
@XmlType(name = "JrnlEntryCntrySpecificRef4Change", propOrder = {
    "jrnlEntryCntrySpecificRef4",
    "fieldValueChangeIsRequested"
})
public class JrnlEntryCntrySpecificRef4Change {

    @XmlElement(name = "JrnlEntryCntrySpecificRef4", required = true)
    protected String jrnlEntryCntrySpecificRef4;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef4.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJrnlEntryCntrySpecificRef4() {
        return jrnlEntryCntrySpecificRef4;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef4.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJrnlEntryCntrySpecificRef4(String value) {
        this.jrnlEntryCntrySpecificRef4 = value;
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
