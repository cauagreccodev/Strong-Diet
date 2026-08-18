package com.strongdiet.android.domain.repository

import com.strongdiet.android.data.remote.dto.DietDayDto
import com.strongdiet.android.data.remote.dto.ManualFoodRequestDto
import com.strongdiet.android.data.remote.dto.MealDto

/**
 * Contrato de repositório para operações de dieta.
 * Implementação concreta na camada data.
 */
interface DietRepository {

    suspend fun addMealByBarcode(userId: String, barcode: String, date: String): MealDto

    suspend fun addMealManually(userId: String, request: ManualFoodRequestDto): MealDto

    suspend fun getDietDay(userId: String, date: String): DietDayDto
}
