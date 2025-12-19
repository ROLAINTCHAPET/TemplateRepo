package com.example.template.Controller;

import com.example.template.Entity.GeoCodeCache;
import com.example.template.Service.ProximitySearchService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/api/geo/proximity")
@RequiredArgsConstructor
public class ProximitySearchController {

    private final ProximitySearchService proximityService;

    /**
     * Exemple : GET /api/geo/proximity?lat=48.8566&lon=2.3522&radius=5.0
     */
    @GetMapping
    public Flux<GeoCodeCache> getNearby(
            @RequestParam double lat,
            @RequestParam double lon,
            @RequestParam(defaultValue = "10.0") double radius) {
        return proximityService.searchNearby(lat, lon, radius);
    }
}