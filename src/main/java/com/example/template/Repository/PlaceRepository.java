package com.example.template.Repository;


import com.example.template.Entity.Location;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public interface PlaceRepository extends ReactiveCrudRepository<Location, Long> {

    // Recherche par nom
    Mono<Location> findByName(String name);

    // Recherche par nom (insensible à la casse)
    Flux<Location> findByNameContainingIgnoreCase(String namePart);

    // Recherche par adresse
    Flux<Location> findByAddressContainingIgnoreCase(String addressPart);

    // Vérifier si un lieu existe par nom
    Mono<Boolean> existsByName(String name);

    // Recherche dans une zone géographique (bounding box)
    Flux<Location> findByLatitudeBetweenAndLongitudeBetween(
            Double minLat, Double maxLat,
            Double minLon, Double maxLon
    );
}