package org.example.livre23.web;

import org.example.livre23.entities.Livre;
import org.example.livre23.repositories.LivreRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/livres")
public class LivreController {

    private final LivreRepository repo;

    public LivreController(LivreRepository repo) {
        this.repo = repo;
    }

    @GetMapping
    public List<Livre> getLivres() {
        return repo.findAll();
    }
}
