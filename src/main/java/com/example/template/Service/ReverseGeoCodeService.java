package com.example.template.Service;

import com.example.template.Entity.GeoCodeCache;
import com.example.template.Repository.GeoCodeCacheRepository;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.nio.charset.StandardCharsets;

import java.security.MessageDigest;
import java.util.HexFormat;

@Service
@Slf4j
@RequiredArgsConstructor
public class ReverseGeoCodeService {

    private final WebClient webClient;
    private final GeoCodeCacheRepository repository;

    public Mono<String> getAddress(double lat, double lon) {
        // On génère un hash basé sur les coordonnées pour le cache
        String coordInput = String.format("%.6f,%.6f", lat, lon); // Fixe la précision à 6 décimales
        String hash = generateHash("rev:" + coordInput);

        return repository.findByQueryHash(hash)
                .map(GeoCodeCache::getFormattedAddress)
                .switchIfEmpty(fetchFromExternalApi(lat, lon, hash));
    }

    private Mono<String> fetchFromExternalApi(double lat, double lon, String hash) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/reverse")
                        .queryParam("lat", lat)
                        .queryParam("lon", lon)
                        .queryParam("format", "json")
                        .build())
                .retrieve()
                .bodyToMono(JsonNode.class)
                .flatMap(root -> {
                    if (root.has("display_name")) {
                        String address = root.get("display_name").asText();

                        // On stocke le résultat en cache
                        GeoCodeCache newCache = new GeoCodeCache(
                                hash, null, null, null, null, lat, lon,
                                address, "nominatim_reverse"
                        );

                        return repository.save(newCache)
                                .thenReturn(address);
                    }
                    return Mono.just("Adresse inconnue");
                })
                .onErrorResume(e -> {
                    log.error("Erreur Reverse Geocode pour {},{}", lat, lon, e);
                    return Mono.just("Erreur service de localisation");
                });
    }

    private String generateHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            log.error("Erreur de hashage pour l'entrée: {}", input);
            throw new RuntimeException("Hashing error", e);
        }
    }
}