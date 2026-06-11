
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de JrnlEntryCntrySpecificRef5Change complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="JrnlEntryCntrySpecificRef5Change"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="JrnlEntryCntrySpecificRef5" type="{http://sap.com/xi/SAPSCORE/SFIN}JrnlEntryCntrySpecificRef4"/&gt;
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
@XmlType(name = "JrnlEntryCntrySpecificRef5Change", propOrder = {
    "jrnlEntryCntrySpecificRef5",
    "fieldValueChangeIsRequested"
})
public class JrnlEntryCntrySpecificRef5Change {

    @XmlElement(name = "JrnlEntryCntrySpecificRef5", required = true)
    protected String jrnlEntryCntrySpecificRef5;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade jrnlEntryCntrySpecificRef5.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getJrnlEntryCntrySpecificRef5() {
        return jrnlEntryCntrySpecificRef5;
    }

    /**
     * Define o valor da propriedade jrnlEntryCntrySpecificRef5.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setJrnlEntryCntrySpecificRef5(String value) {
        this.jrnlEntryCntrySpecificRef5 = value;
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
