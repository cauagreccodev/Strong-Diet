package com.strongdiet.android.data.repository

import com.strongdiet.android.data.remote.StrongDietApiService
import com.strongdiet.android.data.remote.dto.DietDayDto
import com.strongdiet.android.data.remote.dto.ManualFoodRequestDto
import com.strongdiet.android.data.remote.dto.MealDto
import com.strongdiet.android.domain.repository.DietRepository

/**
 * Implementação concreta do DietRepository utilizando Retrofit.
 */
class DietRepositoryImpl(
    private val apiService: StrongDietApiService
) : DietRepository {

    override suspend fun addMealByBarcode(userId: String, barcode: String, date: String): MealDto {
        return apiService.addMealByBarcode(userId, barcode, date)
    }

    override suspend fun addMealManually(userId: String, request: ManualFoodRequestDto): MealDto {
        return apiService.addMealManually(userId, request)
    }

    override suspend fun getDietDay(userId: String, date: String): DietDayDto {
        return apiService.getDietDay(userId, date)
    }
}
