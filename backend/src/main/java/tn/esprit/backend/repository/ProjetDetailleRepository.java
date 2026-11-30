package tn.esprit.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.backend.entity.ProjetDetaille;

public interface ProjetDetailleRepository extends JpaRepository<ProjetDetaille, Long> {
}
