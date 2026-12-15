package einfra.business.koordinimi;

public class RregullDTO {

    private Long id;
    private String emertimi;
    private String pershkrimi;
    private int prioriteti;
    private Boolean aktiv;

    public RregullDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmertimi() { return emertimi; }
    public void setEmertimi(String emertimi) { this.emertimi = emertimi; }

    public String getPershkrimi() { return pershkrimi; }
    public void setPershkrimi(String pershkrimi) { this.pershkrimi = pershkrimi; }

    public int getPrioriteti() { return prioriteti; }
    public void setPrioriteti(int prioriteti) { this.prioriteti = prioriteti; }

    public Boolean getAktiv() { return aktiv; }
    public void setAktiv(Boolean aktiv) { this.aktiv = aktiv; }
}