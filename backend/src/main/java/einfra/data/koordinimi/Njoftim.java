package einfra.data.koordinimi;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Njoftim {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String mesazhi;
    private LocalDate dataDergimit;
    private Boolean eLexuar = false;

    private Long institucionId;

    @ManyToOne
    private Konflikt konflikt;

    public Njoftim() {
    }

    public Long getId() {
        return id;
    }

    public String getMesazhi() {
        return mesazhi;
    }
    public void setMesazhi(String mesazhi) {
        this.mesazhi = mesazhi;
    }

    public LocalDate getDataDergimit() {
        return dataDergimit;
    }
    public void setDataDergimit(LocalDate dataDergimit) {
        this.dataDergimit = dataDergimit;
    }

    public Boolean getELexuar() {
        return eLexuar;
    }
    public void setELexuar(Boolean eLexuar) {
        this.eLexuar = eLexuar;
    }

    public Long getInstitucionId() {
        return institucionId;
    }
    public void setInstitucionId(Long institucionId) {
        this.institucionId = institucionId;
    }

    public Konflikt getKonflikt() {
        return konflikt;
    }
    public void setKonflikt(Konflikt konflikt) {
        this.konflikt = konflikt;
    }
}