
package com.sap.xi.sapscore.sfin;

import javax.xml.datatype.Duration;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de NetPaymentDaysChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="NetPaymentDaysChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="NetPaymentDays" type="{http://sap.com/xi/SAPSCORE/SFIN}DAY_Duration"/&gt;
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
@XmlType(name = "NetPaymentDaysChange", propOrder = {
    "netPaymentDays",
    "fieldValueChangeIsRequested"
})
public class NetPaymentDaysChange {

    @XmlElement(name = "NetPaymentDays", required = true)
    protected Duration netPaymentDays;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade netPaymentDays.
     * 
     * @return
     *     possible object is
     *     {@link Duration }
     *     
     */
    public Duration getNetPaymentDays() {
        return netPaymentDays;
    }

    /**
     * Define o valor da propriedade netPaymentDays.
     * 
     * @param value
     *     allowed object is
     *     {@link Duration }
     *     
     */
    public void setNetPaymentDays(Duration value) {
        this.netPaymentDays = value;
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
