package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "crops")
public class Crop {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String name;
    
    @Column(columnDefinition = "TEXT")
    private String description;
    
    @Column(name = "min_temperature")
    private Double minTemperature;
    
    @Column(name = "max_temperature")
    private Double maxTemperature;
    
    @Column(name = "min_humidity")
    private Double minHumidity;
    
    @Column(name = "max_humidity")
    private Double maxHumidity;
    
    @Column(name = "min_rainfall")
    private Double minRainfall;
    
    @Column(name = "max_rainfall")
    private Double maxRainfall;
    
    @ElementCollection
    @Enumerated(EnumType.STRING)
    @CollectionTable(name = "crop_seasons", joinColumns = @JoinColumn(name = "crop_id"))
    @Column(name = "season")
    private List<ClimateData.Season> suitableSeasons;
    
    @ElementCollection
    @CollectionTable(name = "crop_soil_types", joinColumns = @JoinColumn(name = "crop_id"))
    @Column(name = "soil_type")
    private List<String> suitableSoilTypes;
    
    @Column(name = "planting_season")
    @Enumerated(EnumType.STRING)
    private ClimateData.Season plantingSeason;
    
    @Column(name = "planting_start_month")
    private Integer plantingStartMonth;
    
    @Column(name = "planting_end_month")
    private Integer plantingEndMonth;
    
    @Column(name = "harvest_start_month")
    private Integer harvestStartMonth;
    
    @Column(name = "harvest_end_month")
    private Integer harvestEndMonth;
    
    @Column(name = "growth_duration_days")
    private Integer growthDurationDays;
    
    @Column(name = "yield_per_hectare")
    private Double yieldPerHectare; // in kg
    
    @Column(name = "water_requirement")
    private String waterRequirement; // LOW, MEDIUM, HIGH
    
    @Column(columnDefinition = "TEXT")
    private String cultivationTips;
    
    @Column(name = "market_price")
    private Double marketPrice; // per kg

    // Default constructor
    public Crop() {}
    
    // Constructor with essential fields
    public Crop(String name, String description, Double minTemperature, Double maxTemperature,
                Double minHumidity, Double maxHumidity, Double minRainfall, Double maxRainfall,
                List<ClimateData.Season> suitableSeasons, List<String> suitableSoilTypes,
                ClimateData.Season plantingSeason, Integer plantingStartMonth, Integer plantingEndMonth,
                Integer harvestStartMonth, Integer harvestEndMonth, Integer growthDurationDays,
                Double yieldPerHectare, String waterRequirement, String cultivationTips, Double marketPrice) {
        this.name = name;
        this.description = description;
        this.minTemperature = minTemperature;
        this.maxTemperature = maxTemperature;
        this.minHumidity = minHumidity;
        this.maxHumidity = maxHumidity;
        this.minRainfall = minRainfall;
        this.maxRainfall = maxRainfall;
        this.suitableSeasons = suitableSeasons;
        this.suitableSoilTypes = suitableSoilTypes;
        this.plantingSeason = plantingSeason;
        this.plantingStartMonth = plantingStartMonth;
        this.plantingEndMonth = plantingEndMonth;
        this.harvestStartMonth = harvestStartMonth;
        this.harvestEndMonth = harvestEndMonth;
        this.growthDurationDays = growthDurationDays;
        this.yieldPerHectare = yieldPerHectare;
        this.waterRequirement = waterRequirement;
        this.cultivationTips = cultivationTips;
        this.marketPrice = marketPrice;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public Double getMinTemperature() { return minTemperature; }
    public void setMinTemperature(Double minTemperature) { this.minTemperature = minTemperature; }
    
    public Double getMaxTemperature() { return maxTemperature; }
    public void setMaxTemperature(Double maxTemperature) { this.maxTemperature = maxTemperature; }
    
    public Double getMinHumidity() { return minHumidity; }
    public void setMinHumidity(Double minHumidity) { this.minHumidity = minHumidity; }
    
    public Double getMaxHumidity() { return maxHumidity; }
    public void setMaxHumidity(Double maxHumidity) { this.maxHumidity = maxHumidity; }
    
    public Double getMinRainfall() { return minRainfall; }
    public void setMinRainfall(Double minRainfall) { this.minRainfall = minRainfall; }
    
    public Double getMaxRainfall() { return maxRainfall; }
    public void setMaxRainfall(Double maxRainfall) { this.maxRainfall = maxRainfall; }
    
    public List<ClimateData.Season> getSuitableSeasons() { return suitableSeasons; }
    public void setSuitableSeasons(List<ClimateData.Season> suitableSeasons) { this.suitableSeasons = suitableSeasons; }
    
    public List<String> getSuitableSoilTypes() { return suitableSoilTypes; }
    public void setSuitableSoilTypes(List<String> suitableSoilTypes) { this.suitableSoilTypes = suitableSoilTypes; }
    
    public ClimateData.Season getPlantingSeason() { return plantingSeason; }
    public void setPlantingSeason(ClimateData.Season plantingSeason) { this.plantingSeason = plantingSeason; }
    
    public Integer getPlantingStartMonth() { return plantingStartMonth; }
    public void setPlantingStartMonth(Integer plantingStartMonth) { this.plantingStartMonth = plantingStartMonth; }
    
    public Integer getPlantingEndMonth() { return plantingEndMonth; }
    public void setPlantingEndMonth(Integer plantingEndMonth) { this.plantingEndMonth = plantingEndMonth; }
    
    public Integer getHarvestStartMonth() { return harvestStartMonth; }
    public void setHarvestStartMonth(Integer harvestStartMonth) { this.harvestStartMonth = harvestStartMonth; }
    
    public Integer getHarvestEndMonth() { return harvestEndMonth; }
    public void setHarvestEndMonth(Integer harvestEndMonth) { this.harvestEndMonth = harvestEndMonth; }
    
    public Integer getGrowthDurationDays() { return growthDurationDays; }
    public void setGrowthDurationDays(Integer growthDurationDays) { this.growthDurationDays = growthDurationDays; }
    
    public Double getYieldPerHectare() { return yieldPerHectare; }
    public void setYieldPerHectare(Double yieldPerHectare) { this.yieldPerHectare = yieldPerHectare; }
    
    public String getWaterRequirement() { return waterRequirement; }
    public void setWaterRequirement(String waterRequirement) { this.waterRequirement = waterRequirement; }
    
    public String getCultivationTips() { return cultivationTips; }
    public void setCultivationTips(String cultivationTips) { this.cultivationTips = cultivationTips; }
    
    public Double getMarketPrice() { return marketPrice; }
    public void setMarketPrice(Double marketPrice) { this.marketPrice = marketPrice; }
}
