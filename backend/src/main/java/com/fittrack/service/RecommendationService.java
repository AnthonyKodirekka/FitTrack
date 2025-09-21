package com.fittrack.service;

import com.fittrack.dto.RecommendationDTO;
import com.fittrack.entity.Recommendation;
import com.fittrack.entity.User;
import com.fittrack.repository.RecommendationRepository;
import com.fittrack.repository.UserRepository;
import com.fittrack.repository.WorkoutRepository;
import com.fittrack.repository.MealRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class RecommendationService {
    
    @Autowired
    private RecommendationRepository recommendationRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    @Autowired
    private WorkoutRepository workoutRepository;
    
    @Autowired
    private MealRepository mealRepository;
    
    public List<RecommendationDTO> generateRecommendations(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Error: User not found!"));
        
        List<RecommendationDTO> recommendations = new ArrayList<>();
        
        // Generate workout recommendations based on user profile
        recommendations.addAll(generateWorkoutRecommendations(user));
        
        // Generate nutrition recommendations based on user profile
        recommendations.addAll(generateNutritionRecommendations(user));
        
        // Generate general fitness recommendations
        recommendations.addAll(generateGeneralRecommendations(user));
        
        return recommendations;
    }
    
    private List<RecommendationDTO> generateWorkoutRecommendations(User user) {
        List<RecommendationDTO> recommendations = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneWeekFromNow = now.plusWeeks(1);
        
        // Check recent workout activity
        LocalDateTime oneWeekAgo = now.minusWeeks(1);
        List<Object> recentWorkouts = workoutRepository.findByUserIdAndScheduledDateBetween(
            user.getId(), oneWeekAgo, now);
        
        if (recentWorkouts.isEmpty()) {
            // No recent workouts - recommend starting
            recommendations.add(createRecommendation(
                "workout", "motivation", "Start Your Fitness Journey",
                "You haven't worked out recently. Start with a simple 20-minute cardio session to build momentum!",
                "high", "active", now, oneWeekFromNow, user.getId()
            ));
        } else if (recentWorkouts.size() < 3) {
            // Low workout frequency - recommend more consistency
            recommendations.add(createRecommendation(
                "workout", "consistency", "Increase Workout Frequency",
                "Try to work out at least 3 times per week for better results. Consistency is key!",
                "medium", "active", now, oneWeekFromNow, user.getId()
            ));
        }
        
        // Recommend workout types based on fitness goal
        switch (user.getFitnessGoal()) {
            case "weight_loss":
                recommendations.add(createRecommendation(
                    "workout", "cardio", "Focus on Cardio for Weight Loss",
                    "Include 30-45 minutes of cardio exercises like running, cycling, or HIIT workouts.",
                    "high", "active", now, oneWeekFromNow, user.getId()
                ));
                break;
            case "muscle_gain":
                recommendations.add(createRecommendation(
                    "workout", "strength", "Strength Training for Muscle Building",
                    "Focus on compound exercises like squats, deadlifts, and bench press with progressive overload.",
                    "high", "active", now, oneWeekFromNow, user.getId()
                ));
                break;
            case "weight_gain":
                recommendations.add(createRecommendation(
                    "workout", "strength", "Strength Training for Weight Gain",
                    "Combine strength training with adequate rest and nutrition for healthy weight gain.",
                    "high", "active", now, oneWeekFromNow, user.getId()
                ));
                break;
        }
        
        // Recommend based on activity level
        if ("sedentary".equals(user.getActivityLevel())) {
            recommendations.add(createRecommendation(
                "workout", "beginner", "Start with Low-Impact Exercises",
                "Begin with walking, swimming, or yoga to gradually increase your activity level.",
                "medium", "active", now, oneWeekFromNow, user.getId()
            ));
        }
        
        return recommendations;
    }
    
    private List<RecommendationDTO> generateNutritionRecommendations(User user) {
        List<RecommendationDTO> recommendations = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneWeekFromNow = now.plusWeeks(1);
        
        // Check recent meal activity
        LocalDateTime oneWeekAgo = now.minusWeeks(1);
        List<Object> recentMeals = mealRepository.findByUserIdAndConsumedAtBetween(
            user.getId(), oneWeekAgo, now);
        
        if (recentMeals.isEmpty()) {
            recommendations.add(createRecommendation(
                "nutrition", "tracking", "Start Tracking Your Meals",
                "Begin logging your meals to understand your eating patterns and make better food choices.",
                "high", "active", now, oneWeekFromNow, user.getId()
            ));
        }
        
        // Calculate BMI and recommend accordingly
        double heightInMeters = user.getHeight() / 100.0;
        double bmi = user.getWeight() / (heightInMeters * heightInMeters);
        
        if (bmi < 18.5) {
            recommendations.add(createRecommendation(
                "nutrition", "weight_gain", "Increase Caloric Intake",
                "Your BMI suggests you're underweight. Focus on nutrient-dense foods and increase portion sizes.",
                "high", "active", now, oneWeekFromNow, user.getId()
            ));
        } else if (bmi > 25) {
            recommendations.add(createRecommendation(
                "nutrition", "weight_loss", "Focus on Portion Control",
                "Consider reducing portion sizes and choosing whole, unprocessed foods for better weight management.",
                "high", "active", now, oneWeekFromNow, user.getId()
            ));
        }
        
        // Dietary preference recommendations
        switch (user.getDietaryPreference()) {
            case "vegetarian":
                recommendations.add(createRecommendation(
                    "nutrition", "protein", "Plant-Based Protein Sources",
                    "Include beans, lentils, quinoa, and nuts to ensure adequate protein intake.",
                    "medium", "active", now, oneWeekFromNow, user.getId()
                ));
                break;
            case "vegan":
                recommendations.add(createRecommendation(
                    "nutrition", "supplements", "Consider B12 Supplementation",
                    "As a vegan, consider supplementing with B12 and other nutrients that may be lacking.",
                    "medium", "active", now, oneWeekFromNow, user.getId()
                ));
                break;
        }
        
        return recommendations;
    }
    
    private List<RecommendationDTO> generateGeneralRecommendations(User user) {
        List<RecommendationDTO> recommendations = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        LocalDateTime oneWeekFromNow = now.plusWeeks(1);
        
        // Hydration reminder
        recommendations.add(createRecommendation(
            "general", "hydration", "Stay Hydrated",
            "Aim for 8-10 glasses of water per day. Proper hydration is essential for optimal performance.",
            "low", "active", now, oneWeekFromNow, user.getId()
        ));
        
        // Sleep recommendation
        recommendations.add(createRecommendation(
            "general", "recovery", "Prioritize Sleep",
            "Aim for 7-9 hours of quality sleep per night for optimal recovery and performance.",
            "medium", "active", now, oneWeekFromNow, user.getId()
        ));
        
        // Progress tracking
        recommendations.add(createRecommendation(
            "general", "tracking", "Track Your Progress",
            "Regularly monitor your progress with photos, measurements, and performance metrics.",
            "low", "active", now, oneWeekFromNow, user.getId()
        ));
        
        return recommendations;
    }
    
    private RecommendationDTO createRecommendation(String type, String category, String title,
                                                 String description, String priority, String status,
                                                 LocalDateTime validFrom, LocalDateTime validUntil, Long userId) {
        Recommendation recommendation = new Recommendation(
            type, category, title, description, priority, status, validFrom, validUntil, null
        );
        recommendation.setUser(userRepository.findById(userId).orElse(null));
        
        Recommendation savedRecommendation = recommendationRepository.save(recommendation);
        return convertToDTO(savedRecommendation);
    }
    
    public List<RecommendationDTO> getRecommendationsByUserId(Long userId) {
        List<Recommendation> recommendations = recommendationRepository.findByUserId(userId);
        return recommendations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<RecommendationDTO> getActiveRecommendations(Long userId) {
        List<Recommendation> recommendations = recommendationRepository.findActiveRecommendations(userId, LocalDateTime.now());
        return recommendations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public List<RecommendationDTO> getRecommendationsByType(Long userId, String type) {
        List<Recommendation> recommendations = recommendationRepository.findActiveRecommendationsByType(userId, type, LocalDateTime.now());
        return recommendations.stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }
    
    public RecommendationDTO updateRecommendationStatus(Long recommendationId, String status) {
        Recommendation recommendation = recommendationRepository.findById(recommendationId)
                .orElseThrow(() -> new RuntimeException("Error: Recommendation not found!"));
        
        recommendation.setStatus(status);
        Recommendation updatedRecommendation = recommendationRepository.save(recommendation);
        return convertToDTO(updatedRecommendation);
    }
    
    public void deleteRecommendation(Long recommendationId) {
        if (!recommendationRepository.existsById(recommendationId)) {
            throw new RuntimeException("Error: Recommendation not found!");
        }
        recommendationRepository.deleteById(recommendationId);
    }
    
    private RecommendationDTO convertToDTO(Recommendation recommendation) {
        return new RecommendationDTO(
            recommendation.getId(),
            recommendation.getType(),
            recommendation.getCategory(),
            recommendation.getTitle(),
            recommendation.getDescription(),
            recommendation.getPriority(),
            recommendation.getStatus(),
            recommendation.getValidFrom(),
            recommendation.getValidUntil(),
            recommendation.getUser().getId()
        );
    }
}

