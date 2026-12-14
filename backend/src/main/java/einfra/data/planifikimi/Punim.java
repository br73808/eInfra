package einfra.data.planifikimi;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.EnumType;
import jakarta.persistence.ManyToOne;

@Entity
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
public abstract class Punim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String pershkrimi;
    private LocalDate dataFillimit;
    private LocalDate dataPerfundimit;

    @Enumerated(EnumType.STRING)
    private StatusiPunimit statusi = StatusiPunimit.DRAFT;

    private Long koordinatorId;

    @ManyToOne
    private SegmentRruge segment;

    @ManyToOne
    private Institucion institucion;

    public Punim() {
    }

    public abstract String getLloji();

    public Long getId() {
        return id;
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

    public StatusiPunimit getStatusi(){
        return statusi;
    }
    public void setStatusi(StatusiPunimit statusi){
        this.statusi = statusi;
    }

    public Long getKoordinatorId(){
        return koordinatorId;
    }
    public void setKoordinatorId(Long koordinatorId){
        this.koordinatorId = koordinatorId;
    }

    public SegmentRruge getSegment(){
        return segment;
    }
    public void setSegment(SegmentRruge segment){
        this.segment = segment;
    }

    public Institucion getInstitucion(){
        return institucion;
    }
    public void setInstitucion(Institucion institucion){
        this.institucion = institucion;
    }

}
