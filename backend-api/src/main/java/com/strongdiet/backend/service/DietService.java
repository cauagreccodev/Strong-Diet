package com.strongdiet.backend.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.strongdiet.backend.dto.*;
import com.strongdiet.backend.integration.OpenFoodFactsClient;
import com.strongdiet.backend.model.Meal;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

/**
 * Serviço de negócio para operações de dieta.
 * <p>
 * Responsável por:
 * - Consultar a API Open Food Facts e normalizar macros
 * - Registrar refeições manuais
 * - Buscar refeições do dia e calcular totais de macros
 * - Persistir dados no Cloud Firestore
 * <p>
 * Estrutura Firestore:
 *   users/{userId}/diet/{date}/meals/{mealId}
 */
@Service
public class DietService {

    private static final Logger log = LoggerFactory.getLogger(DietService.class);

    private final Firestore firestore;
    private final OpenFoodFactsClient openFoodFactsClient;

    public DietService(Firestore firestore, OpenFoodFactsClient openFoodFactsClient) {
        this.firestore = firestore;
        this.openFoodFactsClient = openFoodFactsClient;
    }

    /**
     * Consulta produto por barcode na Open Food Facts, extrai macros
     * e persiste como refeição no Firestore.
     */
    public MealResponse addMealByBarcode(String userId, String barcode, String date) throws ExecutionException, InterruptedException {
        JsonNode product = openFoodFactsClient.fetchProduct(barcode)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado para barcode: " + barcode));

        String name = OpenFoodFactsClient.extractProductName(product);
        double calories = OpenFoodFactsClient.extractNutrient(product, "energy-kcal_100g");
        double protein = OpenFoodFactsClient.extractNutrient(product, "proteins_100g");
        double carbs = OpenFoodFactsClient.extractNutrient(product, "carbohydrates_100g");
        double fat = OpenFoodFactsClient.extractNutrient(product, "fat_100g");

        Meal meal = new Meal(name, "SNACK", calories, protein, carbs, fat, 100.0, "g", "BARCODE");
        meal.setTimestamp(Instant.now().toString());

        return persistMeal(userId, date, meal);
    }

    /**
     * Registra manualmente um alimento com macros informados pelo usuário.
     */
    public MealResponse addMealManually(String userId, ManualFoodRequest request) throws ExecutionException, InterruptedException {
        Meal meal = new Meal(
                request.name(),
                request.mealPeriod(),
                request.calories(),
                request.protein(),
                request.carbs(),
                request.fat(),
                request.servingSize() != null ? request.servingSize() : 100.0,
                request.servingUnit() != null ? request.servingUnit() : "g",
                "MANUAL"
        );
        meal.setTimestamp(Instant.now().toString());

        return persistMeal(userId, request.date(), meal);
    }

    /**
     * Retorna todas as refeições de um dia e calcula os totais de macros.
     */
    public DietDayResponse getDietDay(String userId, String date) throws ExecutionException, InterruptedException {
        List<QueryDocumentSnapshot> documents = firestore
                .collection("users").document(userId)
                .collection("diet").document(date)
                .collection("meals")
                .get().get().getDocuments();

        List<MealResponse> meals = documents.stream()
                .map(doc -> {
                    Meal meal = Meal.fromFirestoreMap(doc.getId(), doc.getData());
                    return toMealResponse(meal);
                })
                .toList();

        double totalCalories = meals.stream().mapToDouble(MealResponse::calories).sum();
        double totalProtein = meals.stream().mapToDouble(MealResponse::protein).sum();
        double totalCarbs = meals.stream().mapToDouble(MealResponse::carbs).sum();
        double totalFat = meals.stream().mapToDouble(MealResponse::fat).sum();

        MacroTotals totals = new MacroTotals(totalCalories, totalProtein, totalCarbs, totalFat);

        return new DietDayResponse(userId, date, meals, totals);
    }

    // ---- Métodos internos ----

    private MealResponse persistMeal(String userId, String date, Meal meal) throws ExecutionException, InterruptedException {
        DocumentReference docRef = firestore
                .collection("users").document(userId)
                .collection("diet").document(date)
                .collection("meals")
                .add(meal.toFirestoreMap()).get();

        meal.setId(docRef.getId());
        log.info("Refeição registrada: {} para user {} no dia {}", meal.getName(), userId, date);
        return toMealResponse(meal);
    }

    private MealResponse toMealResponse(Meal meal) {
        return new MealResponse(
                meal.getId(),
                meal.getName(),
                meal.getMealPeriod(),
                meal.getCalories(),
                meal.getProtein(),
                meal.getCarbs(),
                meal.getFat(),
                meal.getServingSize(),
                meal.getServingUnit(),
                meal.getSource(),
                meal.getTimestamp()
        );
    }
}
