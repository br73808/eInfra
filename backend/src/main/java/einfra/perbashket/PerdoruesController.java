package einfra.perbashket;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/perdoruesit")
public class PerdoruesController {

    private final PerdoruesService perdoruesService;

    public PerdoruesController(PerdoruesService perdoruesService) {
        this.perdoruesService = perdoruesService;
    }

    @GetMapping
    public List<PerdoruesDTO> listoPerdoruesit(@RequestHeader("X-Roli") String roli) {
        return perdoruesService.listoPerdoruesit(roli);
    }

    @PostMapping
    public PerdoruesDTO shtoPerdorues(@RequestBody PerdoruesDTO te, @RequestHeader("X-Roli") String roli) {
        return perdoruesService.shtoPerdorues(te, roli);
    }
}