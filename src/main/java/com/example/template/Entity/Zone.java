package com.example.template.Entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Table;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Table("zones")
public class Zone {
    @Id
    private Long id;

    private String name;

    // GeoJSON string (polygon)
    private String polygon;
}
