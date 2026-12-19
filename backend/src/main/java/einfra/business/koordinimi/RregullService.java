package einfra.business.koordinimi;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import einfra.business.planifikimi.PunimDTO;
import einfra.data.koordinimi.RregullPrioriteti;
import einfra.data.koordinimi.RregullPrioritetiRepository;

@Service
public class RregullService {

    private final RregullPrioritetiRepository rregullRepository;
    private final Map<String, StrategjiRadhitjeje> strategjite;

    public RregullService(RregullPrioritetiRepository rregullRepository,
                          Map<String, StrategjiRadhitjeje> strategjite) {
        this.rregullRepository = rregullRepository;
        this.strategjite = strategjite;
    }

    public RregullPrioriteti gjejRregullin(PunimDTO a, PunimDTO b) {
        List<RregullPrioriteti> rregullat = rregullRepository.findByAktivTrueOrderByPrioritetiAsc();
        for (RregullPrioriteti rregulli : rregullat) {
            StrategjiRadhitjeje strategjia = strategjite.get(rregulli.getEmertimi());
            if (strategjia != null && strategjia.vlen(a, b)) {
                return rregulli;
            }
        }
        return null;
    }

    public String radhit(RregullPrioriteti rregulli, PunimDTO a, PunimDTO b) {
        if (rregulli == null) {
            return null;
        }
        StrategjiRadhitjeje strategjia = strategjite.get(rregulli.getEmertimi());
        List<PunimDTO> radha = strategjia.radhit(a, b);
        return "Punimi " + radha.get(0).getId() + " para punimit " + radha.get(1).getId();
    }

    public List<RregullDTO> listoRregullat() {
        List<RregullDTO> rezultati = new ArrayList<>();
        for (RregullPrioriteti rregulli : rregullRepository.findAll(Sort.by("prioriteti"))) {
            rezultati.add(neDTO(rregulli));
        }
        return rezultati;
    }

    @Transactional
    public RregullDTO shtoRregull(RregullDTO te) {
        if (!strategjite.containsKey(te.getEmertimi())) {
            throw new IllegalArgumentException("Nuk ekziston strategji me këtë emër.");
        }
        if (te.getPrioriteti() <= 0) {
            throw new IllegalArgumentException("Prioriteti duhet të jetë më i madh se zero.");
        }

        RregullPrioriteti rregulli = new RregullPrioriteti();
        rregulli.setEmertimi(te.getEmertimi());
        rregulli.setPershkrimi(te.getPershkrimi());
        rregulli.setPrioriteti(te.getPrioriteti());
        rregulli.setAktiv(true);

        RregullPrioriteti iRuajtur = rregullRepository.save(rregulli);
        return neDTO(iRuajtur);
    }

    @Transactional
    public RregullDTO ndryshoAktivitetin(Long id) {
        RregullPrioriteti rregulli = rregullRepository.findById(id).orElse(null);
        if (rregulli == null) {
            throw new IllegalArgumentException("Rregulli nuk u gjet.");
        }
        rregulli.setAktiv(!rregulli.getAktiv());

        RregullPrioriteti iRuajtur = rregullRepository.save(rregulli);
        return neDTO(iRuajtur);
    }

    private RregullDTO neDTO(RregullPrioriteti rregulli) {
        RregullDTO te = new RregullDTO();
        te.setId(rregulli.getId());
        te.setEmertimi(rregulli.getEmertimi());
        te.setPershkrimi(rregulli.getPershkrimi());
        te.setPrioriteti(rregulli.getPrioriteti());
        te.setAktiv(rregulli.getAktiv());
        return te;
    }
}