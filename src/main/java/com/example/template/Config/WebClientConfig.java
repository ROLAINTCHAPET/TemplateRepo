package com.example.template.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

@Configuration
public class WebClientConfig {

    @Bean
    public WebClient webClient(WebClient.Builder builder) {
        // C'est ici qu'on définit l'URL de base et l'User-Agent pour Nominatim
        return builder
                .baseUrl("https://nominatim.openstreetmap.org")
                .defaultHeader("User-Agent", "MonAppWebFlux/1.0 (votre-email@exemple.com)")
                .build();
    }
}