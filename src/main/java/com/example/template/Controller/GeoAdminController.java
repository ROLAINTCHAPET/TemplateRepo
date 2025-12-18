package com.example.template.Controller;

import com.example.template.Entity.GeoCodeCache;
import com.example.template.Repository.GeoCodeCacheRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/geo")
@RequiredArgsConstructor
public class GeoAdminController {

    private final GeoCodeCacheRepository repository;

    // Endpoint pour lister TOUT le cache
    @GetMapping("/cache")
    public Flux<GeoCodeCache> getAllCache() {
        return repository.findAll();
    }
}