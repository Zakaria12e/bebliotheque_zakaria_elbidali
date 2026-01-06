package org.example.emprunt23.web;

import org.example.emprunt23.entities.Emprunt;
import org.example.emprunt23.repositories.EmpruntRepository;
import org.example.emprunt23.feign.EtudiantClient;
import org.example.emprunt23.feign.LivreClient;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/emprunts")
public class EmpruntController {

    private final EmpruntRepository repo;
    private final EtudiantClient etudiantClient;
    private final LivreClient livreClient;

    public EmpruntController(EmpruntRepository repo,
                             EtudiantClient etudiantClient,
                             LivreClient livreClient) {
        this.repo = repo;
        this.etudiantClient = etudiantClient;
        this.livreClient = livreClient;
    }

    @GetMapping
    public List<Emprunt> getEmprunts() {
        return repo.findAll();
    }

    @PostMapping("/{etudiantId}/{livreId}")
    public Emprunt creerEmprunt(@PathVariable Long etudiantId,
                                @PathVariable Long livreId) {

        etudiantClient.getEtudiant(etudiantId);
        livreClient.getLivre(livreId);

        Emprunt e = new Emprunt(
                etudiantId,
                livreId,
                LocalDate.now(),
                LocalDate.now().plusDays(15)
        );

        return repo.save(e);
    }
}
