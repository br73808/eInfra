package einfra.data.koordinimi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class Konflikt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate dataZbulimit;

    @Enumerated(EnumType.STRING)
    private StatusiKonfliktit statusi = StatusiKonfliktit.I_ZBULUAR;

    private String radhitjaPropozuar;

    @ElementCollection
    private List<Long> punimIds = new ArrayList<>();

    @ManyToOne
    private Koordinator koordinator;

    @ManyToOne
    private RregullPrioriteti rregulli;

    public Konflikt() {
    }

    public Long getId() {
        return id;
    }

    public LocalDate getDataZbulimit() {
        return dataZbulimit;
    }

    public void setDataZbulimit(LocalDate dataZbulimit) {
        this.dataZbulimit = dataZbulimit;
    }

    public StatusiKonfliktit getStatusi() {
        return statusi;
    }

    public void setStatusi(StatusiKonfliktit statusi) {
        this.statusi = statusi;
    }

    public String getRadhitjaPropozuar() {
        return radhitjaPropozuar;
    }

    public void setRadhitjaPropozuar(String radhitjaPropozuar) {
        this.radhitjaPropozuar = radhitjaPropozuar;
    }

    public List<Long> getPunimIds() {
        return punimIds;
    }

    public void setPunimIds(List<Long> punimIds) {
        this.punimIds = punimIds;
    }

    public Koordinator getKoordinator() {
        return koordinator;
    }

    public void setKoordinator(Koordinator koordinator) {
        this.koordinator = koordinator;
    }

    public RregullPrioriteti getRregulli() {
        return rregulli;
    }

    public void setRregulli(RregullPrioriteti rregulli) {
        this.rregulli = rregulli;
    }
}