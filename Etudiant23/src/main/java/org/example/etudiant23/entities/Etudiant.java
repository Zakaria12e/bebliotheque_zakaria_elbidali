package org.example.etudiant23.entities;

import jakarta.persistence.*;

@Entity
public class Etudiant {

    @Id
    @GeneratedValue
    private Long id;

    private String name;

    public Etudiant() {}

    public Etudiant(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }
}

