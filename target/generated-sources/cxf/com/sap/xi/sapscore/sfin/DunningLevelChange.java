
package com.sap.xi.sapscore.sfin;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Classe Java de DunningLevelChange complex type.
 * 
 * <p>O seguinte fragmento do esquema especifica o conteúdo esperado contido dentro desta classe.
 * 
 * <pre>
 * &lt;complexType name="DunningLevelChange"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="DunningLevel" type="{http://sap.com/xi/SAPSCORE/SFIN}DunningLevelTypeCode"/&gt;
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
@XmlType(name = "DunningLevelChange", propOrder = {
    "dunningLevel",
    "fieldValueChangeIsRequested"
})
public class DunningLevelChange {

    @XmlElement(name = "DunningLevel", required = true)
    protected DunningLevelTypeCode dunningLevel;
    @XmlElement(name = "FieldValueChangeIsRequested", defaultValue = "false")
    protected boolean fieldValueChangeIsRequested;

    /**
     * Obtém o valor da propriedade dunningLevel.
     * 
     * @return
     *     possible object is
     *     {@link DunningLevelTypeCode }
     *     
     */
    public DunningLevelTypeCode getDunningLevel() {
        return dunningLevel;
    }

    /**
     * Define o valor da propriedade dunningLevel.
     * 
     * @param value
     *     allowed object is
     *     {@link DunningLevelTypeCode }
     *     
     */
    public void setDunningLevel(DunningLevelTypeCode value) {
        this.dunningLevel = value;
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
