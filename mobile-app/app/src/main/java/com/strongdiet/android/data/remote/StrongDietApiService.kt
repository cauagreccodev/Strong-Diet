package com.strongdiet.android.data.remote

import com.strongdiet.android.data.remote.dto.*
import retrofit2.http.*

/**
 * Interface Retrofit para comunicação com o backend BFF Strong-Diet.
 * Todas as funções utilizam suspend para integração com Kotlin Coroutines.
 */
interface StrongDietApiService {

    // ---- Diet Endpoints ----

    @POST("diet/{userId}/barcode/{barcode}")
    suspend fun addMealByBarcode(
        @Path("userId") userId: String,
        @Path("barcode") barcode: String,
        @Query("date") date: String
    ): MealDto

    @POST("diet/{userId}/manual")
    suspend fun addMealManually(
        @Path("userId") userId: String,
        @Body request: ManualFoodRequestDto
    ): MealDto

    @GET("diet/{userId}/day/{date}")
    suspend fun getDietDay(
        @Path("userId") userId: String,
        @Path("date") date: String
    ): DietDayDto

    // ---- Workout Endpoints ----

    @POST("workouts/{userId}")
    suspend fun saveWorkout(
        @Path("userId") userId: String,
        @Body request: WorkoutSessionRequestDto
    ): WorkoutSessionDto

    @GET("workouts/{userId}/history")
    suspend fun getWorkoutHistory(
        @Path("userId") userId: String
    ): List<WorkoutSessionDto>
}
