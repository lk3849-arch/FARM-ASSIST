package com.farmassist.controller;

import com.farmassist.model.SoilAnalysis;
import com.farmassist.dto.SoilAnalysisRequest;
import com.farmassist.service.SoilAnalysisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/soil")
@CrossOrigin(origins = "*")
public class SoilAnalysisController {
    
    @Autowired
    private SoilAnalysisService soilAnalysisService;
    
    @PostMapping("/analysis")
    public ResponseEntity<SoilAnalysis> createSoilAnalysis(@Valid @RequestBody SoilAnalysisRequest request) {
        try {
            SoilAnalysis analysis = soilAnalysisService.createSoilAnalysis(request);
            return ResponseEntity.ok(analysis);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping("/analysis")
    public ResponseEntity<List<SoilAnalysis>> getAllSoilAnalyses() {
        List<SoilAnalysis> analyses = soilAnalysisService.getAllSoilAnalyses();
        return ResponseEntity.ok(analyses);
    }
    
    @GetMapping("/analysis/{id}")
    public ResponseEntity<SoilAnalysis> getSoilAnalysisById(@PathVariable Long id) {
        Optional<SoilAnalysis> analysis = soilAnalysisService.getSoilAnalysisById(id);
        return analysis.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/analysis/farmer/{farmerId}")
    public ResponseEntity<List<SoilAnalysis>> getSoilAnalysesByFarmerId(@PathVariable Long farmerId) {
        List<SoilAnalysis> analyses = soilAnalysisService.getSoilAnalysesByFarmerId(farmerId);
        return ResponseEntity.ok(analyses);
    }
    
    @GetMapping("/analysis/farmer/{farmerId}/latest")
    public ResponseEntity<SoilAnalysis> getLatestSoilAnalysis(@PathVariable Long farmerId) {
        Optional<SoilAnalysis> analysis = soilAnalysisService.getLatestSoilAnalysis(farmerId);
        return analysis.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/analysis/location/{location}")
    public ResponseEntity<List<SoilAnalysis>> getSoilAnalysesByLocation(@PathVariable String location) {
        List<SoilAnalysis> analyses = soilAnalysisService.getSoilAnalysesByLocation(location);
        return ResponseEntity.ok(analyses);
    }
    
    @GetMapping("/analysis/soil-type/{soilType}")
    public ResponseEntity<List<SoilAnalysis>> getSoilAnalysesBySoilType(@PathVariable String soilType) {
        List<SoilAnalysis> analyses = soilAnalysisService.getSoilAnalysesBySoilType(soilType);
        return ResponseEntity.ok(analyses);
    }
    
    @GetMapping("/analysis/location/{location}/average-fertility")
    public ResponseEntity<Double> getAverageFertilityScoreByLocation(@PathVariable String location) {
        Double averageScore = soilAnalysisService.getAverageFertilityScoreByLocation(location);
        return averageScore != null ? ResponseEntity.ok(averageScore) : ResponseEntity.notFound().build();
    }
    
    @GetMapping("/analysis/high-fertility")
    public ResponseEntity<List<SoilAnalysis>> getHighFertilitySoils(@RequestParam(defaultValue = "70.0") double minScore) {
        List<SoilAnalysis> analyses = soilAnalysisService.getHighFertilitySoils(minScore);
        return ResponseEntity.ok(analyses);
    }
    
    @PutMapping("/analysis/{id}")
    public ResponseEntity<SoilAnalysis> updateSoilAnalysis(
            @PathVariable Long id, 
            @Valid @RequestBody SoilAnalysisRequest request) {
        try {
            SoilAnalysis updatedAnalysis = soilAnalysisService.updateSoilAnalysis(id, request);
            return ResponseEntity.ok(updatedAnalysis);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @DeleteMapping("/analysis/{id}")
    public ResponseEntity<Void> deleteSoilAnalysis(@PathVariable Long id) {
        try {
            soilAnalysisService.deleteSoilAnalysis(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
