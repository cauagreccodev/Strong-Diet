package com.strongdiet.backend.service;

import com.google.cloud.firestore.DocumentReference;
import com.google.cloud.firestore.Firestore;
import com.google.cloud.firestore.QueryDocumentSnapshot;
import com.strongdiet.backend.dto.ExerciseSetRequest;
import com.strongdiet.backend.dto.WorkoutSessionRequest;
import com.strongdiet.backend.dto.WorkoutSessionResponse;
import com.strongdiet.backend.model.ExerciseSet;
import com.strongdiet.backend.model.WorkoutSession;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.List;
import java.util.concurrent.ExecutionException;

/**
 * Serviço de negócio para operações de treino.
 * <p>
 * Responsável por:
 * - Gravar sessões de treino no Firestore
 * - Consultar histórico de treinos
 * <p>
 * Estrutura Firestore:
 *   users/{userId}/workouts/{workoutId}
 */
@Service
public class WorkoutService {

    private static final Logger log = LoggerFactory.getLogger(WorkoutService.class);

    private final Firestore firestore;

    public WorkoutService(Firestore firestore) {
        this.firestore = firestore;
    }

    /**
     * Grava uma sessão de treino completa no Firestore.
     */
    public WorkoutSessionResponse saveWorkout(String userId, WorkoutSessionRequest request) throws ExecutionException, InterruptedException {
        List<ExerciseSet> exercises = request.exercises().stream()
                .map(e -> new ExerciseSet(
                        e.exerciseName(),
                        e.sets(),
                        e.reps(),
                        e.weight(),
                        e.weightUnit() != null ? e.weightUnit() : "kg",
                        e.rpe()
                ))
                .toList();

        WorkoutSession session = new WorkoutSession(
                request.name(),
                request.notes(),
                request.date(),
                request.durationMinutes(),
                exercises
        );
        session.setTimestamp(Instant.now().toString());

        DocumentReference docRef = firestore
                .collection("users").document(userId)
                .collection("workouts")
                .add(session.toFirestoreMap()).get();

        session.setId(docRef.getId());
        log.info("Treino registrado: {} para user {}", session.getName(), userId);

        return toResponse(session, request.exercises());
    }

    /**
     * Retorna o histórico de treinos de um usuário, ordenado por data (mais recente primeiro).
     */
    public List<WorkoutSessionResponse> getWorkoutHistory(String userId) throws ExecutionException, InterruptedException {
        List<QueryDocumentSnapshot> documents = firestore
                .collection("users").document(userId)
                .collection("workouts")
                .orderBy("date", com.google.cloud.firestore.Query.Direction.DESCENDING)
                .get().get().getDocuments();

        return documents.stream()
                .map(doc -> {
                    WorkoutSession session = WorkoutSession.fromFirestoreMap(doc.getId(), doc.getData());
                    List<ExerciseSetRequest> exerciseDtos = session.getExercises() != null
                            ? session.getExercises().stream()
                                .map(e -> new ExerciseSetRequest(
                                        e.getExerciseName(),
                                        e.getSets(),
                                        e.getReps(),
                                        e.getWeight(),
                                        e.getWeightUnit(),
                                        e.getRpe()
                                ))
                                .toList()
                            : List.of();
                    return new WorkoutSessionResponse(
                            session.getId(),
                            session.getName(),
                            session.getNotes(),
                            session.getDate(),
                            session.getDurationMinutes(),
                            exerciseDtos,
                            session.getTimestamp()
                    );
                })
                .toList();
    }

    private WorkoutSessionResponse toResponse(WorkoutSession session, List<ExerciseSetRequest> exercises) {
        return new WorkoutSessionResponse(
                session.getId(),
                session.getName(),
                session.getNotes(),
                session.getDate(),
                session.getDurationMinutes(),
                exercises,
                session.getTimestamp()
        );
    }
}
