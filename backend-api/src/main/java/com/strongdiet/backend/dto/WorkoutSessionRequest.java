package com.strongdiet.backend.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;

import java.util.List;

/**
 * Request para gravar uma sessão de treino completa.
 */
public record WorkoutSessionRequest(
        @NotBlank(message = "Nome do treino é obrigatório")
        String name,

        String notes,

        @NotBlank(message = "Data é obrigatória no formato YYYY-MM-DD")
        String date,

        long durationMinutes,

        @NotEmpty(message = "Ao menos um exercício é obrigatório")
        List<@Valid ExerciseSetRequest> exercises
) {}
