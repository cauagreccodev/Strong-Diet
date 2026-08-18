package com.strongdiet.backend.integration;

import com.fasterxml.jackson.databind.JsonNode;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Optional;

/**
 * Cliente HTTP para a API Open Food Facts.
 * <p>
 * Consulta dados nutricionais de produtos por código de barras.
 * Endpoint: GET /api/v2/product/{barcode}.json
 */
@Component
public class OpenFoodFactsClient {

    private static final Logger log = LoggerFactory.getLogger(OpenFoodFactsClient.class);

    private final WebClient webClient;

    public OpenFoodFactsClient(WebClient openFoodFactsWebClient) {
        this.webClient = openFoodFactsWebClient;
    }

    /**
     * Consulta um produto pelo código de barras.
     *
     * @param barcode Código de barras EAN/UPC do produto
     * @return Optional contendo o JsonNode do produto, ou vazio se não encontrado
     */
    public Optional<JsonNode> fetchProduct(String barcode) {
        try {
            JsonNode response = webClient.get()
                    .uri("/api/v2/product/{barcode}.json", barcode)
                    .retrieve()
                    .bodyToMono(JsonNode.class)
                    .block();

            if (response != null && response.has("status") && response.get("status").asInt() == 1) {
                return Optional.ofNullable(response.get("product"));
            }

            log.warn("Produto não encontrado para barcode: {}", barcode);
            return Optional.empty();

        } catch (Exception e) {
            log.error("Erro ao consultar Open Food Facts para barcode {}: {}", barcode, e.getMessage());
            return Optional.empty();
        }
    }

    /**
     * Extrai o nome do produto a partir do JsonNode.
     */
    public static String extractProductName(JsonNode product) {
        if (product.has("product_name") && !product.get("product_name").asText().isBlank()) {
            return product.get("product_name").asText();
        }
        if (product.has("product_name_en") && !product.get("product_name_en").asText().isBlank()) {
            return product.get("product_name_en").asText();
        }
        return "Produto Desconhecido";
    }

    /**
     * Extrai valor nutricional por 100g a partir do node "nutriments".
     */
    public static double extractNutrient(JsonNode product, String nutrientKey) {
        JsonNode nutriments = product.get("nutriments");
        if (nutriments != null && nutriments.has(nutrientKey)) {
            return nutriments.get(nutrientKey).asDouble(0.0);
        }
        return 0.0;
    }
}
