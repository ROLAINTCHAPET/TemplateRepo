package com.example.template.Service;

import com.example.template.Entity.Zone;
import com.example.template.Repository.ZoneRepository;
import org.springframework.r2dbc.core.DatabaseClient;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ZoneService {

    private final ZoneRepository zoneRepository;
    private final DatabaseClient databaseClient;

    /**
     * Identifie dans quels quartiers/zones se trouve un point donné
     */
    public Flux<String> getZoneNamesForPoint(double lat, double lon) {
        return zoneRepository.findZonesContainingPoint(lat, lon)
                .map(zone -> zone.getName());
    }

    public Mono<Void> saveZone(String name, String type, List<double[]> points) {
        if (points == null ) {
            return Mono.error(new IllegalArgumentException("La liste de points ne peut pas être vide"));
        }

        // Créer une copie modifiable de la liste
        java.util.List<double[]> closedPoints = new java.util.ArrayList<>(points);

        // Sécurité : Fermer le polygone si nécessaire
        double[] first = closedPoints.get(0);
        double[] last = closedPoints.get(closedPoints.size() - 1);

        if (first[0] != last[0] || first[1] != last[1]) {
            closedPoints.add(first); // On rajoute le premier point à la fin
        }

        // Conversion en chaîne : "lon lat, lon lat"
        String coordinates = closedPoints.stream()
                .map(p -> p[0] + " " + p[1])
                .collect(java.util.stream.Collectors.joining(", "));

        String wkt = "POLYGON((" + coordinates + "))";

        return databaseClient.sql("INSERT INTO geo_zones (name, zone_type, boundary) VALUES (:name, :type, ST_GeomFromText(:wkt, 4326))")
                .bind("name", name)
                .bind("type", type)
                .bind("wkt", wkt)
                .then();
    }

    public Flux<Zone> getAllZones() {
        return zoneRepository.findAllWithWkt();
    }
}