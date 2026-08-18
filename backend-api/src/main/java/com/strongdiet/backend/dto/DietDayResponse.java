package com.strongdiet.backend.dto;

import java.util.List;

/**
 * Resposta com todas as refeições e totais de macronutrientes de um dia.
 */
public record DietDayResponse(
        String userId,
        String date,
        List<MealResponse> meals,
        MacroTotals totals
) {}
