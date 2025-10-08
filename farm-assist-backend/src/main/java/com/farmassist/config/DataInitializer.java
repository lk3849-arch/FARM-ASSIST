package com.farmassist.config;

import com.farmassist.model.*;
import com.farmassist.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import java.time.LocalDateTime;
import java.time.LocalDate;
import java.util.Arrays;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private CropRepository cropRepository;
    
    @Autowired
    private ClimateDataRepository climateDataRepository;
    
    @Autowired
    private FarmerRepository farmerRepository;
    
    @Override
    public void run(String... args) throws Exception {
        initializeCrops();
        initializeClimateData();
        initializeFarmers();
    }
    
    private void initializeCrops() {
        if (cropRepository.count() == 0) {
            // Rice
            Crop rice = new Crop();
            rice.setName("Rice");
            rice.setDescription("Staple food crop requiring warm climate and abundant water");
            rice.setMinTemperature(20.0);
            rice.setMaxTemperature(35.0);
            rice.setMinHumidity(80.0);
            rice.setMaxHumidity(95.0);
            rice.setMinRainfall(1000.0);
            rice.setMaxRainfall(2500.0);
            rice.setSuitableSeasons(Arrays.asList(ClimateData.Season.MONSOON, ClimateData.Season.SUMMER));
            rice.setSuitableSoilTypes(Arrays.asList("CLAY", "LOAMY"));
            rice.setPlantingSeason(ClimateData.Season.MONSOON);
            rice.setPlantingStartMonth(6);
            rice.setPlantingEndMonth(8);
            rice.setHarvestStartMonth(10);
            rice.setHarvestEndMonth(12);
            rice.setGrowthDurationDays(120);
            rice.setYieldPerHectare(4000.0);
            rice.setWaterRequirement("HIGH");
            rice.setCultivationTips("Maintain water level 2-5cm above soil. Use certified seeds. Apply fertilizers as per soil test.");
            rice.setMarketPrice(25.0);
            
            // Wheat
            Crop wheat = new Crop();
            wheat.setName("Wheat");
            wheat.setDescription("Winter crop requiring cool climate during growth and warm during maturity");
            wheat.setMinTemperature(10.0);
            wheat.setMaxTemperature(25.0);
            wheat.setMinHumidity(50.0);
            wheat.setMaxHumidity(70.0);
            wheat.setMinRainfall(300.0);
            wheat.setMaxRainfall(1000.0);
            wheat.setSuitableSeasons(Arrays.asList(ClimateData.Season.WINTER, ClimateData.Season.SPRING));
            wheat.setSuitableSoilTypes(Arrays.asList("LOAMY", "CLAY", "SILT"));
            wheat.setPlantingSeason(ClimateData.Season.WINTER);
            wheat.setPlantingStartMonth(11);
            wheat.setPlantingEndMonth(1);
            wheat.setHarvestStartMonth(3);
            wheat.setHarvestEndMonth(5);
            wheat.setGrowthDurationDays(120);
            wheat.setYieldPerHectare(3000.0);
            wheat.setWaterRequirement("MEDIUM");
            wheat.setCultivationTips("Prepare well-drained seedbed. Sow at proper depth. Apply nitrogen in split doses.");
            wheat.setMarketPrice(22.0);
            
            // Corn/Maize
            Crop corn = new Crop();
            corn.setName("Corn");
            corn.setDescription("Versatile crop used for food, feed, and industrial purposes");
            corn.setMinTemperature(15.0);
            corn.setMaxTemperature(35.0);
            corn.setMinHumidity(60.0);
            corn.setMaxHumidity(80.0);
            corn.setMinRainfall(500.0);
            corn.setMaxRainfall(1500.0);
            corn.setSuitableSeasons(Arrays.asList(ClimateData.Season.SUMMER, ClimateData.Season.MONSOON));
            corn.setSuitableSoilTypes(Arrays.asList("LOAMY", "SANDY", "SILT"));
            corn.setPlantingSeason(ClimateData.Season.SUMMER);
            corn.setPlantingStartMonth(3);
            corn.setPlantingEndMonth(6);
            corn.setHarvestStartMonth(7);
            corn.setHarvestEndMonth(10);
            corn.setGrowthDurationDays(90);
            corn.setYieldPerHectare(5000.0);
            corn.setWaterRequirement("MEDIUM");
            corn.setCultivationTips("Plant in rows with proper spacing. Apply phosphorus at planting. Control weeds early.");
            corn.setMarketPrice(20.0);
            
            // Tomato
            Crop tomato = new Crop();
            tomato.setName("Tomato");
            tomato.setDescription("High-value vegetable crop requiring moderate climate");
            tomato.setMinTemperature(18.0);
            tomato.setMaxTemperature(30.0);
            tomato.setMinHumidity(60.0);
            tomato.setMaxHumidity(75.0);
            tomato.setMinRainfall(600.0);
            tomato.setMaxRainfall(1200.0);
            tomato.setSuitableSeasons(Arrays.asList(ClimateData.Season.WINTER, ClimateData.Season.SPRING, ClimateData.Season.AUTUMN));
            tomato.setSuitableSoilTypes(Arrays.asList("LOAMY", "SANDY"));
            tomato.setPlantingSeason(ClimateData.Season.WINTER);
            tomato.setPlantingStartMonth(10);
            tomato.setPlantingEndMonth(2);
            tomato.setHarvestStartMonth(1);
            tomato.setHarvestEndMonth(5);
            tomato.setGrowthDurationDays(75);
            tomato.setYieldPerHectare(25000.0);
            tomato.setWaterRequirement("MEDIUM");
            tomato.setCultivationTips("Use drip irrigation. Provide support to plants. Regular pruning and pest control.");
            tomato.setMarketPrice(30.0);
            
            // Cotton
            Crop cotton = new Crop();
            cotton.setName("Cotton");
            cotton.setDescription("Cash crop requiring warm climate and moderate rainfall");
            cotton.setMinTemperature(20.0);
            cotton.setMaxTemperature(35.0);
            cotton.setMinHumidity(50.0);
            cotton.setMaxHumidity(70.0);
            cotton.setMinRainfall(500.0);
            cotton.setMaxRainfall(1000.0);
            cotton.setSuitableSeasons(Arrays.asList(ClimateData.Season.SUMMER, ClimateData.Season.MONSOON));
            cotton.setSuitableSoilTypes(Arrays.asList("CLAY", "LOAMY"));
            cotton.setPlantingSeason(ClimateData.Season.SUMMER);
            cotton.setPlantingStartMonth(4);
            cotton.setPlantingEndMonth(6);
            cotton.setHarvestStartMonth(10);
            cotton.setHarvestEndMonth(12);
            cotton.setGrowthDurationDays(180);
            cotton.setYieldPerHectare(600.0);
            cotton.setWaterRequirement("MEDIUM");
            cotton.setCultivationTips("Deep plowing required. Maintain plant population. Integrated pest management essential.");
            cotton.setMarketPrice(50.0);
            
            // Sugarcane
            Crop sugarcane = new Crop();
            sugarcane.setName("Sugarcane");
            sugarcane.setDescription("Perennial crop requiring hot climate and high water availability");
            sugarcane.setMinTemperature(20.0);
            sugarcane.setMaxTemperature(40.0);
            sugarcane.setMinHumidity(70.0);
            sugarcane.setMaxHumidity(90.0);
            sugarcane.setMinRainfall(1000.0);
            sugarcane.setMaxRainfall(2000.0);
            sugarcane.setSuitableSeasons(Arrays.asList(ClimateData.Season.SUMMER, ClimateData.Season.MONSOON));
            sugarcane.setSuitableSoilTypes(Arrays.asList("LOAMY", "CLAY"));
            sugarcane.setPlantingSeason(ClimateData.Season.WINTER);
            sugarcane.setPlantingStartMonth(2);
            sugarcane.setPlantingEndMonth(4);
            sugarcane.setHarvestStartMonth(12);
            sugarcane.setHarvestEndMonth(3);
            sugarcane.setGrowthDurationDays(365);
            sugarcane.setYieldPerHectare(70000.0);
            sugarcane.setWaterRequirement("HIGH");
            sugarcane.setCultivationTips("Use disease-free setts. Maintain adequate moisture. Apply fertilizers in splits.");
            sugarcane.setMarketPrice(3.0);
            
            cropRepository.saveAll(Arrays.asList(rice, wheat, corn, tomato, cotton, sugarcane));
        }
    }
    
    private void initializeClimateData() {
        if (climateDataRepository.count() == 0) {
            // Sample climate data for different locations and seasons
            String[] locations = {"Delhi", "Mumbai", "Chennai", "Kolkata", "Bangalore", "Hyderabad"};
            ClimateData.Season[] seasons = ClimateData.Season.values();
            
            for (String location : locations) {
                for (ClimateData.Season season : seasons) {
                    for (int i = 0; i < 5; i++) { // 5 data points per season per location
                        ClimateData climateData = new ClimateData();
                        climateData.setLocation(location);
                        climateData.setSeason(season);
                        climateData.setYear(2023 - i);
                        climateData.setMonth(getRandomMonthForSeason(season));
                        climateData.setRecordedDate(LocalDateTime.now().minusDays(i * 30));
                        
                        // Generate realistic climate data based on season
                        switch (season) {
                            case SUMMER:
                                climateData.setTemperature(30.0 + Math.random() * 15);
                                climateData.setHumidity(40.0 + Math.random() * 30);
                                climateData.setRainfall(Math.random() * 50);
                                break;
                            case MONSOON:
                                climateData.setTemperature(25.0 + Math.random() * 10);
                                climateData.setHumidity(70.0 + Math.random() * 25);
                                climateData.setRainfall(100.0 + Math.random() * 300);
                                break;
                            case WINTER:
                                climateData.setTemperature(10.0 + Math.random() * 15);
                                climateData.setHumidity(50.0 + Math.random() * 30);
                                climateData.setRainfall(Math.random() * 30);
                                break;
                            case SPRING:
                            case AUTUMN:
                                climateData.setTemperature(20.0 + Math.random() * 15);
                                climateData.setHumidity(55.0 + Math.random() * 25);
                                climateData.setRainfall(20.0 + Math.random() * 80);
                                break;
                        }
                        
                        climateData.setWindSpeed(5.0 + Math.random() * 20);
                        climateData.setSoilMoisture(30.0 + Math.random() * 50);
                        
                        climateDataRepository.save(climateData);
                    }
                }
            }
        }
    }
    
    private void initializeFarmers() {
        if (farmerRepository.count() == 0) {
            Farmer farmer1 = new Farmer();
            farmer1.setName("Raj Kumar");
            farmer1.setEmail("raj.kumar@example.com");
            farmer1.setPassword("password123");
            farmer1.setPhoneNumber("+91-9876543210");
            farmer1.setLocation("Delhi");
            farmer1.setFarmSize(5.0);
            farmer1.setFarmingExperience(15);
            farmer1.setRegistrationDate(LocalDateTime.now());
            
            Farmer farmer2 = new Farmer();
            farmer2.setName("Priya Sharma");
            farmer2.setEmail("priya.sharma@example.com");
            farmer2.setPassword("password123");
            farmer2.setPhoneNumber("+91-9876543211");
            farmer2.setLocation("Mumbai");
            farmer2.setFarmSize(3.5);
            farmer2.setFarmingExperience(8);
            farmer2.setRegistrationDate(LocalDateTime.now());
            
            farmerRepository.saveAll(Arrays.asList(farmer1, farmer2));
        }
    }
    
    private int getRandomMonthForSeason(ClimateData.Season season) {
        switch (season) {
            case SPRING: return 3 + (int)(Math.random() * 3); // Mar-May
            case SUMMER: return 6 + (int)(Math.random() * 3); // Jun-Aug
            case MONSOON: return 6 + (int)(Math.random() * 3); // Jun-Aug
            case AUTUMN: return 9 + (int)(Math.random() * 3); // Sep-Nov
            case WINTER: return 12 + (int)(Math.random() * 3) % 12; // Dec-Feb
            default: return 1;
        }
    }
}
