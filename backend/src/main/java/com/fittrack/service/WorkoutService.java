package com.fittrack.service;

import com.fittrack.dto.ExerciseDTO;
import com.fittrack.dto.WorkoutDTO;
import com.fittrack.entity.Exercise;
import com.fittrack.entity.User;
import com.fittrack.entity.Workout;
import com.fittrack.repository.UserRepository;
import com.fittrack.repository.WorkoutRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class WorkoutService {
    
    @Autowired
    private WorkoutRepository workoutRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public WorkoutDTO createWorkout(Long userId, WorkoutDTO workoutDTO) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Error: User not found!"));
        
        Workout workout = new Workout(
            workoutDTO.getName(),
            workoutDTO.getDescription(),
            workoutDTO.getType(),
            workoutDTO.getDuration(),
            workoutDTO.getCaloriesBurned(),
            workoutDTO.getDifficulty(),
            workoutDTO.getScheduledDate(),
            workoutDTO.getStatus(),
            user
        );
        
        Workout savedWorkout = workoutRepository.save(workout);
        return convertToDTO(savedWorkout);
    }
    
    public WorkoutDTO updateWorkout(Long workoutId, WorkoutDTO workoutDTO) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Error: Workout not found!"));
        
        workout.setName(workoutDTO.getName());
        workout.setDescription(workoutDTO.getDescription());
        workout.setType(workoutDTO.getType());
        workout.setDuration(workoutDTO.getDuration());
        workout.setCaloriesBurned(workoutDTO.getCaloriesBurned());
        workout.setDifficulty(workoutDTO.getDifficulty());
        workout.setScheduledDate(workoutDTO.getScheduledDate());
        workout.setStatus(workoutDTO.getStatus());
        
        if (workoutDTO.getStatus().equals("completed")) {
            workout.setCompletedDate(LocalDateTime.now());
        }
        
        Workout updatedWorkout = workoutRepository.save(workout);
        return convertToDTO(updatedWorkout);
    }
    
    public WorkoutDTO getWorkoutById(Long workoutId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Error: Workout not found!"));
        return convertToDTO(workout);
    }
    
    public List<WorkoutDTO> getWorkoutsByUserId(Long userId) {
        List<Workout> workouts = workoutRepository.findByUserId(userId);
        return workouts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<WorkoutDTO> getWorkoutsByUserIdAndStatus(Long userId, String status) {
        List<Workout> workouts = workoutRepository.findByUserIdAndStatus(userId, status);
        return workouts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<WorkoutDTO> getUpcomingWorkouts(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        List<Workout> workouts = workoutRepository.findUpcomingWorkouts(userId, startDate, endDate);
        return workouts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<WorkoutDTO> getCompletedWorkouts(Long userId) {
        List<Workout> workouts = workoutRepository.findCompletedWorkouts(userId);
        return workouts.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public Integer getTotalCaloriesBurned(Long userId, LocalDateTime startDate, LocalDateTime endDate) {
        Integer totalCalories = workoutRepository.getTotalCaloriesBurned(userId, startDate, endDate);
        return totalCalories != null ? totalCalories : 0;
    }
    
    public void deleteWorkout(Long workoutId) {
        if (!workoutRepository.existsById(workoutId)) {
            throw new RuntimeException("Error: Workout not found!");
        }
        workoutRepository.deleteById(workoutId);
    }
    
    public WorkoutDTO completeWorkout(Long workoutId) {
        Workout workout = workoutRepository.findById(workoutId)
                .orElseThrow(() -> new RuntimeException("Error: Workout not found!"));
        
        workout.setStatus("completed");
        workout.setCompletedDate(LocalDateTime.now());
        
        Workout completedWorkout = workoutRepository.save(workout);
        return convertToDTO(completedWorkout);
    }
    
    private WorkoutDTO convertToDTO(Workout workout) {
        List<ExerciseDTO> exerciseDTOs = null;
        if (workout.getExercises() != null) {
            exerciseDTOs = workout.getExercises().stream()
                    .map(this::convertExerciseToDTO)
                    .collect(Collectors.toList());
        }
        
        return new WorkoutDTO(
            workout.getId(),
            workout.getName(),
            workout.getDescription(),
            workout.getType(),
            workout.getDuration(),
            workout.getCaloriesBurned(),
            workout.getDifficulty(),
            workout.getScheduledDate(),
            workout.getCompletedDate(),
            workout.getStatus(),
            workout.getUser().getId(),
            exerciseDTOs
        );
    }
    
    private ExerciseDTO convertExerciseToDTO(Exercise exercise) {
        return new ExerciseDTO(
            exercise.getId(),
            exercise.getName(),
            exercise.getDescription(),
            exercise.getMuscleGroup(),
            exercise.getEquipment(),
            exercise.getSets(),
            exercise.getReps(),
            exercise.getWeight(),
            exercise.getDuration(),
            exercise.getRestTime(),
            exercise.getWorkout().getId()
        );
    }
}

