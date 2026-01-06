package org.example.emprunt23.entities;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Emprunt {

    @Id
    @GeneratedValue
    private Long id;

    private Long etudiantId;
    private Long livreId;

    private LocalDate dateEmprunt;
    private LocalDate dateRetour;

    public Emprunt() {}

    public Emprunt(Long etudiantId, Long livreId,
                   LocalDate dateEmprunt,
                   LocalDate dateRetour) {
        this.etudiantId = etudiantId;
        this.livreId = livreId;
        this.dateEmprunt = dateEmprunt;
        this.dateRetour = dateRetour;
    }

    public Long getId() {
        return id;
    }

    public Long getEtudiantId() {
        return etudiantId;
    }

    public Long getLivreId() {
        return livreId;
    }

    public LocalDate getDateEmprunt() {
        return dateEmprunt;
    }

    public LocalDate getDateRetour() {
        return dateRetour;
    }
}
