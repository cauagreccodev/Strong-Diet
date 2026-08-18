package com.strongdiet.backend.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Configuração do WebClient para chamadas HTTP a APIs externas.
 * <p>
 * Bean pré-configurado com a base URL da Open Food Facts API.
 */
@Configuration
public class WebClientConfig {

    private static final String OPEN_FOOD_FACTS_BASE_URL = "https://world.openfoodfacts.org";

    @Bean
    public WebClient openFoodFactsWebClient() {
        return WebClient.builder()
                .baseUrl(OPEN_FOOD_FACTS_BASE_URL)
                .defaultHeader("User-Agent", "StrongDiet/1.0 (Android BFF)")
                .build();
    }
}
