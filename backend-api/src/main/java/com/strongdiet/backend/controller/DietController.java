package com.strongdiet.backend.controller;

import com.strongdiet.backend.dto.DietDayResponse;
import com.strongdiet.backend.dto.ManualFoodRequest;
import com.strongdiet.backend.dto.MealResponse;
import com.strongdiet.backend.service.DietService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.concurrent.ExecutionException;

/**
 * Controller REST para operações de dieta.
 * <p>
 * Endpoints:
 * - POST /api/v1/diet/{userId}/barcode/{barcode}?date=YYYY-MM-DD
 * - POST /api/v1/diet/{userId}/manual
 * - GET  /api/v1/diet/{userId}/day/{date}
 */
@RestController
@RequestMapping("/api/v1/diet")
public class DietController {

    private final DietService dietService;

    public DietController(DietService dietService) {
        this.dietService = dietService;
    }

    /**
     * Consulta produto por código de barras na Open Food Facts,
     * extrai calorias/macros e persiste no Firestore.
     */
    @PostMapping("/{userId}/barcode/{barcode}")
    public ResponseEntity<MealResponse> addByBarcode(
            @PathVariable String userId,
            @PathVariable String barcode,
            @RequestParam String date
    ) throws ExecutionException, InterruptedException {
        MealResponse response = dietService.addMealByBarcode(userId, barcode, date);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Registro manual de alimento com macros informados pelo usuário.
     */
    @PostMapping("/{userId}/manual")
    public ResponseEntity<MealResponse> addManually(
            @PathVariable String userId,
            @RequestBody @Valid ManualFoodRequest request
    ) throws ExecutionException, InterruptedException {
        MealResponse response = dietService.addMealManually(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Retorna todas as refeições e totais de macros de um dia específico.
     */
    @GetMapping("/{userId}/day/{date}")
    public ResponseEntity<DietDayResponse> getDietDay(
            @PathVariable String userId,
            @PathVariable String date
    ) throws ExecutionException, InterruptedException {
        DietDayResponse response = dietService.getDietDay(userId, date);
        return ResponseEntity.ok(response);
    }
}
