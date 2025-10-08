package com.farmassist.service;

import com.farmassist.model.*;
import com.farmassist.dto.*;
import com.farmassist.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CropRecommendationService {
    
    @Autowired
    private CropRepository cropRepository;
    
    @Autowired
    private ClimateDataRepository climateDataRepository;
    
    @Autowired
    private SoilAnalysisRepository soilAnalysisRepository;
    
    @Autowired
    private CropRecommendationRepository cropRecommendationRepository;
    
    @Autowired
    private FarmerRepository farmerRepository;
    
    public List<CropRecommendationResponse> generateCropRecommendations(CropRecommendationRequest request) {
        List<CropRecommendationResponse> recommendations = new ArrayList<>();
        
        // Get farmer's latest soil analysis
        Optional<SoilAnalysis> latestSoilAnalysis = soilAnalysisRepository
                .findTopByFarmerIdOrderByAnalyzedDateDesc(request.getFarmerId());
        
        String soilType = request.getSoilType();
        if (soilType == null && latestSoilAnalysis.isPresent()) {
            soilType = latestSoilAnalysis.get().getSoilType();
        }
        
        // Get historical climate data for the location and season
        List<ClimateData> historicalData = climateDataRepository
                .findByLocationAndSeason(request.getLocation(), request.getSeason());
        
        // Calculate average climate conditions
        double avgTemperature = calculateAverageTemperature(historicalData, request.getCurrentTemperature());
        double avgHumidity = calculateAverageHumidity(historicalData, request.getCurrentHumidity());
        double avgRainfall = calculateAverageRainfall(historicalData, request.getCurrentRainfall());
        
        // Find suitable crops based on climate and soil
        List<Crop> suitableCrops = findSuitableCrops(avgTemperature, avgHumidity, avgRainfall, 
                                                     soilType, request.getSeason());
        
        // Generate recommendations for each suitable crop
        for (Crop crop : suitableCrops) {
            CropRecommendationResponse recommendation = generateCropRecommendation(
                    crop, request, latestSoilAnalysis.orElse(null), 
                    avgTemperature, avgHumidity, avgRainfall);
            recommendations.add(recommendation);
            
            // Save recommendation to database
            saveCropRecommendation(request.getFarmerId(), crop, recommendation);
        }
        
        // Sort by recommendation score (highest first)
        recommendations.sort((r1, r2) -> Double.compare(r2.getRecommendationScore(), r1.getRecommendationScore()));
        
        return recommendations;
    }
    
    private List<Crop> findSuitableCrops(double temperature, double humidity, double rainfall, 
                                       String soilType, ClimateData.Season season) {
        if (soilType != null) {
            return cropRepository.findSuitableCrops(temperature, humidity, rainfall, soilType, season);
        } else {
            // If no soil type available, find crops based on climate only
            List<Crop> tempSuitable = cropRepository.findByTemperatureRange(temperature);
            List<Crop> humiditySuitable = cropRepository.findByHumidityRange(humidity);
            List<Crop> rainfallSuitable = cropRepository.findByRainfallRange(rainfall);
            List<Crop> seasonSuitable = cropRepository.findBySuitableSeasonsContaining(season);
            
            // Find intersection of all suitable crops
            return tempSuitable.stream()
                    .filter(humiditySuitable::contains)
                    .filter(rainfallSuitable::contains)
                    .filter(seasonSuitable::contains)
                    .collect(Collectors.toList());
        }
    }
    
    private CropRecommendationResponse generateCropRecommendation(Crop crop, CropRecommendationRequest request,
                                                                SoilAnalysis soilAnalysis, double avgTemp, 
                                                                double avgHumidity, double avgRainfall) {
        CropRecommendationResponse response = new CropRecommendationResponse();
        response.setCrop(crop);
        
        // Calculate compatibility scores
        double climateCompatibility = calculateClimateCompatibility(crop, avgTemp, avgHumidity, avgRainfall);
        double soilCompatibility = calculateSoilCompatibility(crop, soilAnalysis);
        double marketPotential = calculateMarketPotential(crop);
        
        // Calculate overall recommendation score
        double recommendationScore = (climateCompatibility * 0.4) + (soilCompatibility * 0.3) + (marketPotential * 0.3);
        
        response.setRecommendationScore(recommendationScore);
        response.setClimateCompatibility(climateCompatibility);
        response.setSoilCompatibility(soilCompatibility);
        response.setMarketPotential(marketPotential);
        
        // Calculate expected yield and profit
        double expectedYield = calculateExpectedYield(crop, climateCompatibility, soilCompatibility);
        double expectedProfit = expectedYield * crop.getMarketPrice();
        
        response.setExpectedYield(expectedYield);
        response.setExpectedProfit(expectedProfit);
        
        // Set planting and harvest dates
        LocalDate recommendedPlantingDate = calculateRecommendedPlantingDate(crop, request.getSeason());
        LocalDate expectedHarvestDate = recommendedPlantingDate.plusDays(crop.getGrowthDurationDays());
        
        response.setRecommendedPlantingDate(recommendedPlantingDate);
        response.setExpectedHarvestDate(expectedHarvestDate);
        
        // Generate reasoning and tips
        response.setReasoning(generateReasoning(crop, climateCompatibility, soilCompatibility, marketPotential));
        response.setRiskAssessment(generateRiskAssessment(crop, climateCompatibility, soilCompatibility));
        response.setCultivationTips(crop.getCultivationTips());
        
        return response;
    }
    
    private double calculateClimateCompatibility(Crop crop, double temperature, double humidity, double rainfall) {
        double tempScore = 0;
        double humidityScore = 0;
        double rainfallScore = 0;
        
        // Temperature compatibility
        if (temperature >= crop.getMinTemperature() && temperature <= crop.getMaxTemperature()) {
            double tempRange = crop.getMaxTemperature() - crop.getMinTemperature();
            double optimalTemp = crop.getMinTemperature() + (tempRange / 2);
            tempScore = 100 - (Math.abs(temperature - optimalTemp) / tempRange * 100);
        }
        
        // Humidity compatibility
        if (humidity >= crop.getMinHumidity() && humidity <= crop.getMaxHumidity()) {
            double humidityRange = crop.getMaxHumidity() - crop.getMinHumidity();
            double optimalHumidity = crop.getMinHumidity() + (humidityRange / 2);
            humidityScore = 100 - (Math.abs(humidity - optimalHumidity) / humidityRange * 100);
        }
        
        // Rainfall compatibility
        if (rainfall >= crop.getMinRainfall() && rainfall <= crop.getMaxRainfall()) {
            double rainfallRange = crop.getMaxRainfall() - crop.getMinRainfall();
            double optimalRainfall = crop.getMinRainfall() + (rainfallRange / 2);
            rainfallScore = 100 - (Math.abs(rainfall - optimalRainfall) / rainfallRange * 100);
        }
        
        return (tempScore + humidityScore + rainfallScore) / 3;
    }
    
    private double calculateSoilCompatibility(Crop crop, SoilAnalysis soilAnalysis) {
        if (soilAnalysis == null) {
            return 70.0; // Default score if no soil analysis available
        }
        
        double score = 0;
        int factors = 0;
        
        // Soil type compatibility
        if (crop.getSuitableSoilTypes().contains(soilAnalysis.getSoilType())) {
            score += 100;
        } else {
            score += 40; // Partial compatibility
        }
        factors++;
        
        // Fertility score
        if (soilAnalysis.getFertilityScore() != null) {
            score += soilAnalysis.getFertilityScore();
            factors++;
        }
        
        return factors > 0 ? score / factors : 70.0;
    }
    
    private double calculateMarketPotential(Crop crop) {
        // Simple market potential calculation based on crop price
        // In a real application, this would consider market trends, demand, etc.
        if (crop.getMarketPrice() != null) {
            if (crop.getMarketPrice() > 100) return 90.0;
            if (crop.getMarketPrice() > 50) return 75.0;
            if (crop.getMarketPrice() > 20) return 60.0;
            return 45.0;
        }
        return 50.0; // Default score
    }
    
    private double calculateExpectedYield(Crop crop, double climateCompatibility, double soilCompatibility) {
        double baseYield = crop.getYieldPerHectare();
        double adjustmentFactor = ((climateCompatibility + soilCompatibility) / 2) / 100;
        return baseYield * adjustmentFactor;
    }
    
    private LocalDate calculateRecommendedPlantingDate(Crop crop, ClimateData.Season season) {
        LocalDate now = LocalDate.now();
        int currentMonth = now.getMonthValue();
        
        if (crop.getPlantingStartMonth() != null && crop.getPlantingEndMonth() != null) {
            if (currentMonth >= crop.getPlantingStartMonth() && currentMonth <= crop.getPlantingEndMonth()) {
                return now.plusDays(7); // Plant next week if within planting season
            } else {
                // Calculate next planting season
                int year = now.getYear();
                if (currentMonth > crop.getPlantingEndMonth()) {
                    year++;
                }
                return LocalDate.of(year, crop.getPlantingStartMonth(), 1);
            }
        }
        
        return now.plusDays(14); // Default to 2 weeks from now
    }
    
    private String generateReasoning(Crop crop, double climateCompatibility, double soilCompatibility, double marketPotential) {
        StringBuilder reasoning = new StringBuilder();
        reasoning.append("This crop is recommended based on: ");
        
        if (climateCompatibility > 70) {
            reasoning.append("excellent climate compatibility (").append(String.format("%.1f", climateCompatibility)).append("%), ");
        } else if (climateCompatibility > 50) {
            reasoning.append("good climate compatibility (").append(String.format("%.1f", climateCompatibility)).append("%), ");
        }
        
        if (soilCompatibility > 70) {
            reasoning.append("high soil compatibility (").append(String.format("%.1f", soilCompatibility)).append("%), ");
        } else if (soilCompatibility > 50) {
            reasoning.append("adequate soil compatibility (").append(String.format("%.1f", soilCompatibility)).append("%), ");
        }
        
        if (marketPotential > 70) {
            reasoning.append("strong market potential (").append(String.format("%.1f", marketPotential)).append("%)");
        } else if (marketPotential > 50) {
            reasoning.append("moderate market potential (").append(String.format("%.1f", marketPotential)).append("%)");
        }
        
        return reasoning.toString();
    }
    
    private String generateRiskAssessment(Crop crop, double climateCompatibility, double soilCompatibility) {
        if (climateCompatibility > 80 && soilCompatibility > 80) {
            return "LOW RISK - Excellent growing conditions";
        } else if (climateCompatibility > 60 && soilCompatibility > 60) {
            return "MEDIUM RISK - Good growing conditions with some challenges";
        } else {
            return "HIGH RISK - Challenging growing conditions, consider alternatives";
        }
    }
    
    private void saveCropRecommendation(Long farmerId, Crop crop, CropRecommendationResponse response) {
        CropRecommendation recommendation = new CropRecommendation();
        recommendation.setFarmerId(farmerId);
        recommendation.setCrop(crop);
        recommendation.setRecommendationScore(response.getRecommendationScore());
        recommendation.setRecommendedDate(LocalDateTime.now());
        recommendation.setSeason(ClimateData.Season.valueOf(LocalDate.now().getMonthValue() % 12 / 3 + 1 + ""));
        recommendation.setYear(LocalDate.now().getYear());
        recommendation.setReasoning(response.getReasoning());
        recommendation.setClimateCompatibility(response.getClimateCompatibility());
        recommendation.setSoilCompatibility(response.getSoilCompatibility());
        recommendation.setMarketPotential(response.getMarketPotential());
        recommendation.setExpectedYield(response.getExpectedYield());
        recommendation.setExpectedProfit(response.getExpectedProfit());
        
        cropRecommendationRepository.save(recommendation);
    }
    
    private double calculateAverageTemperature(List<ClimateData> historicalData, Double currentTemp) {
        if (currentTemp != null) return currentTemp;
        return historicalData.stream().mapToDouble(ClimateData::getTemperature).average().orElse(25.0);
    }
    
    private double calculateAverageHumidity(List<ClimateData> historicalData, Double currentHumidity) {
        if (currentHumidity != null) return currentHumidity;
        return historicalData.stream().mapToDouble(ClimateData::getHumidity).average().orElse(70.0);
    }
    
    private double calculateAverageRainfall(List<ClimateData> historicalData, Double currentRainfall) {
        if (currentRainfall != null) return currentRainfall;
        return historicalData.stream().mapToDouble(ClimateData::getRainfall).average().orElse(100.0);
    }
    
    public List<CropRecommendationResponse> getFarmerRecommendations(Long farmerId) {
        List<CropRecommendation> recommendations = cropRecommendationRepository
                .findByFarmerIdOrderByScoreDesc(farmerId);
        
        return recommendations.stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }
    
    private CropRecommendationResponse convertToResponse(CropRecommendation recommendation) {
        CropRecommendationResponse response = new CropRecommendationResponse();
        response.setId(recommendation.getId());
        response.setCrop(recommendation.getCrop());
        response.setRecommendationScore(recommendation.getRecommendationScore());
        response.setReasoning(recommendation.getReasoning());
        response.setClimateCompatibility(recommendation.getClimateCompatibility());
        response.setSoilCompatibility(recommendation.getSoilCompatibility());
        response.setMarketPotential(recommendation.getMarketPotential());
        response.setExpectedYield(recommendation.getExpectedYield());
        response.setExpectedProfit(recommendation.getExpectedProfit());
        
        // Calculate dates based on crop information
        Crop crop = recommendation.getCrop();
        LocalDate plantingDate = calculateRecommendedPlantingDate(crop, recommendation.getSeason());
        response.setRecommendedPlantingDate(plantingDate);
        response.setExpectedHarvestDate(plantingDate.plusDays(crop.getGrowthDurationDays()));
        response.setRiskAssessment(generateRiskAssessment(crop, 
                recommendation.getClimateCompatibility(), 
                recommendation.getSoilCompatibility()));
        response.setCultivationTips(crop.getCultivationTips());
        
        return response;
    }
}
