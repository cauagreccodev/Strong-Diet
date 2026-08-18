package com.strongdiet.android.domain.model

/**
 * Modelo de UI para uma refeição.
 */
data class Meal(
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
