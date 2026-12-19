package einfra.business.koordinimi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import einfra.business.planifikimi.PlanifikimiFacade;
import einfra.business.planifikimi.PunimDTO;
import einfra.data.koordinimi.Konflikt;
import einfra.data.koordinimi.KonfliktRepository;
import einfra.data.koordinimi.Koordinator;
import einfra.data.koordinimi.KoordinatorRepository;
import einfra.data.koordinimi.RregullPrioriteti;
import einfra.data.koordinimi.StatusiKonfliktit;

@Service
public class KoordinimService {

    private final PlanifikimiFacade planifikimi;
    private final KonfliktRepository konfliktRepository;
    private final KoordinatorRepository koordinatorRepository;
    private final RregullService rregullService;
    private final NjoftimService njoftimService;

    public KoordinimService(PlanifikimiFacade planifikimi,
                            KonfliktRepository konfliktRepository,
                            KoordinatorRepository koordinatorRepository,
                            RregullService rregullService,
                            NjoftimService njoftimService) {
        this.planifikimi = planifikimi;
        this.konfliktRepository = konfliktRepository;
        this.koordinatorRepository = koordinatorRepository;
        this.rregullService = rregullService;
        this.njoftimService = njoftimService;
    }

    @Transactional
    public List<KonfliktDTO> shqyrtoPunimin(Long punimId, Long koordinatorId) {
        if (koordinatorId == null || !koordinatorRepository.existsById(koordinatorId)) {
            throw new IllegalArgumentException("Koordinatori nuk ekziston.");
        }

        PunimDTO punimi = planifikimi.merrPunimin(punimId);
        if (!"I_DERGUAR".equals(punimi.getStatusi())) {
            throw new IllegalArgumentException("Vetëm punimet e dërguara mund të shqyrtohen.");
        }

        List<Konflikt> ekzistuesit = konfliktRepository.findByPunimIdsContaining(punimId);
        List<PunimDTO> punimetESegmentit = planifikimi.merrPunimetESegmentit(punimi.getSegmentId());

        for (PunimDTO tjetri : punimetESegmentit) {
            boolean kaKonflikt = false;
            for (Konflikt k : ekzistuesit) {
            if (k.getPunimIds().contains(tjetri.getId()) && k.getStatusi() != StatusiKonfliktit.I_ZGJIDHUR) {
                    kaKonflikt = true;
                }
            }

            if (!tjetri.getId().equals(punimId) && !kaKonflikt && mbivendosen(punimi, tjetri)) {
                RregullPrioriteti rregulli = rregullService.gjejRregullin(punimi, tjetri);

                Konflikt konflikt = new Konflikt();
                konflikt.setDataZbulimit(LocalDate.now());
                konflikt.getPunimIds().add(punimi.getId());
                konflikt.getPunimIds().add(tjetri.getId());
                konflikt.setRregulli(rregulli);
                konflikt.setRadhitjaPropozuar(rregullService.radhit(rregulli, punimi, tjetri));
                Konflikt iRuajtur = konfliktRepository.save(konflikt);

                njoftimService.dergo(punimi.getInstitucionId(),
                        "U zbulua konflikt i punimit " + punimi.getId() + " me punimin " + tjetri.getId() + ".", iRuajtur);
                njoftimService.dergo(tjetri.getInstitucionId(),
                        "U zbulua konflikt i punimit " + tjetri.getId() + " me punimin " + punimi.getId() + ".", iRuajtur);
            }
        }

        List<KonfliktDTO> rezultati = new ArrayList<>();
        for (Konflikt k : konfliktRepository.findByPunimIdsContaining(punimId)) {
            rezultati.add(neDTO(k));
        }
        return rezultati;
    }

    @Transactional
    public KonfliktDTO hapKonfliktin(Long id, Long koordinatorId) {
        Konflikt konflikt = konfliktRepository.findById(id).orElse(null);
        if (konflikt == null) {
            throw new IllegalArgumentException("Konflikti nuk u gjet.");
        }
        if (konflikt.getStatusi() != StatusiKonfliktit.I_ZBULUAR) {
            throw new IllegalArgumentException("Vetëm konfliktet e zbuluara mund të merren në shqyrtim.");
        }
        if (koordinatorId == null) {
            throw new IllegalArgumentException("Koordinatori nuk ekziston.");
        }
        Koordinator koordinator = koordinatorRepository.findById(koordinatorId).orElse(null);
        if (koordinator == null) {
            throw new IllegalArgumentException("Koordinatori nuk ekziston.");
        }

        konflikt.setStatusi(StatusiKonfliktit.NE_SHQYRTIM);
        konflikt.setKoordinator(koordinator);
        Konflikt iRuajtur = konfliktRepository.save(konflikt);
        return neDTO(iRuajtur);
    }

        @Transactional
    public void aprovoPunimin(Long punimId, Long koordinatorId) {
        if (koordinatorId == null || !koordinatorRepository.existsById(koordinatorId)) {
            throw new IllegalArgumentException("Koordinatori nuk ekziston.");
        }

        List<Konflikt> konfliktet = konfliktRepository.findByPunimIdsContaining(punimId);
        for (Konflikt k : konfliktet) {
            if (k.getStatusi() == StatusiKonfliktit.I_ZBULUAR) {
                throw new IllegalArgumentException("Punimi ka konflikte që ende nuk janë marrë në shqyrtim.");
            }
        }

        PunimDTO punimi = planifikimi.ndryshoStatusin(punimId, "I_APROVUAR", koordinatorId);

        for (Konflikt k : konfliktet) {
            if (k.getStatusi() == StatusiKonfliktit.NE_SHQYRTIM) {
                k.setStatusi(StatusiKonfliktit.I_ZGJIDHUR);
                konfliktRepository.save(k);
            }
        }

        njoftimService.dergo(punimi.getInstitucionId(),
                "Punimi " + punimId + " u aprovua.", null);
    }

    @Transactional
    public void refuzoPunimin(Long punimId, String arsyeja, Long koordinatorId) {
        if (koordinatorId == null || !koordinatorRepository.existsById(koordinatorId)) {
            throw new IllegalArgumentException("Koordinatori nuk ekziston.");
        }
        if (arsyeja == null || arsyeja.isBlank()) {
            throw new IllegalArgumentException("Arsyeja e refuzimit është e detyrueshme.");
        }

        List<Konflikt> konfliktet = konfliktRepository.findByPunimIdsContaining(punimId);
        for (Konflikt k : konfliktet) {
            if (k.getStatusi() == StatusiKonfliktit.I_ZBULUAR) {
                throw new IllegalArgumentException("Punimi ka konflikte që ende nuk janë marrë në shqyrtim.");
            }
        }

        PunimDTO punimi = planifikimi.ndryshoStatusin(punimId, "I_REFUZUAR", koordinatorId);

        for (Konflikt k : konfliktet) {
            if (k.getStatusi() == StatusiKonfliktit.NE_SHQYRTIM) {
                k.setStatusi(StatusiKonfliktit.I_ZGJIDHUR);
                konfliktRepository.save(k);
            }
        }

        njoftimService.dergo(punimi.getInstitucionId(),
                "Punimi " + punimId + " u refuzua. Arsyeja: " + arsyeja, null);
    }

    private boolean mbivendosen(PunimDTO a, PunimDTO b) {
        return !a.getDataFillimit().isAfter(b.getDataPerfundimit())
                && !b.getDataFillimit().isAfter(a.getDataPerfundimit());
    }

    private KonfliktDTO neDTO(Konflikt konflikt) {
        KonfliktDTO te = new KonfliktDTO();
        te.setId(konflikt.getId());
        te.setDataZbulimit(konflikt.getDataZbulimit());
        te.setStatusi(konflikt.getStatusi().name());
        te.setRadhitjaPropozuar(konflikt.getRadhitjaPropozuar());
        te.setPunimIds(new ArrayList<>(konflikt.getPunimIds()));
        if (konflikt.getRregulli() != null) {
            te.setRregulli(konflikt.getRregulli().getEmertimi());
        }
        return te;
    }
}