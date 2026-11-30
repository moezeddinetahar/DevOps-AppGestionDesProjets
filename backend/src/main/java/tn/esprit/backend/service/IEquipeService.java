package tn.esprit.backend.service;

import tn.esprit.backend.entity.Equipe;
import java.util.List;

public interface IEquipeService {
    List<Equipe> getAllEquipes();
    Equipe getEquipeById(Long id);
    Equipe addEquipe(Equipe equipe);
    Equipe updateEquipe(Equipe equipe);
    void deleteEquipe(Long id);
}
