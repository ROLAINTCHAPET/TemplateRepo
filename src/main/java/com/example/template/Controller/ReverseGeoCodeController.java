package com.example.template.Controller;

import com.example.template.Service.ReverseGeoCodeService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api/geo")
@RequiredArgsConstructor
public class ReverseGeoCodeController {

    private final ReverseGeoCodeService reverseService;

    /**
     * Endpoint pour obtenir une adresse à partir de coordonnées.
     * Exemple : GET /api/geo/reverse?lat=40.7127&lon=-74.0059
     */
    @GetMapping("/reverse")
    public Mono<String> reverseGeocode(
            @RequestParam double lat,
            @RequestParam double lon) {
        return reverseService.getAddress(lat, lon);
    }
}