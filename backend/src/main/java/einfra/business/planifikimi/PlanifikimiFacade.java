package einfra.business.planifikimi;

import java.util.List;

public interface PlanifikimiFacade {

    PunimDTO merrPunimin(Long id);

    List<PunimDTO> merrPunimetESegmentit(Long segmentId);

    PunimDTO ndryshoStatusin(Long id, String statusiRi, Long koordinatorId);
}