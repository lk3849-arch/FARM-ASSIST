package com.farmassist.controller;

import com.farmassist.dto.CropRecommendationRequest;
import com.farmassist.dto.CropRecommendationResponse;
import com.farmassist.service.CropRecommendationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/recommendations")
@CrossOrigin(origins = "*")
public class CropRecommendationController {
    
    @Autowired
    private CropRecommendationService cropRecommendationService;
    
    @PostMapping("/generate")
    public ResponseEntity<List<CropRecommendationResponse>> generateCropRecommendations(
            @Valid @RequestBody CropRecommendationRequest request) {
        try {
            List<CropRecommendationResponse> recommendations = 
                cropRecommendationService.generateCropRecommendations(request);
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/farmer/{farmerId}")
    public ResponseEntity<List<CropRecommendationResponse>> getFarmerRecommendations(
            @PathVariable Long farmerId) {
        try {
            List<CropRecommendationResponse> recommendations = 
                cropRecommendationService.getFarmerRecommendations(farmerId);
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @PostMapping("/quick")
    public ResponseEntity<List<CropRecommendationResponse>> getQuickRecommendations(
            @RequestParam String location,
            @RequestParam String season,
            @RequestParam(required = false) String soilType,
            @RequestParam(required = false) Double temperature,
            @RequestParam(required = false) Double humidity,
            @RequestParam(required = false) Double rainfall) {
        try {
            CropRecommendationRequest request = new CropRecommendationRequest();
            request.setFarmerId(0L); // Anonymous request
            request.setLocation(location);
            request.setSeason(com.farmassist.model.ClimateData.Season.valueOf(season.toUpperCase()));
            request.setSoilType(soilType);
            request.setCurrentTemperature(temperature);
            request.setCurrentHumidity(humidity);
            request.setCurrentRainfall(rainfall);
            
            List<CropRecommendationResponse> recommendations = 
                cropRecommendationService.generateCropRecommendations(request);
            return ResponseEntity.ok(recommendations);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
}
