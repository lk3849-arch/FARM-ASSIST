package com.farmassist.service;

import com.farmassist.model.ClimateData;
import com.farmassist.dto.ClimateDataRequest;
import com.farmassist.repository.ClimateDataRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ClimateDataService {
    
    @Autowired
    private ClimateDataRepository climateDataRepository;
    
    @Autowired
    private WeatherApiService weatherApiService;
    
    public ClimateData saveClimateData(ClimateDataRequest request) {
        ClimateData climateData = new ClimateData();
        climateData.setLocation(request.getLocation());
        climateData.setTemperature(request.getTemperature());
        climateData.setHumidity(request.getHumidity());
        climateData.setRainfall(request.getRainfall());
        climateData.setWindSpeed(request.getWindSpeed());
        climateData.setSoilMoisture(request.getSoilMoisture());
        climateData.setSeason(request.getSeason());
        climateData.setRecordedDate(LocalDateTime.now());
        climateData.setYear(LocalDateTime.now().getYear());
        climateData.setMonth(LocalDateTime.now().getMonthValue());
        
        return climateDataRepository.save(climateData);
    }
    
    public List<ClimateData> getClimateDataByLocation(String location) {
        return climateDataRepository.findTop10ByLocationOrderByRecordedDateDesc(location);
    }
    
    public List<ClimateData> getClimateDataByLocationAndSeason(String location, ClimateData.Season season) {
        return climateDataRepository.findByLocationAndSeason(location, season);
    }
    
    public List<ClimateData> getHistoricalData(String location, Integer year) {
        return climateDataRepository.findByLocationAndYear(location, year);
    }
    
    public ClimateData getCurrentWeatherData(String location) {
        // This would integrate with external weather API
        return weatherApiService.getCurrentWeatherData(location);
    }
    
    public Double getAverageTemperature(String location, ClimateData.Season season) {
        return climateDataRepository.getAverageTemperatureBySeason(location, season);
    }
    
    public Double getAverageRainfall(String location, ClimateData.Season season) {
        return climateDataRepository.getAverageRainfallBySeason(location, season);
    }
    
    public Double getAverageHumidity(String location, ClimateData.Season season) {
        return climateDataRepository.getAverageHumidityBySeason(location, season);
    }
    
    public List<ClimateData> getClimateDataByDateRange(String location, LocalDateTime startDate, LocalDateTime endDate) {
        return climateDataRepository.findByLocationAndDateRange(location, startDate, endDate);
    }
    
    public Optional<ClimateData> getClimateDataById(Long id) {
        return climateDataRepository.findById(id);
    }
    
    public void deleteClimateData(Long id) {
        climateDataRepository.deleteById(id);
    }
    
    public List<ClimateData> getAllClimateData() {
        return climateDataRepository.findAll();
    }
    
    public ClimateData updateClimateData(Long id, ClimateDataRequest request) {
        Optional<ClimateData> existing = climateDataRepository.findById(id);
        if (existing.isPresent()) {
            ClimateData climateData = existing.get();
            climateData.setLocation(request.getLocation());
            climateData.setTemperature(request.getTemperature());
            climateData.setHumidity(request.getHumidity());
            climateData.setRainfall(request.getRainfall());
            climateData.setWindSpeed(request.getWindSpeed());
            climateData.setSoilMoisture(request.getSoilMoisture());
            climateData.setSeason(request.getSeason());
            return climateDataRepository.save(climateData);
        }
        throw new RuntimeException("Climate data not found with id: " + id);
    }
}
