package tn.esprit.backend.service.impl;

import org.springframework.stereotype.Service;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.service.IProjetDetailleService;
import java.util.List;

@Service
public class ProjetDetailleServiceImpl implements IProjetDetailleService {

    private final ProjetDetailleRepository projetDetailleRepository;

    public ProjetDetailleServiceImpl(ProjetDetailleRepository projetDetailleRepository) {
        this.projetDetailleRepository = projetDetailleRepository;
    }

    @Override
    public List<ProjetDetaille> getAllProjetDetails() {
        return projetDetailleRepository.findAll();
    }

    @Override
    public ProjetDetaille getProjetDetailleById(Long id) {
        return projetDetailleRepository.findById(id).orElse(null);
    }

    @Override
    public ProjetDetaille addProjetDetaille(ProjetDetaille projetDetaille) {
        return projetDetailleRepository.save(projetDetaille);
    }

    @Override
    public ProjetDetaille updateProjetDetaille(ProjetDetaille projetDetaille) {
        return projetDetailleRepository.save(projetDetaille);
    }

    @Override
    public void deleteProjetDetaille(Long id) {
        projetDetailleRepository.deleteById(id);
    }
}
