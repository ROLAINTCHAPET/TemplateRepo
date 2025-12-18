package com.example.template.Repository;

import com.example.template.Entity.Zone;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ZoneRepository extends ReactiveCrudRepository<Zone, Long> {
    // Recherche par nom
    Mono<Zone> findByName(String name);

    // Recherche par nom (insensible à la casse)
    Mono<Zone> findByNameIgnoreCase(String name);

    // Vérifier si une zone existe par nom
    Mono<Boolean> existsByName(String name);

    // Supprimer par nom
    Mono<Void> deleteByName(String name);

    // Recherche par nom contenant une chaîne
    Flux<Zone> findByNameContainingIgnoreCase(String namePart);
}
