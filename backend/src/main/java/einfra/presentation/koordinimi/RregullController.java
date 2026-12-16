package einfra.presentation.koordinimi;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import einfra.business.koordinimi.RregullDTO;
import einfra.business.koordinimi.RregullService;

@RestController
@RequestMapping("/api/rregullat")
public class RregullController {

    private final RregullService rregullService;

    public RregullController(RregullService rregullService) {
        this.rregullService = rregullService;
    }

    @GetMapping
    public List<RregullDTO> listoRregullat() {
        return rregullService.listoRregullat();
    }

    @PostMapping
    public RregullDTO shtoRregull(@RequestBody RregullDTO te,
                                  @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        return rregullService.shtoRregull(te);
    }

    @PatchMapping("/{id}/aktiviteti")
    public RregullDTO ndryshoAktivitetin(@PathVariable Long id,
                                         @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        return rregullService.ndryshoAktivitetin(id);
    }
}