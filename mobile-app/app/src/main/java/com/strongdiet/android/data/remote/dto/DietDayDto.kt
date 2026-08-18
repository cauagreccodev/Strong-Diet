package com.strongdiet.android.data.remote.dto

/**
 * DTOs de rede para a seção de dieta.
 * Mapeiam diretamente as respostas JSON do backend BFF.
 */

data class DietDayDto(
    val userId: String,
    val date: String,
    val meals: List<MealDto>,
    val totals: MacroTotalsDto
)

data class MealDto(
    val id: String,
    val name: String,
    val mealPeriod: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servingSize: Double,
    val servingUnit: String,
    val source: String,
    val timestamp: String
)

data class MacroTotalsDto(
    val totalCalories: Double,
    val totalProtein: Double,
    val totalCarbs: Double,
    val totalFat: Double
)

data class ManualFoodRequestDto(
    val name: String,
    val mealPeriod: String,
    val calories: Double,
    val protein: Double,
    val carbs: Double,
    val fat: Double,
    val servingSize: Double?,
    val servingUnit: String?,
    val date: String
)
