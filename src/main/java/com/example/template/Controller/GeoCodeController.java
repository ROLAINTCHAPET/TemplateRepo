package com.example.template.Controller;

import com.example.template.Service.GeoCodeService;
import com.example.template.Service.GeoCodeService.GeoPoint;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono; // <--- Import important

@RestController
@RequestMapping("/api/geo")
public class GeoCodeController {

    private final GeoCodeService geoCodeService;

    public GeoCodeController(GeoCodeService geoCodeService) {
        this.geoCodeService = geoCodeService;
    }

    /**
     * Endpoint réactif pour géocoder une adresse.
     */
    @GetMapping("/search")
    public Mono<ResponseEntity<GeoPoint>> geocode(@RequestParam String address) {
        return geoCodeService.getCoordinates(address)
                .map(geoPoint -> ResponseEntity.ok(geoPoint))           // Si trouvé, renvoie 200 OK
                .defaultIfEmpty(ResponseEntity.notFound().build());    // Si vide, renvoie 404 Not Found
    }
}