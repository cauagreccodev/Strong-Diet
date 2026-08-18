package com.strongdiet.android.domain.repository

import com.strongdiet.android.data.remote.dto.WorkoutSessionDto
import com.strongdiet.android.data.remote.dto.WorkoutSessionRequestDto

/**
 * Contrato de repositório para operações de treino.
 * Implementação concreta na camada data.
 */
interface WorkoutRepository {

    suspend fun saveWorkout(userId: String, request: WorkoutSessionRequestDto): WorkoutSessionDto

    suspend fun getWorkoutHistory(userId: String): List<WorkoutSessionDto>
}
