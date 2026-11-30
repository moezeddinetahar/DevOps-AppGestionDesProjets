package tn.esprit.backend.service;

import tn.esprit.backend.entity.ProjetDetaille;
import java.util.List;

public interface IProjetDetailleService {
    List<ProjetDetaille> getAllProjetDetails();
    ProjetDetaille getProjetDetailleById(Long id);
    ProjetDetaille addProjetDetaille(ProjetDetaille projetDetaille);
    ProjetDetaille updateProjetDetaille(ProjetDetaille projetDetaille);
    void deleteProjetDetaille(Long id);
}
