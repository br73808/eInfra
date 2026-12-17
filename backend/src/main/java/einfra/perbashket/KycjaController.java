package einfra.perbashket;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/kycja")
public class KycjaController {

    private final KycjaService kycjaService;

    public KycjaController(KycjaService kycjaService) {
        this.kycjaService = kycjaService;
    }

    @PostMapping
    public KycjaDTO kycu(@RequestBody KycjaDTO te) {
        return kycjaService.kycu(te.getEmail(), te.getFjalekalimi());
    }
}