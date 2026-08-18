package com.strongdiet.backend.dto;

/**
 * Totais de macronutrientes agregados de um dia.
 */
public record MacroTotals(
        double totalCalories,
        double totalProtein,
        double totalCarbs,
        double totalFat
) {}
