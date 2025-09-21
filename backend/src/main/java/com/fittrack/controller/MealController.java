package com.fittrack.controller;

import com.fittrack.dto.MealDTO;
import com.fittrack.security.UserPrincipal;
import com.fittrack.service.MealService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/meals")
public class MealController {
    
    @Autowired
    private MealService mealService;
    
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> createMeal(Authentication authentication, @Valid @RequestBody MealDTO mealDTO) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            MealDTO createdMeal = mealService.createMeal(userPrincipal.getId(), mealDTO);
            return ResponseEntity.ok(createdMeal);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getUserMeals(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<MealDTO> meals = mealService.getMealsByUserId(userPrincipal.getId());
            return ResponseEntity.ok(meals);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/{mealId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getMealById(@PathVariable Long mealId) {
        try {
            MealDTO meal = mealService.getMealById(mealId);
            return ResponseEntity.ok(meal);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{mealId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> updateMeal(@PathVariable Long mealId, @Valid @RequestBody MealDTO mealDTO) {
        try {
            MealDTO updatedMeal = mealService.updateMeal(mealId, mealDTO);
            return ResponseEntity.ok(updatedMeal);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{mealId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> deleteMeal(@PathVariable Long mealId) {
        try {
            mealService.deleteMeal(mealId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Meal deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/type/{mealType}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getMealsByType(Authentication authentication, @PathVariable String mealType) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<MealDTO> meals = mealService.getMealsByUserIdAndMealType(userPrincipal.getId(), mealType);
            return ResponseEntity.ok(meals);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/date")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getMealsByDate(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime date) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<MealDTO> meals = mealService.getMealsByDate(userPrincipal.getId(), date);
            return ResponseEntity.ok(meals);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/range")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getMealsByDateRange(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<MealDTO> meals = mealService.getMealsByUserIdAndDateRange(userPrincipal.getId(), startDate, endDate);
            return ResponseEntity.ok(meals);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/stats/calories")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getTotalCaloriesConsumed(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            Integer totalCalories = mealService.getTotalCaloriesConsumed(userPrincipal.getId(), startDate, endDate);
            Map<String, Integer> response = new HashMap<>();
            response.put("totalCaloriesConsumed", totalCalories);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/stats/macros")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getMacroNutrients(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            Map<String, Object> macros = new HashMap<>();
            macros.put("totalCalories", mealService.getTotalCaloriesConsumed(userPrincipal.getId(), startDate, endDate));
            macros.put("totalProtein", mealService.getTotalProteinConsumed(userPrincipal.getId(), startDate, endDate));
            macros.put("totalCarbohydrates", mealService.getTotalCarbohydratesConsumed(userPrincipal.getId(), startDate, endDate));
            macros.put("totalFats", mealService.getTotalFatsConsumed(userPrincipal.getId(), startDate, endDate));
            return ResponseEntity.ok(macros);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}

