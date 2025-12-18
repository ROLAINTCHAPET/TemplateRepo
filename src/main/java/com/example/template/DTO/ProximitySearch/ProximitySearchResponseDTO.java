package com.example.template.DTO.ProximitySearch;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

/**
 * Réponse pour une recherche de lieux par proximité
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProximitySearchResponseDTO implements Serializable {

    /**
     * Lieu retourné dans les résultats de proximité
     */
    @Data
    @AllArgsConstructor
    @NoArgsConstructor
    public static class PlaceResult implements Serializable {
        private String name;           // Nom du lieu
        private String address;        // Adresse complète
        private Double latitude;       // Latitude
        private Double longitude;      // Longitude
        private Double distanceMeters; // Distance en mètres du point recherché
        private String category;       // Catégorie du lieu
    }

    /**
     * Liste des lieux trouvés
     */
    private List<PlaceResult> results;

    /**
     * Nombre total de lieux trouvés (même si limit < total)
     */
    private long totalFound;

    /**
     * Coordonnées du point de référence
     */
    private Double referenceLatitude;

    private Double referenceLongitude;

    /**
     * Rayon utilisé
     */
    private Integer radiusMeters;

    /**
     * Provider externe (OSM, Google, Mapbox...) si utilisé
     */
    private String provider;
}
