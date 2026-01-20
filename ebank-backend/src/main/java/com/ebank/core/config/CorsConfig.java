package com.ebank.core.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.cors.*;
import org.springframework.web.filter.CorsFilter;

import java.util.List;

@Configuration
public class CorsConfig {

    @Bean
    public CorsFilter corsFilter() {
        CorsConfiguration config = new CorsConfiguration();

        // Front Vite
        config.setAllowedOrigins(List.of("http://localhost:5173"));

        // Méthodes utilisées
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));

        // Headers autorisés (important pour Authorization: Bearer ...)
        config.setAllowedHeaders(List.of("Authorization", "Content-Type"));

        // Si tu n’utilises pas cookies/sessions, laisse false (JWT = header)
        config.setAllowCredentials(false);

        // (optionnel) expose des headers si besoin
        // config.setExposedHeaders(List.of("Authorization"));

        UrlBasedCorsConfigurationSource source = new UrlBasedCorsConfigurationSource();
        source.registerCorsConfiguration("/**", config);

        return new CorsFilter(source);
    }
}
