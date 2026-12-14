package einfra.data.planifikimi;

import java.math.BigDecimal;

import jakarta.persistence.Entity;

@Entity
public class PunimNentokesor extends Punim {

    private String llojiInstalimit;
    private BigDecimal thellesia;

    public PunimNentokesor(){
    }

    @Override
    public String getLloji(){
        return "NENTOKESOR";
    }

    public String getLlojiInstalimit(){
        return llojiInstalimit;
    }
    public void setLlojiInstalimit(String llojiInstalimit){
        this.llojiInstalimit = llojiInstalimit;
    }

    public BigDecimal getThellesia(){
        return thellesia;
    }
    public void setThellesia(BigDecimal thellesia){
        this.thellesia = thellesia;
    }
}