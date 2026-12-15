package einfra.business.planifikimi;

import java.math.BigDecimal;
import java.time.LocalDate;

public class PunimDTO {

    private Long id;
    private String pershkrimi;
    private LocalDate dataFillimit;
    private LocalDate dataPerfundimit;
    private String statusi;
    private String lloji;
    private Long segmentId;
    private Long institucionId;
    private String llojiInstalimit;
    private BigDecimal thellesia;
    private String llojiShtreses;
    private BigDecimal siperfaqja;

    public PunimDTO(){
    }

    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }

    public String getPershkrimi(){
        return pershkrimi;
    }
    public void setPershkrimi(String pershkrimi){
        this.pershkrimi = pershkrimi;
    }

    public LocalDate getDataFillimit(){
        return dataFillimit;
    }
    public void setDataFillimit(LocalDate dataFillimit){
        this.dataFillimit = dataFillimit;
    }

    public LocalDate getDataPerfundimit(){
        return dataPerfundimit;
    }
    public void setDataPerfundimit(LocalDate dataPerfundimit){
        this.dataPerfundimit = dataPerfundimit;
    }

    public String getStatusi(){
        return statusi;
    }
    public void setStatusi(String statusi){
        this.statusi = statusi;
    }

    public String getLloji(){
        return lloji;
    }
    public void setLloji(String lloji){
        this.lloji = lloji;
    }
    public Long getSegmentId() {
        return segmentId;
    }
    public void setSegmentId(Long segmentId){
        this.segmentId = segmentId;
    }

    public Long getInstitucionId(){
        return institucionId;
    }
    public void setInstitucionId(Long institucionId){
        this.institucionId = institucionId;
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