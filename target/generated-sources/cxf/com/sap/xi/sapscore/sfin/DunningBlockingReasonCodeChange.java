
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de DunningBlockingReasonCodeChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="DunningBlockingReasonCodeChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="DunningBlockingReasonCode" type="{http://sap.com/xi/SAPSCORE/SFIN}DunningBlockingReasonCode"/&gt;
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
@XmlType(name = "DunningBlockingReasonCodeChange", propOrder = {
    "dunningBlockingReasonCode",
    "fieldValueChangeIsRequested"
})
public class DunningBlockingReasonCodeChange {

    @XmlElement(name = "DunningBlockingReasonCode", required = true)
    protected DunningBlockingReasonCode dunningBlockingReasonCode;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade dunningBlockingReasonCode.
     * 
     * @return
     *     possible object is
     *     {@link DunningBlockingReasonCode }
     *     
     */
    public DunningBlockingReasonCode getDunningBlockingReasonCode() {
        return dunningBlockingReasonCode;
    }

    /**
     * Define o valor da propriedade dunningBlockingReasonCode.
     * 
     * @param value
     *     allowed object is
     *     {@link DunningBlockingReasonCode }
     *     
     */
    public void setDunningBlockingReasonCode(DunningBlockingReasonCode value) {
        this.dunningBlockingReasonCode = value;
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
