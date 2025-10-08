package com.farmassist.repository;

import com.farmassist.model.ClimateData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface ClimateDataRepository extends JpaRepository<ClimateData, Long> {
    
    List<ClimateData> findByLocationAndYearAndMonth(String location, Integer year, Integer month);
    
    List<ClimateData> findByLocationAndSeason(String location, ClimateData.Season season);
    
    List<ClimateData> findByLocationAndYear(String location, Integer year);
    
    @Query("SELECT c FROM ClimateData c WHERE c.location = :location AND c.recordedDate BETWEEN :startDate AND :endDate")
    List<ClimateData> findByLocationAndDateRange(
        @Param("location") String location,
        @Param("startDate") LocalDateTime startDate,
        @Param("endDate") LocalDateTime endDate
    );
    
    @Query("SELECT AVG(c.temperature) FROM ClimateData c WHERE c.location = :location AND c.season = :season")
    Double getAverageTemperatureBySeason(@Param("location") String location, @Param("season") ClimateData.Season season);
    
    @Query("SELECT AVG(c.rainfall) FROM ClimateData c WHERE c.location = :location AND c.season = :season")
    Double getAverageRainfallBySeason(@Param("location") String location, @Param("season") ClimateData.Season season);
    
    @Query("SELECT AVG(c.humidity) FROM ClimateData c WHERE c.location = :location AND c.season = :season")
    Double getAverageHumidityBySeason(@Param("location") String location, @Param("season") ClimateData.Season season);
    
    List<ClimateData> findTop10ByLocationOrderByRecordedDateDesc(String location);
}
