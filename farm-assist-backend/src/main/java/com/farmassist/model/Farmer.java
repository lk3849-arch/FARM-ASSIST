package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "farmers")
public class Farmer {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String name;
    
    @Column(nullable = false, unique = true)
    private String email;
    
    @Column(nullable = false)
    private String password;
    
    @Column(name = "phone_number")
    private String phoneNumber;
    
    @Column(nullable = false)
    private String location;
    
    @Column(name = "farm_size")
    private Double farmSize; // in hectares
    
    @Column(name = "farming_experience")
    private Integer farmingExperience; // in years
    
    @Column(name = "registration_date")
    private LocalDateTime registrationDate;
    
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "farmer_id")
    private List<SoilAnalysis> soilAnalyses;
    
    @OneToMany(cascade = CascadeType.ALL)
    @JoinColumn(name = "farmer_id")
    private List<CropRecommendation> cropRecommendations;

    // Default constructor
    public Farmer() {}
    
    // Constructor with all fields
    public Farmer(String name, String email, String password, String phoneNumber, String location, 
                  Double farmSize, Integer farmingExperience, LocalDateTime registrationDate) {
        this.name = name;
        this.email = email;
        this.password = password;
        this.phoneNumber = phoneNumber;
        this.location = location;
        this.farmSize = farmSize;
        this.farmingExperience = farmingExperience;
        this.registrationDate = registrationDate;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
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
    
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public void setRegistrationDate(LocalDateTime registrationDate) { this.registrationDate = registrationDate; }
    
    public List<SoilAnalysis> getSoilAnalyses() { return soilAnalyses; }
    public void setSoilAnalyses(List<SoilAnalysis> soilAnalyses) { this.soilAnalyses = soilAnalyses; }
    
    public List<CropRecommendation> getCropRecommendations() { return cropRecommendations; }
    public void setCropRecommendations(List<CropRecommendation> cropRecommendations) { this.cropRecommendations = cropRecommendations; }
}
