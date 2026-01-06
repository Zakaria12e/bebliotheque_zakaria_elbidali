package org.example.etudiant23;

import org.example.etudiant23.entities.Etudiant;
import org.example.etudiant23.repositories.EtudiantRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;


@SpringBootApplication
public class Etudiant23Application {

    public static void main(String[] args) {
        SpringApplication.run(Etudiant23Application.class, args);

    }
    @Bean
    CommandLineRunner start(EtudiantRepository repo) {
        return args -> {
            repo.save(new Etudiant(null, "ZAKARIA"));
            repo.save(new Etudiant(null, "Sara"));
            repo.save(new Etudiant(null, "Yassir"));
        };
    }

}
