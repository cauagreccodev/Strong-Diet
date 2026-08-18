package com.strongdiet.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

/**
 * Request para registro manual de alimento.
 * Validado com Jakarta Bean Validation.
 */
public record ManualFoodRequest(
        @NotBlank(message = "Nome do alimento é obrigatório")
        String name,

        @NotBlank(message = "Período da refeição é obrigatório (BREAKFAST, LUNCH, DINNER, SNACK)")
        String mealPeriod,

        @NotNull(message = "Calorias são obrigatórias")
        @Min(value = 0, message = "Calorias não podem ser negativas")
        Double calories,

        @NotNull(message = "Proteínas são obrigatórias")
        @Min(value = 0, message = "Proteínas não podem ser negativas")
        Double protein,

        @NotNull(message = "Carboidratos são obrigatórios")
        @Min(value = 0, message = "Carboidratos não podem ser negativos")
        Double carbs,

        @NotNull(message = "Gorduras são obrigatórias")
        @Min(value = 0, message = "Gorduras não podem ser negativas")
        Double fat,

        @Positive(message = "Tamanho da porção deve ser positivo")
        Double servingSize,

        String servingUnit,

        @NotBlank(message = "Data é obrigatória no formato YYYY-MM-DD")
        String date
) {}
