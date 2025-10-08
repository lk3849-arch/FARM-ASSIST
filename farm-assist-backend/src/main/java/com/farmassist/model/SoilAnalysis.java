package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "soil_analysis")
public class SoilAnalysis {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String location;
    
    @Column(name = "soil_type", nullable = false)
    private String soilType; // CLAY, SANDY, LOAMY, SILT, PEAT, CHALK
    
    @Column(name = "ph_level")
    private Double phLevel;
    
    @Column(name = "nitrogen_content")
    private Double nitrogenContent; // percentage
    
    @Column(name = "phosphorus_content")
    private Double phosphorusContent; // percentage
    
    @Column(name = "potassium_content")
    private Double potassiumContent; // percentage
    
    @Column(name = "organic_matter")
    private Double organicMatter; // percentage
    
    @Column(name = "moisture_content")
    private Double moistureContent; // percentage
    
    @Column(name = "electrical_conductivity")
    private Double electricalConductivity; // EC value
    
    @Column(name = "analyzed_date")
    private LocalDateTime analyzedDate;
    
    @Column(name = "farmer_id")
    private Long farmerId;
    
    @Column(columnDefinition = "TEXT")
    private String recommendations;
    
    @Column(name = "fertility_score")
    private Double fertilityScore; // 0-100

    // Default constructor
    public SoilAnalysis() {}
    
    // Constructor with all fields
    public SoilAnalysis(String location, String soilType, Double phLevel, Double nitrogenContent,
                       Double phosphorusContent, Double potassiumContent, Double organicMatter,
                       Double moistureContent, Double electricalConductivity, LocalDateTime analyzedDate,
                       Long farmerId, String recommendations, Double fertilityScore) {
        this.location = location;
        this.soilType = soilType;
        this.phLevel = phLevel;
        this.nitrogenContent = nitrogenContent;
        this.phosphorusContent = phosphorusContent;
        this.potassiumContent = potassiumContent;
        this.organicMatter = organicMatter;
        this.moistureContent = moistureContent;
        this.electricalConductivity = electricalConductivity;
        this.analyzedDate = analyzedDate;
        this.farmerId = farmerId;
        this.recommendations = recommendations;
        this.fertilityScore = fertilityScore;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
    
    public LocalDateTime getAnalyzedDate() { return analyzedDate; }
    public void setAnalyzedDate(LocalDateTime analyzedDate) { this.analyzedDate = analyzedDate; }
    
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }
    
    public String getRecommendations() { return recommendations; }
    public void setRecommendations(String recommendations) { this.recommendations = recommendations; }
    
    public Double getFertilityScore() { return fertilityScore; }
    public void setFertilityScore(Double fertilityScore) { this.fertilityScore = fertilityScore; }
}
