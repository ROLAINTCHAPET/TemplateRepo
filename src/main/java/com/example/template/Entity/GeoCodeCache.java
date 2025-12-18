package com.example.template.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

/**
 * Entité pour le cache de géocodage en base de données
 * Complément au cache Redis pour la persistance à long terme
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("geocode_cache")
public class GeoCodeCache {

    @Id
    private Long id;

    /**
     * Hash SHA-256 de l'adresse normalisée
     * Permet une recherche rapide et unique
     * Exemple: hash("10 downing street, london, uk") = "abc123..."
     */
    @Column("query_hash")
    private String queryHash;

    /**
     * Composants de l'adresse recherchée
     */
    private String address;
    private String city;
    private String country;

    @Column("postal_code")
    private String postalCode;

    /**
     * Résultat du géocodage
     */
    private Double latitude;
    private Double longitude;

    @Column("formatted_address")
    private String formattedAddress;

    /**
     * Source du géocodage (nominatim, manual, google, etc.)
     */
    private String source;

    /**
     * Statistiques d'utilisation
     */
    private Integer hits; // Nombre de fois que ce résultat a été utilisé

    /**
     * Métadonnées temporelles
     */
    @Column("created_at")
    private LocalDateTime createdAt;

    @Column("last_used_at")
    private LocalDateTime lastUsedAt;

    @Column("expires_at")
    private LocalDateTime expiresAt;

    /**
     * Constructeur pour créer une nouvelle entrée de cache
     */
    public GeoCodeCache(String queryHash, String address, String city, String country,
                        String postalCode, Double latitude, Double longitude,
                        String formattedAddress, String source) {
        this.queryHash = queryHash;
        this.address = address;
        this.city = city;
        this.country = country;
        this.postalCode = postalCode;
        this.latitude = latitude;
        this.longitude = longitude;
        this.formattedAddress = formattedAddress;
        this.source = source;
        this.hits = 0;
        this.createdAt = LocalDateTime.now();
        this.lastUsedAt = LocalDateTime.now();
        // Expiration par défaut : 30 jours
        this.expiresAt = LocalDateTime.now().plusDays(30);
    }

    /**
     * Incrémenter le compteur d'utilisation
     */
    public void incrementHits() {
        this.hits++;
        this.lastUsedAt = LocalDateTime.now();
    }

    /**
     * Vérifier si l'entrée a expiré
     */
    public boolean isExpired() {
        return expiresAt != null && LocalDateTime.now().isAfter(expiresAt);
    }

    /**
     * Renouveler l'expiration (ajouter 30 jours)
     */
    public void renewExpiration() {
        this.expiresAt = LocalDateTime.now().plusDays(30);
    }
}