package tn.esprit.backend.service;

import tn.esprit.backend.entity.Projet;
import java.util.List;

public interface IProjetService {
    List<Projet> getAllProjets();
    Projet getProjetById(Long id);
    Projet addProjet(Projet projet);
    Projet updateProjet(Projet projet);
    void deleteProjet(Long id);
}
