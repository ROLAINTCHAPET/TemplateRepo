package com.example.template.Service;

import com.example.template.Entity.GeoCodeCache;
import com.example.template.Repository.GeoCodeCacheRepository;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.HexFormat;

@Service
public class GeoCodeService {

    public record GeoPoint(double lat, double lon) {}

    private final GeoCodeCacheRepository repository;
    private final WebClient webClient;
    private final ObjectMapper mapper = new ObjectMapper();

    public GeoCodeService(GeoCodeCacheRepository repository) {
        this.repository = repository;
        this.webClient = WebClient.builder()
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeader("User-Agent", "Spring-Boot-App")
                .build();
    }

    public Mono<GeoPoint> getCoordinates(String address) {
        String normalizedAddress = address.trim().toLowerCase();
        String hash = generateHash("search:" +normalizedAddress);

        return repository.findByQueryHash(hash)
                .flatMap(entry -> {
                    if (!entry.isExpired()) {
                        entry.incrementHits();
                        return repository.save(entry)
                                .thenReturn(new GeoPoint(entry.getLatitude(), entry.getLongitude()));
                    }
                    return fetchFromExternalApi(normalizedAddress, hash);
                })
                .switchIfEmpty(Mono.defer(() -> fetchFromExternalApi(normalizedAddress, hash)));
    }

    private Mono<GeoPoint> fetchFromExternalApi(String address, String hash) {
        return webClient.get()
                .uri(uriBuilder -> uriBuilder
                        .path("/search")
                        .queryParam("q", address)
                        .queryParam("format", "json")
                        .queryParam("limit", 1)
                        .build())
                .retrieve()
                .bodyToMono(String.class)
                .flatMap(response -> {
                    try {
                        JsonNode root = mapper.readTree(response);
                        if (root.isArray() && !root.isEmpty()) {
                            JsonNode first = root.get(0);
                            double lat = first.get("lat").asDouble();
                            double lon = first.get("lon").asDouble();

                            GeoCodeCache newCache = new GeoCodeCache(
                                    hash, address, null, null, null, lat, lon,
                                    first.get("display_name").asText(), "nominatim"
                            );

                            return repository.save(newCache)
                                    .thenReturn(new GeoPoint(lat, lon));
                        }
                    } catch (Exception e) {
                        return Mono.error(e);
                    }
                    return Mono.empty();
                });
    }

    private String generateHash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (Exception e) {
            throw new RuntimeException("Hashing error", e);
        }
    }
}