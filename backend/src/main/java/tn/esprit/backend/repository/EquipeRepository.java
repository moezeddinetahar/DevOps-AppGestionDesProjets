package tn.esprit.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.esprit.backend.entity.Equipe;

public interface EquipeRepository extends JpaRepository<Equipe, Long> {
}
