package com.fittrack.repository;

import com.fittrack.entity.Meal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface MealRepository extends JpaRepository<Meal, Long> {
    
    List<Meal> findByUserId(Long userId);
    
    List<Meal> findByUserIdAndMealType(Long userId, String mealType);
    
    List<Meal> findByUserIdAndConsumedAtBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT m FROM Meal m WHERE m.user.id = :userId AND DATE(m.consumedAt) = DATE(:date) ORDER BY m.consumedAt ASC")
    List<Meal> findMealsByDate(@Param("userId") Long userId, @Param("date") LocalDateTime date);
    
    @Query("SELECT SUM(m.totalCalories) FROM Meal m WHERE m.user.id = :userId AND m.consumedAt >= :startDate AND m.consumedAt <= :endDate")
    Integer getTotalCaloriesConsumed(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(m.protein) FROM Meal m WHERE m.user.id = :userId AND m.consumedAt >= :startDate AND m.consumedAt <= :endDate")
    Double getTotalProteinConsumed(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(m.carbohydrates) FROM Meal m WHERE m.user.id = :userId AND m.consumedAt >= :startDate AND m.consumedAt <= :endDate")
    Double getTotalCarbohydratesConsumed(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT SUM(m.fats) FROM Meal m WHERE m.user.id = :userId AND m.consumedAt >= :startDate AND m.consumedAt <= :endDate")
    Double getTotalFatsConsumed(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}

