package com.farmassist.dto;

import com.farmassist.model.ClimateData;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Max;

public class ClimateDataRequest {
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @NotNull(message = "Temperature is required")
    @Min(value = -50, message = "Temperature must be at least -50°C")
    @Max(value = 60, message = "Temperature must be at most 60°C")
    private Double temperature;
    
    @NotNull(message = "Humidity is required")
    @Min(value = 0, message = "Humidity must be at least 0%")
    @Max(value = 100, message = "Humidity must be at most 100%")
    private Double humidity;
    
    @NotNull(message = "Rainfall is required")
    @Min(value = 0, message = "Rainfall must be at least 0mm")
    private Double rainfall;
    
    @Min(value = 0, message = "Wind speed must be positive")
    private Double windSpeed;
    
    @Min(value = 0, message = "Soil moisture must be at least 0%")
    @Max(value = 100, message = "Soil moisture must be at most 100%")
    private Double soilMoisture;
    
    @NotNull(message = "Season is required")
    private ClimateData.Season season;

    // Default constructor
    public ClimateDataRequest() {}
    
    // Constructor with all fields
    public ClimateDataRequest(String location, Double temperature, Double humidity, Double rainfall, 
                             Double windSpeed, Double soilMoisture, ClimateData.Season season) {
        this.location = location;
        this.temperature = temperature;
        this.humidity = humidity;
        this.rainfall = rainfall;
        this.windSpeed = windSpeed;
        this.soilMoisture = soilMoisture;
        this.season = season;
    }
    
    // Getters and Setters
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Double getTemperature() { return temperature; }
    public void setTemperature(Double temperature) { this.temperature = temperature; }
    
    public Double getHumidity() { return humidity; }
    public void setHumidity(Double humidity) { this.humidity = humidity; }
    
    public Double getRainfall() { return rainfall; }
    public void setRainfall(Double rainfall) { this.rainfall = rainfall; }
    
    public Double getWindSpeed() { return windSpeed; }
    public void setWindSpeed(Double windSpeed) { this.windSpeed = windSpeed; }
    
    public Double getSoilMoisture() { return soilMoisture; }
    public void setSoilMoisture(Double soilMoisture) { this.soilMoisture = soilMoisture; }
    
    public ClimateData.Season getSeason() { return season; }
    public void setSeason(ClimateData.Season season) { this.season = season; }
}
