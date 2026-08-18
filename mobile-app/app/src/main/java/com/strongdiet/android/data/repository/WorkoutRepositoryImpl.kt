package com.strongdiet.android.data.repository

import com.strongdiet.android.data.remote.StrongDietApiService
import com.strongdiet.android.data.remote.dto.WorkoutSessionDto
import com.strongdiet.android.data.remote.dto.WorkoutSessionRequestDto
import com.strongdiet.android.domain.repository.WorkoutRepository

/**
 * Implementação concreta do WorkoutRepository utilizando Retrofit.
 */
class WorkoutRepositoryImpl(
    private val apiService: StrongDietApiService
) : WorkoutRepository {

    override suspend fun saveWorkout(userId: String, request: WorkoutSessionRequestDto): WorkoutSessionDto {
        return apiService.saveWorkout(userId, request)
    }

    override suspend fun getWorkoutHistory(userId: String): List<WorkoutSessionDto> {
        return apiService.getWorkoutHistory(userId)
    }
}
