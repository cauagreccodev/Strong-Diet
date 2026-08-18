package com.strongdiet.android.ui.diet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.strongdiet.android.data.remote.dto.DietDayDto
import com.strongdiet.android.data.remote.dto.MealDto
import com.strongdiet.android.ui.components.ErrorBanner
import com.strongdiet.android.ui.components.MacroCard
import com.strongdiet.android.ui.components.ShimmerList
import com.strongdiet.android.util.UiState

/**
 * Tela principal de dieta — Diary-First (inspirado FatSecret).
 * Abre direto no diário do dia atual com macro totals e lista de refeições.
 */
@Composable
fun DietScreen(
    viewModel: DietViewModel = viewModel()
) {
    val dietDayState by viewModel.dietDayState.collectAsStateWithLifecycle()
    val selectedDate by viewModel.selectedDate.collectAsStateWithLifecycle()

    LaunchedEffect(Unit) {
        viewModel.loadDietDay()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Header do dia
        Text(
            text = "Diário Alimentar",
            style = MaterialTheme.typography.headlineMedium,
            color = MaterialTheme.colorScheme.onBackground,
            fontWeight = FontWeight.Bold
        )

        Text(
            text = selectedDate,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (val state = dietDayState) {
            is UiState.Idle -> {
                Text(
                    text = "Toque + para adicionar sua primeira refeição",
                    style = MaterialTheme.typography.bodyLarge,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            is UiState.Loading -> {
                ShimmerList(itemCount = 4)
            }

            is UiState.Success -> {
                DietDayContent(data = state.data)
            }

            is UiState.Error -> {
                ErrorBanner(
                    message = state.message,
                    onRetry = { viewModel.loadDietDay() }
                )
            }
        }
    }
}

@Composable
private fun DietDayContent(data: DietDayDto) {
    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        // Macro totals — ring cards
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MacroCard(
                    label = "Calorias",
                    currentValue = data.totals.totalCalories,
                    goalValue = 2000.0,
                    unit = "kcal",
                    modifier = Modifier.weight(1f)
                )
                MacroCard(
                    label = "Proteína",
                    currentValue = data.totals.totalProtein,
                    goalValue = 150.0,
                    modifier = Modifier.weight(1f)
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                MacroCard(
                    label = "Carboidratos",
                    currentValue = data.totals.totalCarbs,
                    goalValue = 250.0,
                    modifier = Modifier.weight(1f)
                )
                MacroCard(
                    label = "Gorduras",
                    currentValue = data.totals.totalFat,
                    goalValue = 65.0,
                    modifier = Modifier.weight(1f)
                )
            }
        }

        // Spacer
        item { Spacer(modifier = Modifier.height(8.dp)) }

        // Lista de refeições agrupada
        item {
            Text(
                text = "Refeições",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        if (data.meals.isEmpty()) {
            item {
                Text(
                    text = "Nenhuma refeição registrada hoje.",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f),
                    modifier = Modifier.padding(vertical = 16.dp)
                )
            }
        } else {
            items(data.meals) { meal ->
                MealItem(meal = meal)
            }
        }
    }
}

@Composable
private fun MealItem(meal: MealDto) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .padding(16.dp)
                .fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = meal.name,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Medium,
                    color = MaterialTheme.colorScheme.onSurface
                )
                Text(
                    text = "${meal.mealPeriod} • ${meal.source}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.5f)
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = "${meal.calories.toInt()} kcal",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.primary
                )
                Text(
                    text = "P${meal.protein.toInt()} C${meal.carbs.toInt()} G${meal.fat.toInt()}",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }
    }
}
