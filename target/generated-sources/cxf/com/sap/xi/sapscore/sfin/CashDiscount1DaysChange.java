
package com.sap.xi.sapscore.sfin;

import javax.xml.datatype.Duration;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de CashDiscount1DaysChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="CashDiscount1DaysChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="CashDiscount1Days" type="{http://sap.com/xi/SAPSCORE/SFIN}DAY_Duration"/&gt;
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
@XmlType(name = "CashDiscount1DaysChange", propOrder = {
    "cashDiscount1Days",
    "fieldValueChangeIsRequested"
})
public class CashDiscount1DaysChange {

    @XmlElement(name = "CashDiscount1Days", required = true)
    protected Duration cashDiscount1Days;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade cashDiscount1Days.
     * 
     * @return
     *     possible object is
     *     {@link Duration }
     *     
     */
    public Duration getCashDiscount1Days() {
        return cashDiscount1Days;
    }

    /**
     * Define o valor da propriedade cashDiscount1Days.
     * 
     * @param value
     *     allowed object is
     *     {@link Duration }
     *     
     */
    public void setCashDiscount1Days(Duration value) {
        this.cashDiscount1Days = value;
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
