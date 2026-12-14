package einfra.data.koordinimi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface KonfliktRepository extends JpaRepository<Konflikt, Long> {

    List<Konflikt> findByPunimIdsContaining(Long punimId);
}