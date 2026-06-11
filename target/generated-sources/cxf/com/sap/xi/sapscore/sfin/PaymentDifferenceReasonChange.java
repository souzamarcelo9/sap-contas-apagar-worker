
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de PaymentDifferenceReasonChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="PaymentDifferenceReasonChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="PaymentDifferenceReason" type="{http://sap.com/xi/SAPSCORE/SFIN}ReasonCode"/&gt;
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
@XmlType(name = "PaymentDifferenceReasonChange", propOrder = {
    "paymentDifferenceReason",
    "fieldValueChangeIsRequested"
})
public class PaymentDifferenceReasonChange {

    @XmlElement(name = "PaymentDifferenceReason", required = true)
    protected String paymentDifferenceReason;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade paymentDifferenceReason.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPaymentDifferenceReason() {
        return paymentDifferenceReason;
    }

    /**
     * Define o valor da propriedade paymentDifferenceReason.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPaymentDifferenceReason(String value) {
        this.paymentDifferenceReason = value;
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
