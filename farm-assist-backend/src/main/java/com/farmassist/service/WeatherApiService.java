package com.farmassist.service;

import com.farmassist.model.ClimateData;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import java.time.LocalDateTime;

@Service
public class WeatherApiService {
    
    private final WebClient webClient;
    private static final String WEATHER_API_URL = "https://api.openweathermap.org/data/2.5/weather";
    private static final String API_KEY = "your-api-key-here"; // Replace with actual API key
    
    public WeatherApiService() {
        this.webClient = WebClient.builder()
                .baseUrl(WEATHER_API_URL)
                .build();
    }
    
    public ClimateData getCurrentWeatherData(String location) {
        try {
            // This is a simplified implementation
            // In a real application, you would make an actual API call
            WeatherResponse response = webClient
                    .get()
                    .uri(uriBuilder -> uriBuilder
                            .queryParam("q", location)
                            .queryParam("appid", API_KEY)
                            .queryParam("units", "metric")
                            .build())
                    .retrieve()
                    .bodyToMono(WeatherResponse.class)
                    .block();
            
            if (response != null) {
                return convertToClimateData(response, location);
            }
        } catch (Exception e) {
            // If API call fails, return mock data for demonstration
            System.out.println("Weather API call failed, using mock data: " + e.getMessage());
        }
        
        // Return mock data for demonstration purposes
        return createMockWeatherData(location);
    }
    
    private ClimateData convertToClimateData(WeatherResponse response, String location) {
        ClimateData climateData = new ClimateData();
        climateData.setLocation(location);
        climateData.setTemperature(response.getMain().getTemp());
        climateData.setHumidity(response.getMain().getHumidity());
        climateData.setWindSpeed(response.getWind().getSpeed() * 3.6); // Convert m/s to km/h
        climateData.setRecordedDate(LocalDateTime.now());
        climateData.setYear(LocalDateTime.now().getYear());
        climateData.setMonth(LocalDateTime.now().getMonthValue());
        
        // Determine season based on current month
        int month = LocalDateTime.now().getMonthValue();
        climateData.setSeason(determineSeason(month));
        
        // Set default values for fields not available from weather API
        climateData.setRainfall(0.0);
        climateData.setSoilMoisture(50.0);
        
        return climateData;
    }
    
    private ClimateData createMockWeatherData(String location) {
        ClimateData mockData = new ClimateData();
        mockData.setLocation(location);
        mockData.setTemperature(25.0 + Math.random() * 10); // 25-35°C
        mockData.setHumidity(60.0 + Math.random() * 30); // 60-90%
        mockData.setRainfall(Math.random() * 10); // 0-10mm
        mockData.setWindSpeed(5.0 + Math.random() * 15); // 5-20 km/h
        mockData.setSoilMoisture(40.0 + Math.random() * 40); // 40-80%
        mockData.setRecordedDate(LocalDateTime.now());
        mockData.setYear(LocalDateTime.now().getYear());
        mockData.setMonth(LocalDateTime.now().getMonthValue());
        mockData.setSeason(determineSeason(LocalDateTime.now().getMonthValue()));
        
        return mockData;
    }
    
    private ClimateData.Season determineSeason(int month) {
        switch (month) {
            case 12, 1, 2: return ClimateData.Season.WINTER;
            case 3, 4, 5: return ClimateData.Season.SPRING;
            case 6, 7, 8: return ClimateData.Season.MONSOON;
            case 9, 10, 11: return ClimateData.Season.AUTUMN;
            default: return ClimateData.Season.SUMMER;
        }
    }
    
    // Inner classes for weather API response mapping
    public static class WeatherResponse {
        private Main main;
        private Wind wind;
        
        public Main getMain() { return main; }
        public void setMain(Main main) { this.main = main; }
        public Wind getWind() { return wind; }
        public void setWind(Wind wind) { this.wind = wind; }
    }
    
    public static class Main {
        private Double temp;
        private Double humidity;
        
        public Double getTemp() { return temp; }
        public void setTemp(Double temp) { this.temp = temp; }
        public Double getHumidity() { return humidity; }
        public void setHumidity(Double humidity) { this.humidity = humidity; }
    }
    
    public static class Wind {
        private Double speed;
        
        public Double getSpeed() { return speed; }
        public void setSpeed(Double speed) { this.speed = speed; }
    }
}
