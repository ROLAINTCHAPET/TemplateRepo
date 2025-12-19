package com.example.template.Repository;

import com.example.template.Entity.Zone;
import com.example.template.Entity.Zone;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Flux;

public interface ZoneRepository extends ReactiveCrudRepository<Zone, Long> {

    // ST_AsText convertit la géométrie binaire en String lisible pour Java
    @Query("SELECT id, name, zone_type, ST_AsText(boundary) as boundary " +
            "FROM geo_zones " +
            "WHERE ST_Contains(boundary, ST_SetSRID(ST_MakePoint(:lon, :lat), 4326))")
    Flux<Zone> findZonesContainingPoint(double lat, double lon);

    // Récupère toutes les zones en convertissant la géométrie en texte WKT
    @Query("SELECT id, name, zone_type, ST_AsText(boundary) as boundary FROM geo_zones")
    Flux<Zone> findAllWithWkt();
}