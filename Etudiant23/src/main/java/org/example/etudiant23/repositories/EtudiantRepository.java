package org.example.etudiant23.repositories;

import org.example.etudiant23.entities.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository
        extends JpaRepository<Etudiant, Long> {
}
