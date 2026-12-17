package einfra.perbashket;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PerdoruesRepository extends JpaRepository<Perdorues, Long> {

    Perdorues findByEmail(String email);
}