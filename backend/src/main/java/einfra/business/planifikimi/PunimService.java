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
public class PunimService implements PlanifikimiFacade {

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

    @Transactional 
    public PunimDTO ndryshoPunim(Long id, PunimDTO te, Long institucionId){
     Punim punim = punimRepository.findById(id).orElse(null);
        if (punim == null || !punim.getInstitucion().getId().equals(institucionId)) {
            throw new IllegalArgumentException("Punimi nuk u gjet.");
        }
        if (punim.getStatusi() != StatusiPunimit.DRAFT && punim.getStatusi() != StatusiPunimit.I_REFUZUAR) {
            throw new IllegalArgumentException("Punimi mund të ndryshohet vetëm kur është DRAFT ose I_REFUZUAR.");
        }
        if (!punim.getLloji().equals(te.getLloji())) {
            throw new IllegalArgumentException("Lloji i punimit nuk mund të ndryshohet.");
        }


    validoTeDhenat(te);

        punim.setPershkrimi(te.getPershkrimi());
        punim.setDataFillimit(te.getDataFillimit());
        punim.setDataPerfundimit(te.getDataPerfundimit());
        punim.setSegment(segmentRepository.findById(te.getSegmentId()).orElse(null));

        if (punim instanceof PunimNentokesor) {
            PunimNentokesor nentokesor = (PunimNentokesor) punim;
            nentokesor.setLlojiInstalimit(te.getLlojiInstalimit());
            nentokesor.setThellesia(te.getThellesia());
        } else if (punim instanceof PunimSiperfaqesor) {
            PunimSiperfaqesor siperfaqesor = (PunimSiperfaqesor) punim;
            siperfaqesor.setLlojiShtreses(te.getLlojiShtreses());
            siperfaqesor.setSiperfaqja(te.getSiperfaqja());
        }

        if (lejohetKalimi(punim.getStatusi(), StatusiPunimit.DRAFT)) {
            punim.setStatusi(StatusiPunimit.DRAFT);
        }

        Punim iRuajtur = punimRepository.save(punim);
        return neDTO(iRuajtur);
    }

    @Transactional 
    public PunimDTO dergoPerAprovim(Long id, Long institucionId){
        Punim punim = punimRepository.findById(id).orElse(null);
        if (punim == null || !punim.getInstitucion().getId().equals(institucionId)){
            throw new IllegalArgumentException("Punimi nuk u gjet.");
        }
        if (!lejohetKalimi(punim.getStatusi(), StatusiPunimit.I_DERGUAR)){
            throw new IllegalArgumentException("Vetëm punimet DRAFT mund të dërgohen për aprovim.");
        }

        punim.setStatusi(StatusiPunimit.I_DERGUAR);
        Punim iRuajtur = punimRepository.save(punim);
        return neDTO(iRuajtur);
    }

    @Transactional 
    public PunimDTO shenoPerfunduar(Long id, Long institucionId){
        Punim punim = punimRepository.findById(id).orElse(null);
        if (punim == null || !punim.getInstitucion().getId().equals(institucionId)){
            throw new IllegalArgumentException("Punimi nuk u gjet.");
        }
        if (!lejohetKalimi(punim.getStatusi(), StatusiPunimit.PERFUNDUAR)){
            throw new IllegalArgumentException("Vetëm punimet e aprovuara mund të shënohen të përfunduara.");

        }
        if (LocalDate.now().isBefore(punim.getDataFillimit())){
            throw new IllegalArgumentException("Punimi ende nuk ka filluar.");
        }

        punim.setStatusi(StatusiPunimit.PERFUNDUAR);
        Punim iRuajtur = punimRepository.save(punim);
        return neDTO(iRuajtur);
    }

      @Override
    public PunimDTO merrPunimin(Long id) {
        Punim punim = punimRepository.findById(id).orElse(null);
        if (punim == null) {
            throw new IllegalArgumentException("Punimi nuk u gjet.");
        }
        return neDTO(punim);
    }

    @Override
    public List<PunimDTO> merrPunimetESegmentit(Long segmentId) {
        if (!segmentRepository.existsById(segmentId)) {
            throw new IllegalArgumentException("Segmenti nuk ekziston.");
        }

        List<PunimDTO> rezultati = new ArrayList<>();
        for (Punim punim : punimRepository.findBySegmentId(segmentId)) {
            if (punim.getStatusi() == StatusiPunimit.I_DERGUAR || punim.getStatusi() == StatusiPunimit.I_APROVUAR) {
                rezultati.add(neDTO(punim));
            }
        }
        return rezultati;
    }

    @Override
    @Transactional
    public PunimDTO ndryshoStatusin(Long id, String statusiRi, Long koordinatorId) {
        Punim punim = punimRepository.findById(id).orElse(null);
        if (punim == null) {
            throw new IllegalArgumentException("Punimi nuk u gjet.");
        }
        if (koordinatorId == null) {
            throw new IllegalArgumentException("Koordinatori është i detyrueshëm.");
        }
        if (!"I_APROVUAR".equals(statusiRi) && !"I_REFUZUAR".equals(statusiRi)) {
            throw new IllegalArgumentException("Statusi i ri duhet të jetë I_APROVUAR ose I_REFUZUAR.");
        }

        StatusiPunimit iRi = StatusiPunimit.valueOf(statusiRi);
        if (!lejohetKalimi(punim.getStatusi(), iRi)) {
            throw new IllegalArgumentException("Vetëm punimet e dërguara mund të aprovohen ose refuzohen.");
        }

        punim.setStatusi(iRi);
        punim.setKoordinatorId(koordinatorId);
        Punim iRuajtur = punimRepository.save(punim);
        return neDTO(iRuajtur);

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