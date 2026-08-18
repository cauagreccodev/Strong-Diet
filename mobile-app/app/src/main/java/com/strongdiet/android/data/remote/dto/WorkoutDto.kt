package com.strongdiet.android.data.remote.dto

/**
 * DTOs de rede para a seção de treino.
 * Mapeiam diretamente as respostas JSON do backend BFF.
 */

data class WorkoutSessionDto(
    val id: String,
    val name: String,
    val notes: String?,
    val date: String,
    val durationMinutes: Long,
    val exercises: List<ExerciseSetDto>,
    val timestamp: String
)

data class ExerciseSetDto(
    val exerciseName: String,
    val sets: Int,
    val reps: Int,
    val weight: Double,
    val weightUnit: String?,
    val rpe: Double
)

data class WorkoutSessionRequestDto(
    val name: String,
    val notes: String?,
    val date: String,
    val durationMinutes: Long,
    val exercises: List<ExerciseSetDto>
)
