package org.example.emprunt23.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "livre23")
public interface LivreClient {

    @GetMapping("/livres/{id}")
    Object getLivre(@PathVariable Long id);
}
