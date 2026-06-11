
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import jakarta.xml.bind.annotation.adapters.CollapsedStringAdapter;
import jakarta.xml.bind.annotation.adapters.XmlJavaTypeAdapter;


/**
 * <p>Classe Java de SupplyingCountryChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="SupplyingCountryChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="SupplyingCountry" type="{http://sap.com/xi/SAPSCORE/SFIN}CountryCode"/&gt;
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
@XmlType(name = "SupplyingCountryChange", propOrder = {
    "supplyingCountry",
    "fieldValueChangeIsRequested"
})
public class SupplyingCountryChange {

    @XmlElement(name = "SupplyingCountry", required = true)
    @XmlJavaTypeAdapter(CollapsedStringAdapter.class)
    @XmlSchemaType(name = "token")
    protected String supplyingCountry;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade supplyingCountry.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSupplyingCountry() {
        return supplyingCountry;
    }

    /**
     * Define o valor da propriedade supplyingCountry.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSupplyingCountry(String value) {
        this.supplyingCountry = value;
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
