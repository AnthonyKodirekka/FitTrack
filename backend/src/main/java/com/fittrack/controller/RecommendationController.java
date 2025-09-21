package com.fittrack.controller;

import com.fittrack.dto.RecommendationDTO;
import com.fittrack.security.UserPrincipal;
import com.fittrack.service.RecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/recommendations")
public class RecommendationController {
    
    @Autowired
    private RecommendationService recommendationService;
    
    @PostMapping("/generate")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> generateRecommendations(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<RecommendationDTO> recommendations = recommendationService.generateRecommendations(userPrincipal.getId());
            return ResponseEntity.ok(recommendations);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getUserRecommendations(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<RecommendationDTO> recommendations = recommendationService.getRecommendationsByUserId(userPrincipal.getId());
            return ResponseEntity.ok(recommendations);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/active")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getActiveRecommendations(Authentication authentication) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<RecommendationDTO> recommendations = recommendationService.getActiveRecommendations(userPrincipal.getId());
            return ResponseEntity.ok(recommendations);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @GetMapping("/type/{type}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> getRecommendationsByType(Authentication authentication, @PathVariable String type) {
        try {
            UserPrincipal userPrincipal = (UserPrincipal) authentication.getPrincipal();
            List<RecommendationDTO> recommendations = recommendationService.getRecommendationsByType(userPrincipal.getId(), type);
            return ResponseEntity.ok(recommendations);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @PutMapping("/{recommendationId}/status")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> updateRecommendationStatus(
            @PathVariable Long recommendationId, 
            @RequestBody Map<String, String> statusRequest) {
        try {
            String status = statusRequest.get("status");
            if (status == null || status.trim().isEmpty()) {
                Map<String, String> error = new HashMap<>();
                error.put("error", "Status is required");
                return ResponseEntity.badRequest().body(error);
            }
            
            RecommendationDTO updatedRecommendation = recommendationService.updateRecommendationStatus(recommendationId, status);
            return ResponseEntity.ok(updatedRecommendation);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
    
    @DeleteMapping("/{recommendationId}")
    @PreAuthorize("hasRole('USER')")
    public ResponseEntity<?> deleteRecommendation(@PathVariable Long recommendationId) {
        try {
            recommendationService.deleteRecommendation(recommendationId);
            Map<String, String> response = new HashMap<>();
            response.put("message", "Recommendation deleted successfully");
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            Map<String, String> error = new HashMap<>();
            error.put("error", e.getMessage());
            return ResponseEntity.badRequest().body(error);
        }
    }
}

