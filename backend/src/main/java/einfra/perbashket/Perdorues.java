package einfra.perbashket;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Perdorues {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String email;

    private String fjalekalimi;

    @Enumerated(EnumType.STRING)
    private Roli roli;

    private Long institucionId;
    private Long koordinatorId;

    public Perdorues() {
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getFjalekalimi() {
        return fjalekalimi;
    }
    public void setFjalekalimi(String fjalekalimi) {
        this.fjalekalimi = fjalekalimi;
    }

    public Roli getRoli() {
        return roli;
    }
    public void setRoli(Roli roli) {
        this.roli = roli;
    }

    public Long getInstitucionId() {
        return institucionId;
    }
    public void setInstitucionId(Long institucionId) {
        this.institucionId = institucionId;
    }

    public Long getKoordinatorId() {
        return koordinatorId;
    }
    public void setKoordinatorId(Long koordinatorId) {
        this.koordinatorId = koordinatorId;
    }
}