package com.farmassist.repository;

import com.farmassist.model.SoilAnalysis;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

@Repository
public interface SoilAnalysisRepository extends JpaRepository<SoilAnalysis, Long> {
    
    List<SoilAnalysis> findByFarmerId(Long farmerId);
    
    List<SoilAnalysis> findByLocation(String location);
    
    Optional<SoilAnalysis> findTopByFarmerIdOrderByAnalyzedDateDesc(Long farmerId);
    
    List<SoilAnalysis> findBySoilType(String soilType);
    
    @Query("SELECT s FROM SoilAnalysis s WHERE s.phLevel BETWEEN :minPh AND :maxPh")
    List<SoilAnalysis> findByPhRange(@Param("minPh") Double minPh, @Param("maxPh") Double maxPh);
    
    @Query("SELECT AVG(s.fertilityScore) FROM SoilAnalysis s WHERE s.location = :location")
    Double getAverageFertilityScoreByLocation(@Param("location") String location);
    
    @Query("SELECT s FROM SoilAnalysis s WHERE s.fertilityScore >= :minScore ORDER BY s.fertilityScore DESC")
    List<SoilAnalysis> findByMinimumFertilityScore(@Param("minScore") Double minScore);
}
