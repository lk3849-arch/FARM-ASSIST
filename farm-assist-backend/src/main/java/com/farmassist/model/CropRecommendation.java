package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "crop_recommendations")
public class CropRecommendation {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "farmer_id", nullable = false)
    private Long farmerId;
    
    @ManyToOne
    @JoinColumn(name = "crop_id", nullable = false)
    private Crop crop;
    
    @Column(name = "recommendation_score")
    private Double recommendationScore; // 0-100
    
    @Column(name = "recommended_date")
    private LocalDateTime recommendedDate;
    
    @Column(name = "season")
    @Enumerated(EnumType.STRING)
    private ClimateData.Season season;
    
    @Column(name = "recommendation_year")
    private Integer year;
    
    @Column(columnDefinition = "TEXT")
    private String reasoning;
    
    @Column(name = "climate_compatibility")
    private Double climateCompatibility;
    
    @Column(name = "soil_compatibility")
    private Double soilCompatibility;
    
    @Column(name = "market_potential")
    private Double marketPotential;
    
    @Column(name = "expected_yield")
    private Double expectedYield;
    
    @Column(name = "expected_profit")
    private Double expectedProfit;

    // Default constructor
    public CropRecommendation() {}
    
    // Constructor with all fields
    public CropRecommendation(Long farmerId, Crop crop, Double recommendationScore, 
                             LocalDateTime recommendedDate, ClimateData.Season season, 
                             Integer year, String reasoning, Double climateCompatibility, 
                             Double soilCompatibility, Double marketPotential, 
                             Double expectedYield, Double expectedProfit) {
        this.farmerId = farmerId;
        this.crop = crop;
        this.recommendationScore = recommendationScore;
        this.recommendedDate = recommendedDate;
        this.season = season;
        this.year = year;
        this.reasoning = reasoning;
        this.climateCompatibility = climateCompatibility;
        this.soilCompatibility = soilCompatibility;
        this.marketPotential = marketPotential;
        this.expectedYield = expectedYield;
        this.expectedProfit = expectedProfit;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }
    
    public Crop getCrop() { return crop; }
    public void setCrop(Crop crop) { this.crop = crop; }
    
    public Double getRecommendationScore() { return recommendationScore; }
    public void setRecommendationScore(Double recommendationScore) { this.recommendationScore = recommendationScore; }
    
    public LocalDateTime getRecommendedDate() { return recommendedDate; }
    public void setRecommendedDate(LocalDateTime recommendedDate) { this.recommendedDate = recommendedDate; }
    
    public ClimateData.Season getSeason() { return season; }
    public void setSeason(ClimateData.Season season) { this.season = season; }
    
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    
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
}
