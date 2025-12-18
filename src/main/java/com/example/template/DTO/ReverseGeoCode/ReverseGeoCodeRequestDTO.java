package com.example.template.DTO.ReverseGeoCode;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO pour une requête de reverse géocodage
 * Convertit des coordonnées GPS en adresse
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReverseGeoCodeRequestDTO implements Serializable {

    /**
     * Latitude (obligatoire)
     * Exemple : 48.8566
     */
    @NotNull(message = "La latitude ne peut pas être vide")
    private Double latitude;

    /**
     * Longitude (obligatoire)
     * Exemple : 2.3522
     */
    @NotNull(message = "La longitude ne peut pas être vide")
    private Double longitude;

    /**
     * Source ou provider (optionnel)
     * Exemple : "osm", "google", "opencage"
     */
    private String provider;

    /**
     * Retourne une représentation lisible de la position
     */
    public String getFormattedCoordinates() {
        return latitude + ", " + longitude;
    }

    /**
     * Vérifie si les coordonnées sont valides
     */
    public boolean isValid() {
        return latitude != null && longitude != null;
    }
}

