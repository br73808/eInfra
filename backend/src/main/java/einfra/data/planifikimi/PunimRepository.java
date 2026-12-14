package einfra.data.planifikimi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PunimRepository extends JpaRepository<Punim, Long> {
    
    List<Punim> findByInstitucionId(Long institucionId);

    List<Punim> findBySegmentId(Long segmentId);
}