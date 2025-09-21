package com.fittrack.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public class RecommendationDTO {
    
    private Long id;
    
    @NotBlank
    private String type;
    
    @NotBlank
    private String category;
    
    @NotBlank
    private String title;
    
    @NotBlank
    private String description;
    
    @NotNull
    private String priority;
    
    @NotNull
    private String status;
    
    @NotNull
    private LocalDateTime validFrom;
    
    private LocalDateTime validUntil;
    
    private Long userId;
    
    // Constructors
    public RecommendationDTO() {}
    
    public RecommendationDTO(Long id, String type, String category, String title, String description,
                            String priority, String status, LocalDateTime validFrom, LocalDateTime validUntil, Long userId) {
        this.id = id;
        this.type = type;
        this.category = category;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
        this.validFrom = validFrom;
        this.validUntil = validUntil;
        this.userId = userId;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    
    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getPriority() { return priority; }
    public void setPriority(String priority) { this.priority = priority; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    public LocalDateTime getValidFrom() { return validFrom; }
    public void setValidFrom(LocalDateTime validFrom) { this.validFrom = validFrom; }
    
    public LocalDateTime getValidUntil() { return validUntil; }
    public void setValidUntil(LocalDateTime validUntil) { this.validUntil = validUntil; }
    
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
}

