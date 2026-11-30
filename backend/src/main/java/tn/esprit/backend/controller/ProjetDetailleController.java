package tn.esprit.backend.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;
import java.util.List;

@RestController
@RequestMapping("/api/projet-detaille")
@CrossOrigin(origins = "*")
public class ProjetDetailleController {

    private final IProjetDetailleService projetDetailleService;

    public ProjetDetailleController(IProjetDetailleService projetDetailleService) {
        this.projetDetailleService = projetDetailleService;
    }

    @GetMapping("/all")
    public List<ProjetDetaille> getAllProjetDetails() {
        return projetDetailleService.getAllProjetDetails();
    }

    @GetMapping("/{id}")
    public ProjetDetaille getProjetDetailleById(@PathVariable Long id) {
        return projetDetailleService.getProjetDetailleById(id);
    }

    @PostMapping("/add")
    public ProjetDetaille addProjetDetaille(@RequestBody ProjetDetaille projetDetaille) {
        return projetDetailleService.addProjetDetaille(projetDetaille);
    }

    @PutMapping("/update")
    public ProjetDetaille updateProjetDetaille(@RequestBody ProjetDetaille projetDetaille) {
        return projetDetailleService.updateProjetDetaille(projetDetaille);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteProjetDetaille(@PathVariable Long id) {
        projetDetailleService.deleteProjetDetaille(id);
    }
}
