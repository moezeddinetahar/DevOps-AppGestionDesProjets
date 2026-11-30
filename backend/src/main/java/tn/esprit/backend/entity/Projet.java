package tn.esprit.backend.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Projet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String sujet;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "projet_detaille_id")
    private ProjetDetaille projetDetaille;

    @ManyToMany(mappedBy = "projets")
    @JsonIgnore
    private List<Equipe> equipes = new ArrayList<>();

    public Projet() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSujet() {
        return sujet;
    }

    public void setSujet(String sujet) {
        this.sujet = sujet;
    }

    public ProjetDetaille getProjetDetaille() {
        return projetDetaille;
    }

    public void setProjetDetaille(ProjetDetaille projetDetaille) {
        this.projetDetaille = projetDetaille;
    }

    public List<Equipe> getEquipes() {
        return equipes;
    }

    public void setEquipes(List<Equipe> equipes) {
        this.equipes = equipes;
    }
}
