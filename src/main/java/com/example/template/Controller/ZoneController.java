package com.example.template.Controller;

import com.example.template.Entity.Zone;
import com.example.template.Service.ZoneService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import java.util.List;

@RestController
@RequestMapping("/api/geo/zones")
@RequiredArgsConstructor
public class ZoneController {

    private final ZoneService geoZoneService;

    @PostMapping
    public Mono<Void> createZone(@RequestBody ZoneRequest request) {
        String coordinates = request.getPoints().stream()
                .map(p -> p[0] + " " + p[1])
                .collect(java.util.stream.Collectors.joining(", "));
        return geoZoneService.saveZone(request.getName(), request.getType(), request.getPoints());
    }

    @GetMapping
    public Flux<Zone> getAllZones() {
        return geoZoneService.getAllZones();
    }
}

/**
 * Cette classe doit être soit dans un fichier séparé,
 * soit en dessous de la classe principale (mais pas à l'intérieur).
 */
@Data
class ZoneRequest {
    private String name;
    private String type;
    private List<double[]> points;
}