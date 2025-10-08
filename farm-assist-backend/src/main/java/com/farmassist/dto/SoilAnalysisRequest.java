package com.farmassist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public class SoilAnalysisRequest {
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @NotBlank(message = "Soil type is required")
    private String soilType;
    
    @NotNull(message = "pH level is required")
    @Min(value = 0, message = "pH level must be at least 0")
    @Max(value = 14, message = "pH level must be at most 14")
    private Double phLevel;
    
    @Min(value = 0, message = "Nitrogen content must be positive")
    @Max(value = 100, message = "Nitrogen content must be at most 100%")
    private Double nitrogenContent;
    
    @Min(value = 0, message = "Phosphorus content must be positive")
    @Max(value = 100, message = "Phosphorus content must be at most 100%")
    private Double phosphorusContent;
    
    @Min(value = 0, message = "Potassium content must be positive")
    @Max(value = 100, message = "Potassium content must be at most 100%")
    private Double potassiumContent;
    
    @Min(value = 0, message = "Organic matter must be positive")
    @Max(value = 100, message = "Organic matter must be at most 100%")
    private Double organicMatter;
    
    @Min(value = 0, message = "Moisture content must be positive")
    @Max(value = 100, message = "Moisture content must be at most 100%")
    private Double moistureContent;
    
    @Min(value = 0, message = "Electrical conductivity must be positive")
    private Double electricalConductivity;
    
    @NotNull(message = "Farmer ID is required")
    private Long farmerId;

    // Default constructor
    public SoilAnalysisRequest() {}
    
    // Constructor with all fields
    public SoilAnalysisRequest(String location, String soilType, Double phLevel, Double nitrogenContent, 
                              Double phosphorusContent, Double potassiumContent, Double organicMatter, 
                              Double moistureContent, Double electricalConductivity, Long farmerId) {
        this.location = location;
        this.soilType = soilType;
        this.phLevel = phLevel;
        this.nitrogenContent = nitrogenContent;
        this.phosphorusContent = phosphorusContent;
        this.potassiumContent = potassiumContent;
        this.organicMatter = organicMatter;
        this.moistureContent = moistureContent;
        this.electricalConductivity = electricalConductivity;
        this.farmerId = farmerId;
    }
    
    // Getters and Setters
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public String getSoilType() { return soilType; }
    public void setSoilType(String soilType) { this.soilType = soilType; }
    
    public Double getPhLevel() { return phLevel; }
    public void setPhLevel(Double phLevel) { this.phLevel = phLevel; }
    
    public Double getNitrogenContent() { return nitrogenContent; }
    public void setNitrogenContent(Double nitrogenContent) { this.nitrogenContent = nitrogenContent; }
    
    public Double getPhosphorusContent() { return phosphorusContent; }
    public void setPhosphorusContent(Double phosphorusContent) { this.phosphorusContent = phosphorusContent; }
    
    public Double getPotassiumContent() { return potassiumContent; }
    public void setPotassiumContent(Double potassiumContent) { this.potassiumContent = potassiumContent; }
    
    public Double getOrganicMatter() { return organicMatter; }
    public void setOrganicMatter(Double organicMatter) { this.organicMatter = organicMatter; }
    
    public Double getMoistureContent() { return moistureContent; }
    public void setMoistureContent(Double moistureContent) { this.moistureContent = moistureContent; }
    
    public Double getElectricalConductivity() { return electricalConductivity; }
    public void setElectricalConductivity(Double electricalConductivity) { this.electricalConductivity = electricalConductivity; }
    
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }
}
