package einfra.presentation.planifikimi;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import einfra.business.planifikimi.PunimDTO;
import einfra.business.planifikimi.PunimService;


@RestController
@RequestMapping("/api/punimet")
public class PunimController {

    private final PunimService punimService;

    public PunimController(PunimService punimService) {
        this.punimService = punimService;
    }

    @PostMapping
    public PunimDTO regjistroPunim(@RequestBody PunimDTO te, @RequestHeader("X-Institucion-Id") Long institucionId) {
        return punimService.regjistroPunim(te, institucionId);
    }

    @PutMapping("/{id}")
    public PunimDTO ndryshoPunim(@PathVariable Long id, @RequestBody PunimDTO te, @RequestHeader("X-Institucion-Id") Long institucionId) {
        return punimService.ndryshoPunim(id, te, institucionId);
    }

    @PostMapping("/{id}/dergo")
    public PunimDTO dergoPerAprovim(@PathVariable Long id, @RequestHeader("X-Institucion-Id") Long institucionId) {
        return punimService.dergoPerAprovim(id, institucionId);
    }

    @PostMapping("/{id}/perfundo")
    public PunimDTO shenoPerfunduar(@PathVariable Long id, @RequestHeader("X-Institucion-Id") Long institucionId){
        return punimService.shenoPerfunduar(id, institucionId);
    }

    @GetMapping
    public List<PunimDTO> listoPunimet(@RequestHeader(value = "X-Institucion-Id", required = false) Long institucionId){
        return punimService.listoPunimet(institucionId);
    }
}