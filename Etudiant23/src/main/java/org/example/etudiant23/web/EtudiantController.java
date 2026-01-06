package org.example.etudiant23.web;

import org.example.etudiant23.entities.Etudiant;
import org.example.etudiant23.repositories.EtudiantRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/etudiants")
public class EtudiantController {

    private final EtudiantRepository repo;

    public EtudiantController(EtudiantRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Etudiant> students() {
        return repo.findAll();
    }
}
