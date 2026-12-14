package einfra.data.planifikimi;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

@Entity
public class PunimSiperfaqesor extends Punim {

    private String llojiShtreses;
    private BigDecimal siperfaqja;

    public PunimSiperfaqesor(){
    }

    @Override
    public String getLloji(){
        return "SIPERFAQESOR";
    }

    public String getLlojiShtreses(){
        return llojiShtreses;
    }
    public void setLlojiShtreses(String llojiShtreses){
        this.llojiShtreses = llojiShtreses;
    }

    public BigDecimal getSiperfaqja(){
        return siperfaqja;
    }
    public void setSiperfaqja(BigDecimal siperfaqja){
        this.siperfaqja = siperfaqja;
    }

}