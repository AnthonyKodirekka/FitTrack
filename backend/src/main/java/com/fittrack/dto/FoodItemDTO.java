package com.fittrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class FoodItemDTO {
    
    private Long id;
    
    @NotBlank
    private String name;
    
    private String description;
    
    @NotNull
    private Double quantity;
    
    @NotNull
    private String unit;
    
    @NotNull
    private Integer calories;
    
    @NotNull
    private Double protein;
    
    @NotNull
    private Double carbohydrates;
    
    @NotNull
    private Double fats;
    
    @NotNull
    private Double fiber;
    
    @NotNull
    private Double sugar;
    
    private Long mealId;
    
    // Constructors
    public FoodItemDTO() {}
    
    public FoodItemDTO(Long id, String name, String description, Double quantity, String unit,
                      Integer calories, Double protein, Double carbohydrates, Double fats,
                      Double fiber, Double sugar, Long mealId) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.quantity = quantity;
        this.unit = unit;
        this.calories = calories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
        this.fiber = fiber;
        this.sugar = sugar;
        this.mealId = mealId;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getQuantity() { return quantity; }
    public void setQuantity(Double quantity) { this.quantity = quantity; }
    
    public String getUnit() { return unit; }
    public void setUnit(String unit) { this.unit = unit; }
    
    public Integer getCalories() { return calories; }
    public void setCalories(Integer calories) { this.calories = calories; }
    
    public Double getProtein() { return protein; }
    public void setProtein(Double protein) { this.protein = protein; }
    
    public Double getCarbohydrates() { return carbohydrates; }
    public void setCarbohydrates(Double carbohydrates) { this.carbohydrates = carbohydrates; }
    
    public Double getFats() { return fats; }
    public void setFats(Double fats) { this.fats = fats; }
    
    public Double getFiber() { return fiber; }
    public void setFiber(Double fiber) { this.fiber = fiber; }
    
    public Double getSugar() { return sugar; }
    public void setSugar(Double sugar) { this.sugar = sugar; }
    
    public Long getMealId() { return mealId; }
    public void setMealId(Long mealId) { this.mealId = mealId; }
}

