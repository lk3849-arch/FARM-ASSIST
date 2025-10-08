package com.farmassist.dto;

import com.farmassist.model.Crop;
import java.time.LocalDate;

public class CropRecommendationResponse {
    
    private Long id;
    private Crop crop;
    private Double recommendationScore;
    private String reasoning;
    private Double climateCompatibility;
    private Double soilCompatibility;
    private Double marketPotential;
    private Double expectedYield;
    private Double expectedProfit;
    private LocalDate recommendedPlantingDate;
    private LocalDate expectedHarvestDate;
    private String riskAssessment;
    private String cultivationTips;

    // Default constructor
    public CropRecommendationResponse() {}
    
    // Constructor with all fields
    public CropRecommendationResponse(Long id, Crop crop, Double recommendationScore, String reasoning, 
                                    Double climateCompatibility, Double soilCompatibility, Double marketPotential, 
                                    Double expectedYield, Double expectedProfit, LocalDate recommendedPlantingDate, 
                                    LocalDate expectedHarvestDate, String riskAssessment, String cultivationTips) {
        this.id = id;
        this.crop = crop;
        this.recommendationScore = recommendationScore;
        this.reasoning = reasoning;
        this.climateCompatibility = climateCompatibility;
        this.soilCompatibility = soilCompatibility;
        this.marketPotential = marketPotential;
        this.expectedYield = expectedYield;
        this.expectedProfit = expectedProfit;
        this.recommendedPlantingDate = recommendedPlantingDate;
        this.expectedHarvestDate = expectedHarvestDate;
        this.riskAssessment = riskAssessment;
        this.cultivationTips = cultivationTips;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Crop getCrop() { return crop; }
    public void setCrop(Crop crop) { this.crop = crop; }
    
    public Double getRecommendationScore() { return recommendationScore; }
    public void setRecommendationScore(Double recommendationScore) { this.recommendationScore = recommendationScore; }
    
    public String getReasoning() { return reasoning; }
    public void setReasoning(String reasoning) { this.reasoning = reasoning; }
    
    public Double getClimateCompatibility() { return climateCompatibility; }
    public void setClimateCompatibility(Double climateCompatibility) { this.climateCompatibility = climateCompatibility; }
    
    public Double getSoilCompatibility() { return soilCompatibility; }
    public void setSoilCompatibility(Double soilCompatibility) { this.soilCompatibility = soilCompatibility; }
    
    public Double getMarketPotential() { return marketPotential; }
    public void setMarketPotential(Double marketPotential) { this.marketPotential = marketPotential; }
    
    public Double getExpectedYield() { return expectedYield; }
    public void setExpectedYield(Double expectedYield) { this.expectedYield = expectedYield; }
    
    public Double getExpectedProfit() { return expectedProfit; }
    public void setExpectedProfit(Double expectedProfit) { this.expectedProfit = expectedProfit; }
    
    public LocalDate getRecommendedPlantingDate() { return recommendedPlantingDate; }
    public void setRecommendedPlantingDate(LocalDate recommendedPlantingDate) { this.recommendedPlantingDate = recommendedPlantingDate; }
    
    public LocalDate getExpectedHarvestDate() { return expectedHarvestDate; }
    public void setExpectedHarvestDate(LocalDate expectedHarvestDate) { this.expectedHarvestDate = expectedHarvestDate; }
    
    public String getRiskAssessment() { return riskAssessment; }
    public void setRiskAssessment(String riskAssessment) { this.riskAssessment = riskAssessment; }
    
    public String getCultivationTips() { return cultivationTips; }
    public void setCultivationTips(String cultivationTips) { this.cultivationTips = cultivationTips; }
}
