package einfra.business.koordinimi;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import einfra.data.koordinimi.Konflikt;
import einfra.data.koordinimi.Njoftim;
import einfra.data.koordinimi.NjoftimRepository;

@Service
public class NjoftimService {

    private final NjoftimRepository njoftimRepository;

    public NjoftimService(NjoftimRepository njoftimRepository) {
        this.njoftimRepository = njoftimRepository;
    }

    @Transactional
    public void dergo(Long institucionId, String mesazhi, Konflikt konflikt) {
        Njoftim njoftim = new Njoftim();
        njoftim.setInstitucionId(institucionId);
        njoftim.setMesazhi(mesazhi);
        njoftim.setDataDergimit(LocalDate.now());
        njoftim.setKonflikt(konflikt);
        njoftimRepository.save(njoftim);
    }

    public List<NjoftimDTO> listoNjoftimet(Long institucionId) {
        List<Njoftim> njoftimet = njoftimRepository.findByInstitucionIdOrderByDataDergimitDesc(institucionId);

        List<NjoftimDTO> rezultati = new ArrayList<>();
        for (Njoftim njoftim : njoftimet) {
            NjoftimDTO te = new NjoftimDTO();
            te.setId(njoftim.getId());
            te.setMesazhi(njoftim.getMesazhi());
            te.setDataDergimit(njoftim.getDataDergimit());
            te.setELexuar(njoftim.getELexuar());
            rezultati.add(te);
        }
        return rezultati;
    }

    @Transactional
    public void shenoTeLexuar(Long id, Long institucionId) {
        Njoftim njoftim = njoftimRepository.findById(id).orElse(null);
        if (njoftim == null || !njoftim.getInstitucionId().equals(institucionId)) {
            throw new IllegalArgumentException("Njoftimi nuk u gjet.");
        }
        njoftim.setELexuar(true);
        njoftimRepository.save(njoftim);
    }
}