package com.strongdiet.backend.dto;

/**
 * Resposta com dados de uma refeição individual.
 */
public record MealResponse(
        String id,
        String name,
        String mealPeriod,
        double calories,
        double protein,
        double carbs,
        double fat,
        double servingSize,
        String servingUnit,
        String source,
        String timestamp
) {}
