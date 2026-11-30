package tn.esprit.backend.controller;

import org.springframework.web.bind.annotation.*;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;
import java.util.List;

@RestController
@RequestMapping("/entreprise")
@CrossOrigin(origins = "*")
public class EntrepriseController {

    private final IEntrepriseService entrepriseService;

    public EntrepriseController(IEntrepriseService entrepriseService) {
        this.entrepriseService = entrepriseService;
    }

    @GetMapping("/all")
    public List<Entreprise> getAll() {
        return entrepriseService.getAllEntreprises();
    }

    @GetMapping("/get/{id}")
    public Entreprise getById(@PathVariable Long id) {
        return entrepriseService.getEntrepriseById(id);
    }

    @PostMapping("/add")
    public Entreprise add(@RequestBody Entreprise entreprise) {
        return entrepriseService.addEntreprise(entreprise);
    }

    @PutMapping("/update")
    public Entreprise update(@RequestBody Entreprise entreprise) {
        return entrepriseService.updateEntreprise(entreprise);
    }

    @DeleteMapping("/delete/{id}")
    public void delete(@PathVariable Long id) {
        entrepriseService.deleteEntreprise(id);
    }
}
