package einfra.perbashket;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.HexFormat;

import org.springframework.stereotype.Service;

@Service
public class KycjaService {

    private final PerdoruesRepository perdoruesRepository;

    public KycjaService(PerdoruesRepository perdoruesRepository) {
        this.perdoruesRepository = perdoruesRepository;
    }

    public KycjaDTO kycu(String email, String fjalekalimi) {
        if (email == null || fjalekalimi == null) {
            throw new IllegalArgumentException("Email-i dhe fjalëkalimi janë të detyrueshëm.");
        }

        Perdorues perdoruesi = perdoruesRepository.findByEmail(email);
        if (perdoruesi == null || !perdoruesi.getFjalekalimi().equals(enkripto(fjalekalimi))) {
            throw new IllegalArgumentException("Email-i ose fjalëkalimi është i gabuar.");
        }

        KycjaDTO te = new KycjaDTO();
        te.setEmail(perdoruesi.getEmail());
        te.setRoli(perdoruesi.getRoli().name());
        te.setInstitucionId(perdoruesi.getInstitucionId());
        te.setKoordinatorId(perdoruesi.getKoordinatorId());
        return te;
    }

    private String enkripto(String fjalekalimi) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(fjalekalimi.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 nuk është i disponueshëm.");
        }
    }
}