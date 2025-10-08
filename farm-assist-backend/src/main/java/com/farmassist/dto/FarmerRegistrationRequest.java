package com.farmassist.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;

public class FarmerRegistrationRequest {
    
    @NotBlank(message = "Name is required")
    private String name;
    
    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;
    
    @NotBlank(message = "Password is required")
    private String password;
    
    private String phoneNumber;
    
    @NotBlank(message = "Location is required")
    private String location;
    
    @NotNull(message = "Farm size is required")
    @Min(value = 0, message = "Farm size must be positive")
    private Double farmSize;
    
    @Min(value = 0, message = "Farming experience must be positive")
    private Integer farmingExperience;

    // Default constructor
    public FarmerRegistrationRequest() {}
    
    // Constructor with all fields
    public FarmerRegistrationRequest(String name, String email, String password, String phoneNumber, 
                                   String location, Double farmSize, Integer farmingExperience) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.location = location;
        this.farmSize = farmSize;
        this.farmingExperience = farmingExperience;
    }
    
    // Getters and Setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    
    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }
    
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    
    public Double getFarmSize() { return farmSize; }
    public void setFarmSize(Double farmSize) { this.farmSize = farmSize; }
    
    public Integer getFarmingExperience() { return farmingExperience; }
    public void setFarmingExperience(Integer farmingExperience) { this.farmingExperience = farmingExperience; }
}
