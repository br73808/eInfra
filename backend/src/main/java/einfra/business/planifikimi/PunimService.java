package einfra.business.planifikimi;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import einfra.data.planifikimi.Institucion;
import einfra.data.planifikimi.InstitucionRepository;
import einfra.data.planifikimi.Punim;
import einfra.data.planifikimi.PunimNentokesor;
import einfra.data.planifikimi.PunimRepository;
import einfra.data.planifikimi.PunimSiperfaqesor;
import einfra.data.planifikimi.SegmentRruge;
import einfra.data.planifikimi.SegmentRrugeRepository;
import einfra.data.planifikimi.StatusiPunimit;

@Service
public class PunimService {

    private final PunimRepository punimRepository;
    private final SegmentRrugeRepository segmentRepository;
    private final InstitucionRepository institucionRepository;
    private final PunimFactory punimFactory;

    public PunimService(PunimRepository punimRepository, SegmentRrugeRepository segmentRepository, InstitucionRepository institucionRepository, PunimFactory punimFactory){
        this.punimRepository = punimRepository;
        this.segmentRepository = segmentRepository;
        this.institucionRepository = institucionRepository;
        this.punimFactory = punimFactory;
    }

    @Transactional
    public PunimDTO regjistroPunim(PunimDTO te, Long institucionId){
        Institucion institucion = institucionRepository.findById(institucionId).orElse(null);
        if (institucion == null){
            throw new IllegalArgumentException("Institucioni nuk ekziston");
        }

        validoTeDhenat(te);

        SegmentRruge segment = segmentRepository.findById(te.getSegmentId()).orElse(null);

        Punim punim = punimFactory.krijo(te);
        punim.setSegment(segment);
        punim.setInstitucion(institucion);

        Punim iRuajtur = punimRepository.save(punim);
        return neDTO(iRuajtur);
    }
    
    public List<PunimDTO> listoPunimet(Long institucionId){
        List<Punim> punimet;
        if (institucionId == null){
            punimet = punimRepository.findAll();
        } else {
            punimet = punimRepository.findByInstitucionId(institucionId);
        }

        List<PunimDTO> rezultati = new ArrayList<>();
        for (Punim punim : punimet){
            rezultati.add(neDTO(punim));
        }
        return rezultati;
    }

    private void validoTeDhenat(PunimDTO te){
        if (te.getSegmentId() == null || !segmentRepository.existsById(te.getSegmentId())) {
            throw new IllegalArgumentException("Segmenti nuk ekziston.");
        }
        if (!"NENTOKESOR".equals(te.getLloji()) && !"SIPERFAQESOR".equals(te.getLloji())) {
            throw new IllegalArgumentException("Lloji i punimit nuk është i vlefshëm.");
        }
        if (te.getDataFillimit() == null || te.getDataPerfundimit() == null) {
            throw new IllegalArgumentException("Data e fillimit dhe e përfundimit janë të detyrueshme.");
        }
        if (te.getDataFillimit().isAfter(te.getDataPerfundimit())) {
            throw new IllegalArgumentException("Data e fillimit duhet të jetë para datës së përfundimit.");
        }
        if (te.getDataFillimit().isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("Data e fillimit nuk mund të jetë në të kaluarën.");
        }
        if("NENTOKESOR".equals(te.getLloji())){
            if (te.getThellesia() == null || te.getThellesia().compareTo(BigDecimal.ZERO) <=0){
             throw new IllegalArgumentException("Thellësia duhet të jetë më e madhe se zero.");
           
        }
        } else {
            if (te.getSiperfaqja() == null || te.getSiperfaqja().compareTo(BigDecimal.ZERO) <= 0) {
                throw new IllegalArgumentException("Sipërfaqja duhet të jetë më e madhe se zero.");
            }
        }
    }

    private boolean lejohetKalimi(StatusiPunimit nga, StatusiPunimit ne) {
        if (nga == StatusiPunimit.DRAFT && ne == StatusiPunimit.I_DERGUAR){
            return true;
        }
        if (nga == StatusiPunimit.I_DERGUAR && ne == StatusiPunimit.I_APROVUAR){
            return true;
        }
        if (nga == StatusiPunimit.I_DERGUAR && ne == StatusiPunimit.I_REFUZUAR){
            return true;
        }
        if (nga == StatusiPunimit.I_REFUZUAR && ne == StatusiPunimit.DRAFT){
            return true;
        }
        if (nga == StatusiPunimit.I_APROVUAR && ne == StatusiPunimit.PERFUNDUAR){
            return true;
        }
        return false;
    }

    private PunimDTO neDTO(Punim punim) {
        PunimDTO te = new PunimDTO();
        te.setId(punim.getId());
        te.setPershkrimi(punim.getPershkrimi());
        te.setDataFillimit(punim.getDataFillimit());
        te.setDataPerfundimit(punim.getDataPerfundimit());
        te.setStatusi(punim.getStatusi().name());
        te.setLloji(punim.getLloji());
        te.setSegmentId(punim.getSegment().getId());
        te.setInstitucionId(punim.getInstitucion().getId());

        if (punim instanceof PunimNentokesor) {
            PunimNentokesor nentokesor = (PunimNentokesor) punim;
            te.setLlojiInstalimit(nentokesor.getLlojiInstalimit());
            te.setThellesia(nentokesor.getThellesia());
        } else if (punim instanceof PunimSiperfaqesor) {
            PunimSiperfaqesor siperfaqesor = (PunimSiperfaqesor) punim;
            te.setLlojiShtreses(siperfaqesor.getLlojiShtreses());
            te.setSiperfaqja(siperfaqesor.getSiperfaqja());
        }
        return te;
    }
    }