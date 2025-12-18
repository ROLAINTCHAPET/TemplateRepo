package com.example.template.DTO.ProximitySearch;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * DTO pour rechercher des lieux par proximité autour d'un point GPS
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class ProximitySearchRequestDTO implements Serializable {

    /**
     * Latitude du point de référence
     */
    @NotNull(message = "La latitude est obligatoire")
    private Double latitude;

    /**
     * Longitude du point de référence
     */
    @NotNull(message = "La longitude est obligatoire")
    private Double longitude;

    /**
     * Rayon de recherche en mètres (ex : 500m, 2000m)
     */
    @NotNull(message = "Le rayon de recherche est obligatoire")
    private Integer radiusMeters;

    /**
     * Catégorie optionnelle pour filtrer les lieux (ex : school, hospital)
     */
    private String category;

    /**
     * Nombre maximum de résultats (pagination simple)
     */
    private Integer limit = 20;

    /**
     * Représentation lisible des coordonnées
     */
    public String getFormattedCoordinates() {
        return latitude + ", " + longitude;
    }

    /**
     * Vérifie que les données sont valides
     */
    public boolean isValid() {
        return latitude != null && longitude != null && radiusMeters != null && radiusMeters > 0;
    }
}

