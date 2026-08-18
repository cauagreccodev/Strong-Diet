package com.strongdiet.backend.model;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Modelo de domínio para uma sessão de treino.
 * Contém uma lista de exercícios com séries, reps, peso e RPE.
 */
public class WorkoutSession {

    private String id;
    private String name;
    private String notes;
    private String date;
    private long durationMinutes;
    private List<ExerciseSet> exercises;
    private String timestamp;

    public WorkoutSession() {}

    public WorkoutSession(String name, String notes, String date, long durationMinutes, List<ExerciseSet> exercises) {
        this.name = name;
        this.notes = notes;
        this.date = date;
        this.durationMinutes = durationMinutes;
        this.exercises = exercises;
    }

    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("notes", notes);
        map.put("date", date);
        map.put("durationMinutes", durationMinutes);
        map.put("exercises", exercises != null ? exercises.stream().map(ExerciseSet::toFirestoreMap).toList() : List.of());
        map.put("timestamp", timestamp);
        return map;
    }

    @SuppressWarnings("unchecked")
    public static WorkoutSession fromFirestoreMap(String id, Map<String, Object> data) {
        WorkoutSession session = new WorkoutSession();
        session.setId(id);
        session.setName((String) data.getOrDefault("name", ""));
        session.setNotes((String) data.getOrDefault("notes", ""));
        session.setDate((String) data.getOrDefault("date", ""));
        session.setDurationMinutes(toLong(data.get("durationMinutes")));
        session.setTimestamp((String) data.getOrDefault("timestamp", ""));

        Object exercisesRaw = data.get("exercises");
        if (exercisesRaw instanceof List<?> list) {
            session.setExercises(
                    list.stream()
                            .filter(Map.class::isInstance)
                            .map(item -> ExerciseSet.fromFirestoreMap((Map<String, Object>) item))
                            .toList()
            );
        }

        return session;
    }

    private static long toLong(Object value) {
        if (value instanceof Number number) {
            return number.longValue();
        }
        return 0L;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    public String getDate() { return date; }
    public void setDate(String date) { this.date = date; }
    public long getDurationMinutes() { return durationMinutes; }
    public void setDurationMinutes(long durationMinutes) { this.durationMinutes = durationMinutes; }
    public List<ExerciseSet> getExercises() { return exercises; }
    public void setExercises(List<ExerciseSet> exercises) { this.exercises = exercises; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
