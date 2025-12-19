package com.example.template.Service;

import com.example.template.Entity.GeoCodeCache;
import com.example.template.Repository.GeoCodeCacheRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProximitySearchService {

    private final GeoCodeCacheRepository repository;

    /**
     * Recherche les lieux dans un rayon donné en utilisant PostGIS.
     * @param lat Latitude du centre
     * @param lon Longitude du centre
     * @param radiusInKm Rayon en kilomètres (converti en mètres pour PostGIS)
     */
    public Flux<GeoCodeCache> searchNearby(double lat, double lon, double radiusInKm) {
        double radiusInMeters = radiusInKm * 1000;
        log.info("Recherche PostGIS : {}km autour de {},{}", radiusInKm, lat, lon);

        return repository.findByLocationProximity(lat, lon, radiusInMeters);
    }
}