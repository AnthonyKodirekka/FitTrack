package com.fittrack.controller;

import com.fittrack.dto.WorkoutDTO;
import com.fittrack.security.UserPrincipal;
import com.fittrack.service.WorkoutService;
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
@RequestMapping("/api/workouts")
public class WorkoutController {
    
    @Autowired
    private WorkoutService workoutService;
    
    @PostMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> createWorkout(Authentication authentication, @Valid @RequestBody WorkoutDTO workoutDTO) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            WorkoutDTO createdWorkout = workoutService.createWorkout(userPrincipal.getId(), workoutDTO);
            return ResponseEntity.ok(createdWorkout);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getUserWorkouts(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<WorkoutDTO> workouts = workoutService.getWorkoutsByUserId(userPrincipal.getId());
            return ResponseEntity.ok(workouts);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/{workoutId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getWorkoutById(@PathVariable Long workoutId) {
        try {
            WorkoutDTO workout = workoutService.getWorkoutById(workoutId);
            return ResponseEntity.ok(workout);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{workoutId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> updateWorkout(@PathVariable Long workoutId, @Valid @RequestBody WorkoutDTO workoutDTO) {
        try {
            WorkoutDTO updatedWorkout = workoutService.updateWorkout(workoutId, workoutDTO);
            return ResponseEntity.ok(updatedWorkout);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{workoutId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> deleteWorkout(@PathVariable Long workoutId) {
        try {
            workoutService.deleteWorkout(workoutId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Workout deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getWorkoutsByStatus(Authentication authentication, @PathVariable String status) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<WorkoutDTO> workouts = workoutService.getWorkoutsByUserIdAndStatus(userPrincipal.getId(), status);
            return ResponseEntity.ok(workouts);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/upcoming")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getUpcomingWorkouts(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<WorkoutDTO> workouts = workoutService.getUpcomingWorkouts(userPrincipal.getId(), startDate, endDate);
            return ResponseEntity.ok(workouts);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/completed")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getCompletedWorkouts(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<WorkoutDTO> workouts = workoutService.getCompletedWorkouts(userPrincipal.getId());
            return ResponseEntity.ok(workouts);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PostMapping("/{workoutId}/complete")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> completeWorkout(@PathVariable Long workoutId) {
        try {
            WorkoutDTO completedWorkout = workoutService.completeWorkout(workoutId);
            return ResponseEntity.ok(completedWorkout);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/stats/calories")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getTotalCaloriesBurned(
            Authentication authentication,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime endDate) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            Integer totalCalories = workoutService.getTotalCaloriesBurned(userPrincipal.getId(), startDate, endDate);
            Map<String, Integer> response = new HashMap<>();
            response.put("totalCaloriesBurned", totalCalories);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}

