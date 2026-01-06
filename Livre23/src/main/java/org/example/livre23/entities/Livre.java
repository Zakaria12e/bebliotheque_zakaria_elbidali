package org.example.livre23.entities;

import jakarta.persistence.*;

@Entity
public class Livre {

    @Id
    @GeneratedValue
    private Long id;

    private String titre;
    private String auteur;

    public Livre() {}

    public Livre(Long id, String titre, String auteur) {
        this.id = id;
        this.titre = titre;
        this.auteur = auteur;
    }

    public Long getId() {
        return id;
    }

    public String getTitre() {
        return titre;
    }

    public String getAuteur() {
        return auteur;
    }
}
