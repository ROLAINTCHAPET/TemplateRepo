package com.example.template.DTO.GeoCode;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import jakarta.validation.constraints.NotBlank;
import java.io.Serializable;

/**
 * DTO pour les requêtes de géocodage
 * Convertit une adresse textuelle en coordonnées GPS
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class GeoCodeRequestDTO implements Serializable {

    /**
     * Adresse principale (rue, numéro)
     * Exemple: "10 Downing Street", "Avenue des Champs-Élysées"
     */
    @NotBlank(message = "L'adresse ne peut pas être vide")
    private String address;

    /**
     * Ville
     * Exemple: "London", "Paris", "New York"
     */
    private String city;

    /**
     * Pays
     * Exemple: "United Kingdom", "France", "USA"
     * Peut être le nom complet ou le code ISO (UK, FR, US)
     */
    private String country;

    /**
     * Code postal (optionnel)
     * Exemple: "SW1A 2AA", "75008", "10001"
     */
    private String postalCode;

    /**
     * Constructeur simplifié avec seulement l'adresse complète
     */
    public GeoCodeRequestDTO(String address) {
        this.address = address;
    }

    /**
     * Constructeur avec adresse et ville
     */
    public GeoCodeRequestDTO(String address, String city) {
        this.address = address;
        this.city = city;
    }

    /**
     * Générer une requête complète formatée
     * Utile pour affichage ou logging
     */
    public String getFormattedQuery() {
        StringBuilder query = new StringBuilder();

        if (address != null && !address.isEmpty()) {
            query.append(address);
        }
        if (city != null && !city.isEmpty()) {
            if (query.length() > 0) query.append(", ");
            query.append(city);
        }
        if (postalCode != null && !postalCode.isEmpty()) {
            if (query.length() > 0) query.append(", ");
            query.append(postalCode);
        }
        if (country != null && !country.isEmpty()) {
            if (query.length() > 0) query.append(", ");
            query.append(country);
        }

        return query.toString();
    }

    /**
     * Normaliser l'adresse pour le cache (minuscules, trim)
     */
    public String getNormalizedAddress() {
        return address != null ? address.trim().toLowerCase() : "";
    }

    /**
     * Normaliser la ville pour le cache
     */
    public String getNormalizedCity() {
        return city != null ? city.trim().toLowerCase() : "";
    }

    /**
     * Normaliser le pays pour le cache
     */
    public String getNormalizedCountry() {
        return country != null ? country.trim().toLowerCase() : "";
    }

    /**
     * Vérifier si la requête a suffisamment d'informations
     */
    public boolean isValid() {
        return address != null && !address.trim().isEmpty();
    }
}
