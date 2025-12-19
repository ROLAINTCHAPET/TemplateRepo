package com.example.template.Repository;

import com.example.template.Entity.GeoCodeCache;

import org.springframework.data.r2dbc.repository.Modifying;
import org.springframework.data.r2dbc.repository.Query;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.LocalDateTime;
import java.util.Optional;

@Repository
public interface GeoCodeCacheRepository extends ReactiveCrudRepository<GeoCodeCache, Long> {

    /**
     * Recherche par hash de requête (le cas d'usage principal)
     */
    Mono<GeoCodeCache> findByQueryHash(String queryHash);

    /**
     * Vérifier si un hash existe déjà
     */
    Mono<Boolean> existsByQueryHash(String queryHash);

    /**
     * Recherche par adresse et ville (recherche alternative)
     */
    Mono<GeoCodeCache> findByAddressIgnoreCaseAndCityIgnoreCase(String address, String city);

    /**
     * Trouver toutes les entrées expirées (pour nettoyage)
     */
    Flux<GeoCodeCache> findByExpiresAtBefore(LocalDateTime dateTime);

    /**
     * Supprimer les entrées expirées
     * À exécuter périodiquement (via un scheduled job)
     */
    @Modifying
    @Query("DELETE FROM geocode_cache WHERE expires_at < :dateTime")
    Mono<Integer> deleteExpiredEntries(@Param("dateTime") LocalDateTime dateTime);

    /**
     * Trouver les entrées les plus utilisées (statistiques)
     */
    @Query("SELECT * FROM geocode_cache ORDER BY hits DESC LIMIT :limit")
    Flux<GeoCodeCache> findTopByHits(@Param("limit") Integer limit);

    /**
     * Trouver les entrées non utilisées depuis longtemps (pour nettoyage)
     */
    Flux<GeoCodeCache> findByLastUsedAtBefore(LocalDateTime dateTime);

    /**
     * Mettre à jour le compteur de hits et last_used_at
     */
    @Modifying
    @Query("""
        UPDATE geocode_cache 
        SET hits = hits + 1, last_used_at = CURRENT_TIMESTAMP 
        WHERE query_hash = :queryHash
        """)
    Mono<Integer> incrementHits(@Param("queryHash") String queryHash);

    /**
     * Compter le nombre d'entrées dans le cache
     */
    @Query("SELECT COUNT(*) FROM geocode_cache")
    Mono<Long> countCacheEntries();

    /**
     * Compter le nombre total de hits (statistiques)
     */
    @Query("SELECT SUM(hits) FROM geocode_cache")
    Mono<Long> sumTotalHits();

    @Query("SELECT * FROM geocode_cache " +
            "WHERE ST_DWithin(location, ST_SetSRID(ST_MakePoint(:lon, :lat), 4326)::geography, :radiusInMeters)")
    Flux<GeoCodeCache> findByLocationProximity(double lat, double lon, double radiusInMeters);
}