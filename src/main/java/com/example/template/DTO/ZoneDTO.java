package com.example.template.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
// Classe DTO pour recevoir le JSON

public class ZoneDTO {
    private String name;
    private String type;
    private List<double[]> points; // Exemple JSON: [[2.3, 48.8], [2.4, 48.8], ...]
}