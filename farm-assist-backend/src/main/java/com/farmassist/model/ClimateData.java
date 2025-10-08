package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "climate_data")
public class ClimateData {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String location;
    
    @Column(nullable = false)
    private Double temperature; // in Celsius
    
    @Column(nullable = false)
    private Double humidity; // percentage
    
    @Column(nullable = false)
    private Double rainfall; // in mm
    
    @Column(name = "wind_speed")
    private Double windSpeed; // in km/h
    
    @Column(name = "soil_moisture")
    private Double soilMoisture; // percentage
    
    @Column(name = "recorded_date", nullable = false)
    private LocalDateTime recordedDate;
    
    @Column(name = "season")
    @Enumerated(EnumType.STRING)
    private Season season;
    
    @Column(name = "record_year")
    private Integer year;
    
    @Column(name = "record_month")
    private Integer month;

    // Default constructor
    public ClimateData() {}
    
    // Constructor with all fields
    public ClimateData(String location, Double temperature, Double humidity, Double rainfall, 
                      Double windSpeed, Double soilMoisture, LocalDateTime recordedDate, 
                      Season season, Integer year, Integer month) {
        this.location = location;
        this.temperature = temperature;
        this.humidity = humidity;
        this.rainfall = rainfall;
        this.windSpeed = windSpeed;
        this.soilMoisture = soilMoisture;
        this.recordedDate = recordedDate;
        this.season = season;
        this.year = year;
        this.month = month;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
    
    public LocalDateTime getRecordedDate() { return recordedDate; }
    public void setRecordedDate(LocalDateTime recordedDate) { this.recordedDate = recordedDate; }
    
    public Season getSeason() { return season; }
    public void setSeason(Season season) { this.season = season; }
    
    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
    
    public Integer getMonth() { return month; }
    public void setMonth(Integer month) { this.month = month; }
    
    public enum Season {
        SPRING, SUMMER, MONSOON, AUTUMN, WINTER
    }
}
