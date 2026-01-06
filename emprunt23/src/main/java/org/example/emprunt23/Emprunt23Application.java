package org.example.emprunt23;

import org.example.emprunt23.entities.Emprunt;
import org.example.emprunt23.repositories.EmpruntRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;

@SpringBootApplication
@EnableFeignClients
public class Emprunt23Application {

    public static void main(String[] args) {
        SpringApplication.run(Emprunt23Application.class, args);
    }

    @Bean
    CommandLineRunner start(EmpruntRepository repo) {
        return args -> {
            repo.save(new Emprunt(
                    1L,
                    1L,
                    LocalDate.of(2026, 1, 10),
                    LocalDate.of(2026, 1, 25)
            ));
        };
    }

}
