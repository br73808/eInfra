package einfra.perbashket;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PerdoruesService {

    private final PerdoruesRepository perdoruesRepository;
    private final KycjaService kycjaService;

    public PerdoruesService(PerdoruesRepository perdoruesRepository, KycjaService kycjaService) {
        this.perdoruesRepository = perdoruesRepository;
        this.kycjaService = kycjaService;
    }

    public List<PerdoruesDTO> listoPerdoruesit(String roli) {
        kontrolloAdminin(roli);

        List<PerdoruesDTO> lista = new ArrayList<>();
        for (Perdorues perdoruesi : perdoruesRepository.findAll()) {
            lista.add(neDTO(perdoruesi));
        }
        return lista;
    }

    @Transactional
    public PerdoruesDTO shtoPerdorues(PerdoruesDTO te, String roli) {
        kontrolloAdminin(roli);

        if (te.getEmail() == null || te.getEmail().isBlank()) {
            throw new IllegalArgumentException("Email-i është i detyrueshëm.");
        }
        if (perdoruesRepository.findByEmail(te.getEmail()) != null) {
            throw new IllegalArgumentException("Ekziston tashmë një përdorues me këtë email.");
        }
        if (te.getFjalekalimi() == null || te.getFjalekalimi().length() < 6) {
            throw new IllegalArgumentException("Fjalëkalimi duhet të ketë të paktën 6 karaktere.");
        }

        Perdorues perdoruesi = new Perdorues();
        perdoruesi.setEmail(te.getEmail());
        perdoruesi.setFjalekalimi(kycjaService.enkripto(te.getFjalekalimi()));

        if ("INSTITUCION".equals(te.getRoli())) {
            if (te.getInstitucionId() == null) {
                throw new IllegalArgumentException("Për rolin INSTITUCION duhet ID-ja e institucionit.");
            }
            perdoruesi.setRoli(Roli.INSTITUCION);
            perdoruesi.setInstitucionId(te.getInstitucionId());
        } else if ("KOORDINATOR".equals(te.getRoli())) {
            if (te.getKoordinatorId() == null) {
                throw new IllegalArgumentException("Për rolin KOORDINATOR duhet ID-ja e koordinatorit.");
            }
            perdoruesi.setRoli(Roli.KOORDINATOR);
            perdoruesi.setKoordinatorId(te.getKoordinatorId());
        } else {
            throw new IllegalArgumentException("Roli duhet të jetë INSTITUCION ose KOORDINATOR.");
        }

        Perdorues iRuajtur = perdoruesRepository.save(perdoruesi);
        return neDTO(iRuajtur);
    }

     @Transactional
    public void fshiPerdorues(Long id, String roli) {
        kontrolloAdminin(roli);

        Perdorues perdoruesi = perdoruesRepository.findById(id).orElse(null);
        if (perdoruesi == null) {
            throw new IllegalArgumentException("Përdoruesi nuk u gjet.");
        }
        if (perdoruesi.getRoli() == Roli.ADMIN) {
            throw new IllegalArgumentException("Administratori nuk mund të fshihet.");
        }

        perdoruesRepository.delete(perdoruesi);
    }
    
    private void kontrolloAdminin(String roli) {
        if (!"ADMIN".equals(roli)) {
            throw new IllegalArgumentException("Vetëm administratori mund t'i menaxhojë përdoruesit.");
        }
    }

    private PerdoruesDTO neDTO(Perdorues perdoruesi) {
        PerdoruesDTO te = new PerdoruesDTO();
        te.setId(perdoruesi.getId());
        te.setEmail(perdoruesi.getEmail());
        te.setRoli(perdoruesi.getRoli().name());
        te.setInstitucionId(perdoruesi.getInstitucionId());
        te.setKoordinatorId(perdoruesi.getKoordinatorId());
        return te;
    }
}