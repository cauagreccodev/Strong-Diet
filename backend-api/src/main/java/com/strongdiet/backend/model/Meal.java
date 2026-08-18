package com.strongdiet.backend.model;

import java.util.HashMap;
import java.util.Map;

/**
 * Modelo de domínio para uma refeição.
 * Mapeado diretamente para/do Cloud Firestore.
 */
public class Meal {

    private String id;
    private String name;
    private String mealPeriod;
    private double calories;
    private double protein;
    private double carbs;
    private double fat;
    private double servingSize;
    private String servingUnit;
    private String source; // "BARCODE" ou "MANUAL"
    private String timestamp;

    public Meal() {}

    public Meal(String name, String mealPeriod, double calories, double protein,
                double carbs, double fat, double servingSize, String servingUnit, String source) {
        this.name = name;
        this.mealPeriod = mealPeriod;
        this.calories = calories;
        this.protein = protein;
        this.carbs = carbs;
        this.fat = fat;
        this.servingSize = servingSize;
        this.servingUnit = servingUnit;
        this.source = source;
    }

    /**
     * Converte o modelo para um Map compatível com Firestore.
     */
    public Map<String, Object> toFirestoreMap() {
        Map<String, Object> map = new HashMap<>();
        map.put("name", name);
        map.put("mealPeriod", mealPeriod);
        map.put("calories", calories);
        map.put("protein", protein);
        map.put("carbs", carbs);
        map.put("fat", fat);
        map.put("servingSize", servingSize);
        map.put("servingUnit", servingUnit);
        map.put("source", source);
        map.put("timestamp", timestamp);
        return map;
    }

    /**
     * Cria um Meal a partir de um Map do Firestore.
     */
    public static Meal fromFirestoreMap(String id, Map<String, Object> data) {
        Meal meal = new Meal();
        meal.setId(id);
        meal.setName((String) data.getOrDefault("name", ""));
        meal.setMealPeriod((String) data.getOrDefault("mealPeriod", ""));
        meal.setCalories(toDouble(data.get("calories")));
        meal.setProtein(toDouble(data.get("protein")));
        meal.setCarbs(toDouble(data.get("carbs")));
        meal.setFat(toDouble(data.get("fat")));
        meal.setServingSize(toDouble(data.get("servingSize")));
        meal.setServingUnit((String) data.getOrDefault("servingUnit", "g"));
        meal.setSource((String) data.getOrDefault("source", "MANUAL"));
        meal.setTimestamp((String) data.getOrDefault("timestamp", ""));
        return meal;
    }

    private static double toDouble(Object value) {
        if (value instanceof Number number) {
            return number.doubleValue();
        }
        return 0.0;
    }

    // Getters e Setters
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getMealPeriod() { return mealPeriod; }
    public void setMealPeriod(String mealPeriod) { this.mealPeriod = mealPeriod; }
    public double getCalories() { return calories; }
    public void setCalories(double calories) { this.calories = calories; }
    public double getProtein() { return protein; }
    public void setProtein(double protein) { this.protein = protein; }
    public double getCarbs() { return carbs; }
    public void setCarbs(double carbs) { this.carbs = carbs; }
    public double getFat() { return fat; }
    public void setFat(double fat) { this.fat = fat; }
    public double getServingSize() { return servingSize; }
    public void setServingSize(double servingSize) { this.servingSize = servingSize; }
    public String getServingUnit() { return servingUnit; }
    public void setServingUnit(String servingUnit) { this.servingUnit = servingUnit; }
    public String getSource() { return source; }
    public void setSource(String source) { this.source = source; }
    public String getTimestamp() { return timestamp; }
    public void setTimestamp(String timestamp) { this.timestamp = timestamp; }
}
