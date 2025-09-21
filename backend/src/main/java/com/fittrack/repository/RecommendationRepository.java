package com.fittrack.repository;

import com.fittrack.entity.Recommendation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface RecommendationRepository extends JpaRepository<Recommendation, Long> {
    
    List<Recommendation> findByUserId(Long userId);
    
    List<Recommendation> findByUserIdAndStatus(Long userId, String status);
    
    List<Recommendation> findByUserIdAndType(Long userId, String type);
    
    List<Recommendation> findByUserIdAndPriority(Long userId, String priority);
    
    @Query("SELECT r FROM Recommendation r WHERE r.user.id = :userId AND r.status = 'active' AND (r.validUntil IS NULL OR r.validUntil >= :currentDate) ORDER BY r.priority DESC, r.createdAt DESC")
    List<Recommendation> findActiveRecommendations(@Param("userId") Long userId, @Param("currentDate") LocalDateTime currentDate);
    
    @Query("SELECT r FROM Recommendation r WHERE r.user.id = :userId AND r.type = :type AND r.status = 'active' AND (r.validUntil IS NULL OR r.validUntil >= :currentDate) ORDER BY r.priority DESC, r.createdAt DESC")
    List<Recommendation> findActiveRecommendationsByType(@Param("userId") Long userId, @Param("type") String type, @Param("currentDate") LocalDateTime currentDate);
}

