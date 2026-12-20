package einfra.perbashket;

public class PerdoruesDTO {

    private Long id;
    private String email;
    private String fjalekalimi;
    private String roli;
    private Long institucionId;
    private Long koordinatorId;

    public PerdoruesDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getFjalekalimi() { return fjalekalimi; }
    public void setFjalekalimi(String fjalekalimi) { this.fjalekalimi = fjalekalimi; }

    public String getRoli() { return roli; }
    public void setRoli(String roli) { this.roli = roli; }

    public Long getInstitucionId() { return institucionId; }
    public void setInstitucionId(Long institucionId) { this.institucionId = institucionId; }

    public Long getKoordinatorId() { return koordinatorId; }
    public void setKoordinatorId(Long koordinatorId) { this.koordinatorId = koordinatorId; }
}