package tn.esprit.backend.service;

import tn.esprit.backend.entity.Entreprise;
import java.util.List;

public interface IEntrepriseService {
    List<Entreprise> getAllEntreprises();
    Entreprise getEntrepriseById(Long id);
    Entreprise addEntreprise(Entreprise entreprise);
    Entreprise updateEntreprise(Entreprise entreprise);
    void deleteEntreprise(Long id);
}
