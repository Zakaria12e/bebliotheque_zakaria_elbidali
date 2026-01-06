package org.example.emprunt23.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "etudiant23")
public interface EtudiantClient {

    @GetMapping("/etudiants/{id}")
    Object getEtudiant(@PathVariable Long id);
}
