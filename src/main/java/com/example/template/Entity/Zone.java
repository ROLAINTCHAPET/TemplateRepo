package com.example.template.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;
import org.springframework.data.relational.core.mapping.Column;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("geo_zones")
public class Zone {

    @Id
    private Long id;

    private String name;

    @Column("zone_type")
    private String zoneType;

    /**
     * Contient la définition du polygone en format texte (WKT).
     * Exemple : "POLYGON((2.34 48.85, 2.36 48.85, ...))"
     */
    private String boundary;
}