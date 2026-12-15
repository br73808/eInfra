package einfra.business.koordinimi;

import java.time.LocalDate;
import java.util.List;

public class KonfliktDTO {

    private Long id;
    private LocalDate dataZbulimit;
    private String statusi;
    private String radhitjaPropozuar;
    private List<Long> punimIds;
    private String rregulli;

    public KonfliktDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public LocalDate getDataZbulimit() { return dataZbulimit; }
    public void setDataZbulimit(LocalDate dataZbulimit) { this.dataZbulimit = dataZbulimit; }

    public String getStatusi() { return statusi; }
    public void setStatusi(String statusi) { this.statusi = statusi; }

    public String getRadhitjaPropozuar() { return radhitjaPropozuar; }
    public void setRadhitjaPropozuar(String radhitjaPropozuar) { this.radhitjaPropozuar = radhitjaPropozuar; }

    public List<Long> getPunimIds() { return punimIds; }
    public void setPunimIds(List<Long> punimIds) { this.punimIds = punimIds; }

    public String getRregulli() { return rregulli; }
    public void setRregulli(String rregulli) { this.rregulli = rregulli; }
}