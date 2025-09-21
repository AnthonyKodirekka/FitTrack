package com.fittrack.repository;

import com.fittrack.entity.Workout;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    
    List<Workout> findByUserId(Long userId);
    
    List<Workout> findByUserIdAndStatus(Long userId, String status);
    
    List<Workout> findByUserIdAndScheduledDateBetween(Long userId, LocalDateTime startDate, LocalDateTime endDate);
    
    @Query("SELECT w FROM Workout w WHERE w.user.id = :userId AND w.scheduledDate >= :startDate AND w.scheduledDate <= :endDate ORDER BY w.scheduledDate ASC")
    List<Workout> findUpcomingWorkouts(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
    
    @Query("SELECT w FROM Workout w WHERE w.user.id = :userId AND w.status = 'completed' ORDER BY w.completedDate DESC")
    List<Workout> findCompletedWorkouts(@Param("userId") Long userId);
    
    @Query("SELECT SUM(w.caloriesBurned) FROM Workout w WHERE w.user.id = :userId AND w.status = 'completed' AND w.completedDate >= :startDate AND w.completedDate <= :endDate")
    Integer getTotalCaloriesBurned(@Param("userId") Long userId, @Param("startDate") LocalDateTime startDate, @Param("endDate") LocalDateTime endDate);
}

