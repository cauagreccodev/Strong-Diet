package com.strongdiet.backend.controller;

import com.strongdiet.backend.dto.WorkoutSessionRequest;
import com.strongdiet.backend.dto.WorkoutSessionResponse;
import com.strongdiet.backend.service.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.concurrent.ExecutionException;

/**
 * Controller REST para operações de treino.
 * <p>
 * Endpoints:
 * - POST /api/v1/workouts/{userId}
 * - GET  /api/v1/workouts/{userId}/history
 */
@RestController
@RequestMapping("/api/v1/workouts")
public class WorkoutController {

    private final WorkoutService workoutService;

    public WorkoutController(WorkoutService workoutService) {
        this.workoutService = workoutService;
    }

    /**
     * Grava uma sessão de treino completa (exercícios, séries, reps, peso, RPE).
     */
    @PostMapping("/{userId}")
    public ResponseEntity<WorkoutSessionResponse> saveWorkout(
            @PathVariable String userId,
            @RequestBody @Valid WorkoutSessionRequest request
    ) throws ExecutionException, InterruptedException {
        WorkoutSessionResponse response = workoutService.saveWorkout(userId, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    /**
     * Retorna o histórico de treinos anteriores do usuário.
     */
    @GetMapping("/{userId}/history")
    public ResponseEntity<List<WorkoutSessionResponse>> getHistory(
            @PathVariable String userId
    ) throws ExecutionException, InterruptedException {
        List<WorkoutSessionResponse> history = workoutService.getWorkoutHistory(userId);
        return ResponseEntity.ok(history);
    }
}
