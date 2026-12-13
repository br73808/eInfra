package einfra.data.planifikimi;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Institucion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String emri;

    @Enumerated(EnumType.STRING)
    private LlojiInstitucionit lloji;

    private String kontakti;

    public Institucion() {
    }

     public Long getId() {
        return id;
     }

    public String getEmri() {
        return emri;
    }

    public void setEmri(String emri) {
        this.emri = emri;
    }

    public LlojiInstitucionit getLloji(){
        return lloji;
    }

    public void setLloji(LlojiInstitucionit lloji){
        this.lloji = lloji;
    }

    public String getKontakti(){
        return kontakti;
    }

    public void setKontakti(String kontakti){
        this.kontakti = kontakti;
    }
}