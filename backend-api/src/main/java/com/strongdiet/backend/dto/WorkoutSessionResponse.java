package com.strongdiet.backend.dto;

import java.util.List;

/**
 * Resposta com dados de uma sessão de treino.
 */
public record WorkoutSessionResponse(
        String id,
        String name,
        String notes,
        String date,
        long durationMinutes,
        List<ExerciseSetRequest> exercises,
        String timestamp
) {}
