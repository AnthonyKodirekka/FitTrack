package com.fittrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

public class MealDTO {
    
    private Long id;
    
    @NotBlank
    private String name;
    
    private String description;
    
    @NotNull
    private String mealType;
    
    @NotNull
    private LocalDateTime consumedAt;
    
    @NotNull
    private Integer totalCalories;
    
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
    
    private Long userId;
    
    private List<FoodItemDTO> foodItems;
    
    // Constructors
    public MealDTO() {}
    
    public MealDTO(Long id, String name, String description, String mealType, LocalDateTime consumedAt,
                  Integer totalCalories, Double protein, Double carbohydrates, Double fats,
                  Double fiber, Double sugar, Long userId, List<FoodItemDTO> foodItems) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.mealType = mealType;
        this.consumedAt = consumedAt;
        this.totalCalories = totalCalories;
        this.protein = protein;
        this.carbohydrates = carbohydrates;
        this.fats = fats;
        this.fiber = fiber;
        this.sugar = sugar;
        this.userId = userId;
        this.foodItems = foodItems;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getMealType() { return mealType; }
    public void setMealType(String mealType) { this.mealType = mealType; }
    
    public LocalDateTime getConsumedAt() { return consumedAt; }
    public void setConsumedAt(LocalDateTime consumedAt) { this.consumedAt = consumedAt; }
    
    public Integer getTotalCalories() { return totalCalories; }
    public void setTotalCalories(Integer totalCalories) { this.totalCalories = totalCalories; }
    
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
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public List<FoodItemDTO> getFoodItems() { return foodItems; }
    public void setFoodItems(List<FoodItemDTO> foodItems) { this.foodItems = foodItems; }
}

