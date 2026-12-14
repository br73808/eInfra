package einfra.data.planifikimi;

import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class SegmentRruge{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String kodi;
    private BigDecimal kmFillimi;
    private BigDecimal kmMbarimi;

    @ManyToOne
    private Rruge rruga;

    public SegmentRruge(){
    }
    public Long getId(){
        return id;
    }

    public String getKodi(){
        return kodi;
    }
    public void setKodi(String kodi){
        this.kodi = kodi;
    }
    
    public BigDecimal getKmFillimi(){
        return kmFillimi;
    }
    public void setKmFillimi(BigDecimal kmFillimi){
        this.kmFillimi = kmFillimi;
    }
    
   public BigDecimal getKmMbarimi(){
    return kmMbarimi;
   }
   public void setKmMbarimi(BigDecimal kmMbarimi){
    this.kmMbarimi = kmMbarimi;
   }

   public Rruge getRruga(){
    return rruga;
   }
   public void setRruga(Rruge rruga){
    this.rruga = rruga;
   }
}