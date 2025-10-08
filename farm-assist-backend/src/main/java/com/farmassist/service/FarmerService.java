package com.farmassist.service;

import com.farmassist.model.Farmer;
import com.farmassist.dto.FarmerRegistrationRequest;
import com.farmassist.repository.FarmerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class FarmerService {
    
    @Autowired
    private FarmerRepository farmerRepository;
    
    public Farmer registerFarmer(FarmerRegistrationRequest request) {
        // Check if email already exists
        if (farmerRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already registered");
        }
        
        Farmer farmer = new Farmer();
        farmer.setName(request.getName());
        farmer.setEmail(request.getEmail());
        farmer.setPassword(request.getPassword()); // In production, hash the password
        farmer.setPhoneNumber(request.getPhoneNumber());
        farmer.setLocation(request.getLocation());
        farmer.setFarmSize(request.getFarmSize());
        farmer.setFarmingExperience(request.getFarmingExperience());
        farmer.setRegistrationDate(LocalDateTime.now());
        
        return farmerRepository.save(farmer);
    }
    
    public List<Farmer> getAllFarmers() {
        return farmerRepository.findAll();
    }
    
    public Optional<Farmer> getFarmerById(Long id) {
        return farmerRepository.findById(id);
    }
    
    public Optional<Farmer> getFarmerByEmail(String email) {
        return farmerRepository.findByEmail(email);
    }
    
    public List<Farmer> getFarmersByLocation(String location) {
        return farmerRepository.findByLocation(location);
    }
    
    public Farmer updateFarmer(Long id, FarmerRegistrationRequest request) {
        Optional<Farmer> existing = farmerRepository.findById(id);
        if (existing.isPresent()) {
            Farmer farmer = existing.get();
            farmer.setName(request.getName());
            farmer.setPhoneNumber(request.getPhoneNumber());
            farmer.setLocation(request.getLocation());
            farmer.setFarmSize(request.getFarmSize());
            farmer.setFarmingExperience(request.getFarmingExperience());
            return farmerRepository.save(farmer);
        }
        throw new RuntimeException("Farmer not found with id: " + id);
    }
    
    public void deleteFarmer(Long id) {
        farmerRepository.deleteById(id);
    }
}
