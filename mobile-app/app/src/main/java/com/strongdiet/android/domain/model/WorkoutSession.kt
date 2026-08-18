package com.strongdiet.android.domain.model

/**
 * Modelo de UI para uma sessão de treino.
 */
data class WorkoutSession(
    val id: String,
    val name: String,
    val notes: String?,
    val date: String,
    val durationMinutes: Long,
    val exercises: List<ExerciseSet>,
    val timestamp: String
)

data class ExerciseSet(
    val exerciseName: String,
    val sets: Int,
    val reps: Int,
    val weight: Double,
    val weightUnit: String,
    val rpe: Double
)
