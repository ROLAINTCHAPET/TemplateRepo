package com.example.template.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.locationtech.jts.geom.Point;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("locations")
public class Location {
    @Id
    private Long id;

    private String name;
    private String address;
    private String city;
    private String country;
    private String postalCode;

    // PostGIS geography point
    @Column("coordinates")
    private Point coordinates; // Utilise JTS (Java Topology Suite)

    private Double latitude;
    private Double longitude;

    // Type de lieu (restaurant, hotel, etc.)
    private String placeType;

    // Métadonnées pour le cache
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Source du géocodage (nominatim, manual, etc.)
    private String source;
}