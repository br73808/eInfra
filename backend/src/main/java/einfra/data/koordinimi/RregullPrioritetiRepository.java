package einfra.data.koordinimi;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface RregullPrioritetiRepository extends JpaRepository<RregullPrioriteti, Long> {

    List<RregullPrioriteti> findByAktivTrueOrderByPrioritetiAsc();
}