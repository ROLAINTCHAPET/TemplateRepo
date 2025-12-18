package com.example.template.DTO.ReverseGeoCode;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO représentant la réponse d'un reverse géocodage
 * Transforme des coordonnées GPS en adresse structurée
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReverseGeoCodeResponseDTO implements Serializable {

    /**
     * Adresse complète
     * Exemple : "10 Downing Street, London SW1A 2AA, United Kingdom"
     */
    private String formattedAddress;

    /**
     * Rue, avenue, numéro, etc.
     */
    private String street;

    /**
     * Ville identifiée
     */
    private String city;

    /**
     * Code postal
     */
    private String postalCode;

    /**
     * Région (exemple : Île-de-France, California)
     */
    private String region;

    /**
     * Pays
     */
    private String country;

    /**
     * Source du reverse geocoding (Google, OSM, OpenCage, etc.)
     */
    private String provider;

    /**
     * Latitude
     */
    private Double latitude;

    /**
     * Longitude
     */
    private Double longitude;

    /**
     * Méthode utilitaire : renvoie la position au format texte
     */
    public String getLatLng() {
        if (latitude == null || longitude == null) return "";
        return latitude + ", " + longitude;
    }

    /**
     * Vérifie si l'adresse existe
     */
    public boolean hasAddress() {
        return formattedAddress != null && !formattedAddress.trim().isEmpty();
    }
}
