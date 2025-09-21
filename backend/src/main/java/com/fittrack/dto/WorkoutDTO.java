package com.fittrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;
import java.util.List;

public class WorkoutDTO {
    
    private Long id;
    
    @NotBlank
    private String name;
    
    private String description;
    
    @NotNull
    private String type;
    
    @NotNull
    private Integer duration;
    
    @NotNull
    private Integer caloriesBurned;
    
    @NotNull
    private String difficulty;
    
    @NotNull
    private LocalDateTime scheduledDate;
    
    private LocalDateTime completedDate;
    
    @NotNull
    private String status;
    
    private Long userId;
    
    private List<ExerciseDTO> exercises;
    
    // Constructors
    public WorkoutDTO() {}
    
    public WorkoutDTO(Long id, String name, String description, String type, Integer duration,
                     Integer caloriesBurned, String difficulty, LocalDateTime scheduledDate,
                     LocalDateTime completedDate, String status, Long userId, List<ExerciseDTO> exercises) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.type = type;
        this.duration = duration;
        this.caloriesBurned = caloriesBurned;
        this.difficulty = difficulty;
        this.scheduledDate = scheduledDate;
        this.completedDate = completedDate;
        this.status = status;
        this.userId = userId;
        this.exercises = exercises;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public Integer getDuration() { return duration; }
    public void setDuration(Integer duration) { this.duration = duration; }
    
    public Integer getCaloriesBurned() { return caloriesBurned; }
    public void setCaloriesBurned(Integer caloriesBurned) { this.caloriesBurned = caloriesBurned; }
    
    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
    
    public LocalDateTime getScheduledDate() { return scheduledDate; }
    public void setScheduledDate(LocalDateTime scheduledDate) { this.scheduledDate = scheduledDate; }
    
    public LocalDateTime getCompletedDate() { return completedDate; }
    public void setCompletedDate(LocalDateTime completedDate) { this.completedDate = completedDate; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    
    public List<ExerciseDTO> getExercises() { return exercises; }
    public void setExercises(List<ExerciseDTO> exercises) { this.exercises = exercises; }
}

