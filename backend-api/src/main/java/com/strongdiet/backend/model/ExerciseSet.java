package com.strongdiet.backend.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Modelo de domínio para uma série de exercício dentro de uma sessão de treino.
 */
public class ExerciseSet {

    private String exerciseName;
    private int sets;
    private int reps;
    private double weight;
    private String weightUnit;
    private double rpe;

    public ExerciseSet() {}

    public ExerciseSet(String exerciseName, int sets, int reps, double weight, String weightUnit, double rpe) {
        this.exerciseName = exerciseName;
        this.sets = sets;
        this.reps = reps;
        this.weight = weight;
        this.weightUnit = weightUnit;
        this.rpe = rpe;
    }

    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("exerciseName", exerciseName);
        map.put("sets", sets);
        map.put("reps", reps);
        map.put("weight", weight);
        map.put("weightUnit", weightUnit);
        map.put("rpe", rpe);
        return map;
    }

    public static ExerciseSet fromFirestoreMap(Map<String, Object> data) {
        ExerciseSet set = new ExerciseSet();
        set.setExerciseName((String) data.getOrDefault("exerciseName", ""));
        set.setSets(toInt(data.get("sets")));
        set.setReps(toInt(data.get("reps")));
        set.setWeight(toDouble(data.get("weight")));
        set.setWeightUnit((String) data.getOrDefault("weightUnit", "kg"));
        set.setRpe(toDouble(data.get("rpe")));
        return set;
    }

    private static int toInt(Object value) {
        if (value instanceof Number number) {
            return number.intValue();
        }
        return 0;
    }

    private static double toDouble(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        return 0.0;
    }

    // Getters e Setters
    public String getExerciseName() { return exerciseName; }
    public void setExerciseName(String exerciseName) { this.exerciseName = exerciseName; }
    public int getSets() { return sets; }
    public void setSets(int sets) { this.sets = sets; }
    public int getReps() { return reps; }
    public void setReps(int reps) { this.reps = reps; }
    public double getWeight() { return weight; }
    public void setWeight(double weight) { this.weight = weight; }
    public String getWeightUnit() { return weightUnit; }
    public void setWeightUnit(String weightUnit) { this.weightUnit = weightUnit; }
    public double getRpe() { return rpe; }
    public void setRpe(double rpe) { this.rpe = rpe; }
}
