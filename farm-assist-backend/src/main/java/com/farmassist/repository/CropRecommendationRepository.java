package com.farmassist.repository;

import com.farmassist.model.CropRecommendation;
import com.farmassist.model.ClimateData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CropRecommendationRepository extends JpaRepository<CropRecommendation, Long> {
    
    List<CropRecommendation> findByFarmerId(Long farmerId);
    
    List<CropRecommendation> findByFarmerIdAndSeason(Long farmerId, ClimateData.Season season);
    
    List<CropRecommendation> findByFarmerIdAndYear(Long farmerId, Integer year);
    
    @Query("SELECT cr FROM CropRecommendation cr WHERE cr.farmerId = :farmerId ORDER BY cr.recommendationScore DESC")
    List<CropRecommendation> findByFarmerIdOrderByScoreDesc(@Param("farmerId") Long farmerId);
    
    @Query("SELECT cr FROM CropRecommendation cr WHERE cr.farmerId = :farmerId AND cr.season = :season ORDER BY cr.recommendationScore DESC")
    List<CropRecommendation> findTopRecommendationsForSeason(
        @Param("farmerId") Long farmerId, 
        @Param("season") ClimateData.Season season
    );
    
    List<CropRecommendation> findByRecommendationScoreGreaterThan(Double score);
}
