package einfra.presentation.koordinimi;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import einfra.business.koordinimi.KonfliktDTO;
import einfra.business.koordinimi.KoordinimService;

@RestController
@RequestMapping("/api/koordinimi")
public class KoordinimController {

    private final KoordinimService koordinimService;

    public KoordinimController(KoordinimService koordinimService) {
        this.koordinimService = koordinimService;
    }

    @PostMapping("/punimet/{punimId}/shqyrto")
    public List<KonfliktDTO> shqyrtoPunimin(@PathVariable Long punimId,
                                            @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        return koordinimService.shqyrtoPunimin(punimId, koordinatorId);
    }

    @PostMapping("/konfliktet/{id}/hap")
    public KonfliktDTO hapKonfliktin(@PathVariable Long id,
                                     @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        return koordinimService.hapKonfliktin(id, koordinatorId);
    }

    @PostMapping("/punimet/{punimId}/aprovo")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void aprovoPunimin(@PathVariable Long punimId,
                              @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        koordinimService.aprovoPunimin(punimId, koordinatorId);
    }

    @PostMapping("/punimet/{punimId}/refuzo")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void refuzoPunimin(@PathVariable Long punimId,
                              @RequestBody String arsyeja,
                              @RequestHeader("X-Koordinator-Id") Long koordinatorId) {
        koordinimService.refuzoPunimin(punimId, arsyeja, koordinatorId);
    }
}