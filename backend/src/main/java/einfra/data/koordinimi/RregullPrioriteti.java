package einfra.data.koordinimi;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class RregullPrioriteti {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emertimi;
    private String pershkrimi;
    private int prioriteti;
    private Boolean aktiv = true;

    public RregullPrioriteti() {
    }

    public Long getId() {
        return id;
    }

    public String getEmertimi() {
        return emertimi;
    }

    public void setEmertimi(String emertimi) {
        this.emertimi = emertimi;
    }

    public String getPershkrimi() {
        return pershkrimi;
    }

    public void setPershkrimi(String pershkrimi) {
        this.pershkrimi = pershkrimi;
    }

    public int getPrioriteti() {
        return prioriteti;
    }

    public void setPrioriteti(int prioriteti) {
        this.prioriteti = prioriteti;
    }

    public Boolean getAktiv() {
        return aktiv;
    }

    public void setAktiv(Boolean aktiv) {
        this.aktiv = aktiv;
    }
}