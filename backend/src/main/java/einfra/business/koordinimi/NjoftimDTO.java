package einfra.business.koordinimi;

import java.time.LocalDate;

public class NjoftimDTO {

    private Long id;
    private String mesazhi;
    private LocalDate dataDergimit;
    private Boolean eLexuar;

    public NjoftimDTO() {
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getMesazhi() { return mesazhi; }
    public void setMesazhi(String mesazhi) { this.mesazhi = mesazhi; }

    public LocalDate getDataDergimit() { return dataDergimit; }
    public void setDataDergimit(LocalDate dataDergimit) { this.dataDergimit = dataDergimit; }

    public Boolean getELexuar() { return eLexuar; }
    public void setELexuar(Boolean eLexuar) { this.eLexuar = eLexuar; }
}