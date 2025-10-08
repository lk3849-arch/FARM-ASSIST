package com.farmassist.repository;

import com.farmassist.model.Crop;
import com.farmassist.model.ClimateData;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CropRepository extends JpaRepository<Crop, Long> {
    
    List<Crop> findBySuitableSeasonsContaining(ClimateData.Season season);
    
    List<Crop> findBySuitableSoilTypesContaining(String soilType);
    
    @Query("SELECT c FROM Crop c WHERE :soilType MEMBER OF c.suitableSoilTypes AND :season MEMBER OF c.suitableSeasons")
    List<Crop> findBySoilTypeAndSeason(@Param("soilType") String soilType, @Param("season") ClimateData.Season season);
    
    @Query("SELECT c FROM Crop c WHERE c.minTemperature <= :temperature AND c.maxTemperature >= :temperature")
    List<Crop> findByTemperatureRange(@Param("temperature") Double temperature);
    
    @Query("SELECT c FROM Crop c WHERE c.minHumidity <= :humidity AND c.maxHumidity >= :humidity")
    List<Crop> findByHumidityRange(@Param("humidity") Double humidity);
    
    @Query("SELECT c FROM Crop c WHERE c.minRainfall <= :rainfall AND c.maxRainfall >= :rainfall")
    List<Crop> findByRainfallRange(@Param("rainfall") Double rainfall);
    
    @Query("SELECT c FROM Crop c WHERE " +
           "c.minTemperature <= :temperature AND c.maxTemperature >= :temperature AND " +
           "c.minHumidity <= :humidity AND c.maxHumidity >= :humidity AND " +
           "c.minRainfall <= :rainfall AND c.maxRainfall >= :rainfall AND " +
           ":soilType MEMBER OF c.suitableSoilTypes AND " +
           ":season MEMBER OF c.suitableSeasons")
    List<Crop> findSuitableCrops(
        @Param("temperature") Double temperature,
        @Param("humidity") Double humidity,
        @Param("rainfall") Double rainfall,
        @Param("soilType") String soilType,
        @Param("season") ClimateData.Season season
    );
    
    List<Crop> findByPlantingStartMonthLessThanEqualAndPlantingEndMonthGreaterThanEqual(Integer month1, Integer month2);
}
