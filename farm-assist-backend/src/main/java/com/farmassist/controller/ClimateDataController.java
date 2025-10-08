package com.farmassist.controller;

import com.farmassist.model.ClimateData;
import com.farmassist.dto.ClimateDataRequest;
import com.farmassist.service.ClimateDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/climate")
@CrossOrigin(origins = "*")
public class ClimateDataController {
    
    @Autowired
    private ClimateDataService climateDataService;
    
    @PostMapping("/data")
    public ResponseEntity<ClimateData> createClimateData(@Valid @RequestBody ClimateDataRequest request) {
        try {
            ClimateData savedData = climateDataService.saveClimateData(request);
            return ResponseEntity.ok(savedData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/data")
    public ResponseEntity<List<ClimateData>> getAllClimateData() {
        List<ClimateData> data = climateDataService.getAllClimateData();
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/data/{id}")
    public ResponseEntity<ClimateData> getClimateDataById(@PathVariable Long id) {
        Optional<ClimateData> data = climateDataService.getClimateDataById(id);
        return data.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/data/location/{location}")
    public ResponseEntity<List<ClimateData>> getClimateDataByLocation(@PathVariable String location) {
        List<ClimateData> data = climateDataService.getClimateDataByLocation(location);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/data/location/{location}/season/{season}")
    public ResponseEntity<List<ClimateData>> getClimateDataByLocationAndSeason(
            @PathVariable String location, 
            @PathVariable ClimateData.Season season) {
        List<ClimateData> data = climateDataService.getClimateDataByLocationAndSeason(location, season);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/data/location/{location}/year/{year}")
    public ResponseEntity<List<ClimateData>> getHistoricalData(
            @PathVariable String location, 
            @PathVariable Integer year) {
        List<ClimateData> data = climateDataService.getHistoricalData(location, year);
        return ResponseEntity.ok(data);
    }
    
    @GetMapping("/current/{location}")
    public ResponseEntity<ClimateData> getCurrentWeatherData(@PathVariable String location) {
        try {
            ClimateData currentData = climateDataService.getCurrentWeatherData(location);
            return ResponseEntity.ok(currentData);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/averages/{location}/{season}/temperature")
    public ResponseEntity<Double> getAverageTemperature(
            @PathVariable String location, 
            @PathVariable ClimateData.Season season) {
        Double avgTemp = climateDataService.getAverageTemperature(location, season);
        return avgTemp != null ? ResponseEntity.ok(avgTemp) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/averages/{location}/{season}/rainfall")
    public ResponseEntity<Double> getAverageRainfall(
            @PathVariable String location, 
            @PathVariable ClimateData.Season season) {
        Double avgRainfall = climateDataService.getAverageRainfall(location, season);
        return avgRainfall != null ? ResponseEntity.ok(avgRainfall) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/averages/{location}/{season}/humidity")
    public ResponseEntity<Double> getAverageHumidity(
            @PathVariable String location, 
            @PathVariable ClimateData.Season season) {
        Double avgHumidity = climateDataService.getAverageHumidity(location, season);
        return avgHumidity != null ? ResponseEntity.ok(avgHumidity) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/data/location/{location}/daterange")
    public ResponseEntity<List<ClimateData>> getClimateDataByDateRange(
            @PathVariable String location,
            @RequestParam String startDate,
            @RequestParam String endDate) {
        try {
            LocalDateTime start = LocalDateTime.parse(startDate);
            LocalDateTime end = LocalDateTime.parse(endDate);
            List<ClimateData> data = climateDataService.getClimateDataByDateRange(location, start, end);
            return ResponseEntity.ok(data);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PutMapping("/data/{id}")
    public ResponseEntity<ClimateData> updateClimateData(
            @PathVariable Long id, 
            @Valid @RequestBody ClimateDataRequest request) {
        try {
            ClimateData updatedData = climateDataService.updateClimateData(id, request);
            return ResponseEntity.ok(updatedData);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/data/{id}")
    public ResponseEntity<Void> deleteClimateData(@PathVariable Long id) {
        try {
            climateDataService.deleteClimateData(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
