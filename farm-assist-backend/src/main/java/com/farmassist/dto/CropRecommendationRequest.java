package com.farmassist.dto;

import com.farmassist.model.ClimateData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CropRecommendationRequest {
    
    @NotNull(message = "Farmer ID is required")
    private Long farmerId;
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @NotNull(message = "Season is required")
    private ClimateData.Season season;
    
    private String soilType;
    
    private Double currentTemperature;
    
    private Double currentHumidity;
    
    private Double currentRainfall;
    
    private Boolean includePreviousYearData = true;

    // Default constructor
    public CropRecommendationRequest() {}
    
    // Constructor with all fields
    public CropRecommendationRequest(Long farmerId, String location, ClimateData.Season season, String soilType, 
                                   Double currentTemperature, Double currentHumidity, Double currentRainfall, 
                                   Boolean includePreviousYearData) {
        this.farmerId = farmerId;
        this.location = location;
        this.season = season;
        this.soilType = soilType;
        this.currentTemperature = currentTemperature;
        this.currentHumidity = currentHumidity;
        this.currentRainfall = currentRainfall;
        this.includePreviousYearData = includePreviousYearData;
    }
    
    // Getters and Setters
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public ClimateData.Season getSeason() { return season; }
    public void setSeason(ClimateData.Season season) { this.season = season; }
    
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    
    public Double getCurrentTemperature() { return currentTemperature; }
    public void setCurrentTemperature(Double currentTemperature) { this.currentTemperature = currentTemperature; }
    
    public Double getCurrentHumidity() { return currentHumidity; }
    public void setCurrentHumidity(Double currentHumidity) { this.currentHumidity = currentHumidity; }
    
    public Double getCurrentRainfall() { return currentRainfall; }
    public void setCurrentRainfall(Double currentRainfall) { this.currentRainfall = currentRainfall; }
    
    public Boolean getIncludePreviousYearData() { return includePreviousYearData; }
    public void setIncludePreviousYearData(Boolean includePreviousYearData) { this.includePreviousYearData = includePreviousYearData; }
}
