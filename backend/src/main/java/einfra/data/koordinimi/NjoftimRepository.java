package einfra.data.koordinimi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NjoftimRepository extends JpaRepository<Njoftim, Long> {

    List<Njoftim> findByInstitucionIdOrderByDataDergimitDesc(Long institucionId);
}