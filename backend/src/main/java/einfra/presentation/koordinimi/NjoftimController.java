package einfra.presentation.koordinimi;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import einfra.business.koordinimi.NjoftimDTO;
import einfra.business.koordinimi.NjoftimService;

@RestController
@RequestMapping("/api/njoftimet")
public class NjoftimController {

    private final NjoftimService njoftimService;

    public NjoftimController(NjoftimService njoftimService) {
        this.njoftimService = njoftimService;
    }

    @GetMapping
    public List<NjoftimDTO> listoNjoftimet(@RequestHeader("X-Institucion-Id") Long institucionId) {
        return njoftimService.listoNjoftimet(institucionId);
    }

    @PatchMapping("/{id}/lexuar")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void shenoTeLexuar(@PathVariable Long id,
                              @RequestHeader("X-Institucion-Id") Long institucionId) {
        njoftimService.shenoTeLexuar(id, institucionId);
    }
}