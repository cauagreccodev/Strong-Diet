package com.strongdiet.backend.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

/**
 * Request representando uma série individual de um exercício.
 * Inclui suporte a RPE (Rate of Perceived Exertion).
 */
public record ExerciseSetRequest(
        @NotBlank(message = "Nome do exercício é obrigatório")
        String exerciseName,

        @Min(value = 1, message = "Número de séries deve ser >= 1")
        int sets,

        @Min(value = 1, message = "Número de repetições deve ser >= 1")
        int reps,

        @Min(value = 0, message = "Peso não pode ser negativo")
        double weight,

        String weightUnit,

        @Min(value = 0, message = "RPE deve ser >= 0")
        double rpe
) {}
