package com.fittrack.service;

import com.fittrack.dto.FoodItemDTO;
import com.fittrack.dto.MealDTO;
import com.fittrack.entity.FoodItem;
import com.fittrack.entity.Meal;
import com.fittrack.entity.User;
import com.fittrack.repository.MealRepository;
import com.fittrack.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class MealService {
    
    @Autowired
    private MealRepository mealRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public MealDTO createMeal(Long userId, MealDTO mealDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Error: User not found!"));
        
        Meal meal = new Meal(
            mealDTO.getName(),
            mealDTO.getDescription(),
            mealDTO.getMealType(),
            mealDTO.getConsumedAt(),
            mealDTO.getTotalCalories(),
            mealDTO.getProtein(),
            mealDTO.getCarbohydrates(),
            mealDTO.getFats(),
            mealDTO.getFiber(),
            mealDTO.getSugar(),
            user
        );
        
        Meal savedMeal = mealRepository.save(meal);
        return convertToDTO(savedMeal);
    }
    
    public MealDTO updateMeal(Long mealId, MealDTO mealDTO) {
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new RuntimeException("Error: Meal not found!"));
        
        meal.setName(mealDTO.getName());
        meal.setDescription(mealDTO.getDescription());
        meal.setMealType(mealDTO.getMealType());
        meal.setConsumedAt(mealDTO.getConsumedAt());
        meal.setTotalCalories(mealDTO.getTotalCalories());
        meal.setProtein(mealDTO.getProtein());
        meal.setCarbohydrates(mealDTO.getCarbohydrates());
        meal.setFats(mealDTO.getFats());
        meal.setFiber(mealDTO.getFiber());
        meal.setSugar(mealDTO.getSugar());
        
        Meal updatedMeal = mealRepository.save(meal);
        return convertToDTO(updatedMeal);
    }
    
    public MealDTO getMealById(Long mealId) {
        Meal meal = mealRepository.findById(mealId)
                .orElseThrow(() -> new RuntimeException("Error: Meal not found!"));
        return convertToDTO(meal);
    }
    
    public List<MealDTO> getMealsByUserId(Long userId) {
        List<Meal> meals = mealRepository.findByUserId(userId);
        return meals.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MealDTO> getMealsByUserIdAndMealType(Long userId, String mealType) {
        List<Meal> meals = mealRepository.findByUserIdAndMealType(userId, mealType);
        return meals.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MealDTO> getMealsByUserIdAndDateRange(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Meal> meals = mealRepository.findByUserIdAndConsumedAtBetween(userId, startDate, endDate);
        return meals.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<MealDTO> getMealsByDate(Long userId, LocalDateTime date) {
        List<Meal> meals = mealRepository.findMealsByDate(userId, date);
        return meals.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Integer getTotalCaloriesConsumed(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        Integer totalCalories = mealRepository.getTotalCaloriesConsumed(userId, startDate, endDate);
        return totalCalories != null ? totalCalories : 0;
    }
    
    public Double getTotalProteinConsumed(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        Double totalProtein = mealRepository.getTotalProteinConsumed(userId, startDate, endDate);
        return totalProtein != null ? totalProtein : 0.0;
    }
    
    public Double getTotalCarbohydratesConsumed(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        Double totalCarbs = mealRepository.getTotalCarbohydratesConsumed(userId, startDate, endDate);
        return totalCarbs != null ? totalCarbs : 0.0;
    }
    
    public Double getTotalFatsConsumed(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        Double totalFats = mealRepository.getTotalFatsConsumed(userId, startDate, endDate);
        return totalFats != null ? totalFats : 0.0;
    }
    
    public void deleteMeal(Long mealId) {
        if (!mealRepository.existsById(mealId)) {
            throw new RuntimeException("Error: Meal not found!");
        }
        mealRepository.deleteById(mealId);
    }
    
    private MealDTO convertToDTO(Meal meal) {
        List<FoodItemDTO> foodItemDTOs = null;
        if (meal.getFoodItems() != null) {
            foodItemDTOs = meal.getFoodItems().stream()
                    .map(this::convertFoodItemToDTO)
                    .collect(Collectors.toList());
        }
        
        return new MealDTO(
            meal.getId(),
            meal.getName(),
            meal.getDescription(),
            meal.getMealType(),
            meal.getConsumedAt(),
            meal.getTotalCalories(),
            meal.getProtein(),
            meal.getCarbohydrates(),
            meal.getFats(),
            meal.getFiber(),
            meal.getSugar(),
            meal.getUser().getId(),
            foodItemDTOs
        );
    }
    
    private FoodItemDTO convertFoodItemToDTO(FoodItem foodItem) {
        return new FoodItemDTO(
            foodItem.getId(),
            foodItem.getName(),
            foodItem.getDescription(),
            foodItem.getQuantity(),
            foodItem.getUnit(),
            foodItem.getCalories(),
            foodItem.getProtein(),
            foodItem.getCarbohydrates(),
            foodItem.getFats(),
            foodItem.getFiber(),
            foodItem.getSugar(),
            foodItem.getMeal().getId()
        );
    }
}

