package com.example.template.DTO.GeoCode;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO représentant la réponse d'un service de géocodage
 * Contient les coordonnées GPS et les informations d'adresse normalisées
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GeoCodeResponseDTO implements Serializable {

    /**
     * Latitude en degrés décimaux
     * Exemple: 48.8566
     */
    private Double latitude;

    /**
     * Longitude en degrés décimaux
     * Exemple: 2.3522
     */
    private Double longitude;

    /**
     * Adresse complète formatée par le service de géocodage
     * Exemple: "10 Downing Street, London SW1A 2AA, UK"
     */
    private String formattedAddress;

    /**
     * Ville identifiée
     */
    private String city;

    /**
     * Pays identifié
     */
    private String country;

    /**
     * Code postal identifié
     */
    private String postalCode;

    /**
     * Source du géocodage (ex: Google, Nominatim, OpenCage...)
     */
    private String provider;

    /**
     * Vérifie si les coordonnées sont valides
     */
    public boolean hasCoordinates() {
        return latitude != null && longitude != null;
    }

    /**
     * Combine latitude et longitude dans un format lisible
     */
    public String getLatLng() {
        if (!hasCoordinates()) return "";
        return latitude + ", " + longitude;
    }
}
