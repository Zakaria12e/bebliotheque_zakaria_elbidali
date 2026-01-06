package org.example.livre23;

import org.example.livre23.entities.Livre;
import org.example.livre23.repositories.LivreRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Livre23Application {

    public static void main(String[] args) {
        SpringApplication.run(Livre23Application.class, args);
    }
    @Bean
    CommandLineRunner start(LivreRepository repo) {
        return args -> {
            repo.save(new Livre(null, "power of money", "ahmed elhamdi"));
            repo.save(new Livre(null, "strangers", "albert mock"));
            repo.save(new Livre(null, "Candide", "Voltaire"));
        };
    }

}
