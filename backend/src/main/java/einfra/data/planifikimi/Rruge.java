package einfra.data.planifikimi;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Rruge {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emri;
    private String komuna;

    public Rruge(){
    }

    public Long getId(){
        return id;
    }

    public String getEmri(){
        return emri;
    }
    public void setEmri(String emri){
        this.emri = emri;
    }

    public String getKomuna(){
        return komuna;
    }

    public void setKomuna(String komuna){
        this.komuna = komuna;
    }
}