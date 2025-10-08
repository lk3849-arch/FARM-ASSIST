package com.farmassist.controller;

import com.farmassist.model.Farmer;
import com.farmassist.dto.FarmerRegistrationRequest;
import com.farmassist.service.FarmerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/farmers")
@CrossOrigin(origins = "*")
public class FarmerController {
    
    @Autowired
    private FarmerService farmerService;
    
    @PostMapping("/register")
    public ResponseEntity<Farmer> registerFarmer(@Valid @RequestBody FarmerRegistrationRequest request) {
        try {
            Farmer farmer = farmerService.registerFarmer(request);
            return ResponseEntity.ok(farmer);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Farmer>> getAllFarmers() {
        List<Farmer> farmers = farmerService.getAllFarmers();
        return ResponseEntity.ok(farmers);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Farmer> getFarmerById(@PathVariable Long id) {
        Optional<Farmer> farmer = farmerService.getFarmerById(id);
        return farmer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/email/{email}")
    public ResponseEntity<Farmer> getFarmerByEmail(@PathVariable String email) {
        Optional<Farmer> farmer = farmerService.getFarmerByEmail(email);
        return farmer.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }
    
    @GetMapping("/location/{location}")
    public ResponseEntity<List<Farmer>> getFarmersByLocation(@PathVariable String location) {
        List<Farmer> farmers = farmerService.getFarmersByLocation(location);
        return ResponseEntity.ok(farmers);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Farmer> updateFarmer(
            @PathVariable Long id, 
            @Valid @RequestBody FarmerRegistrationRequest request) {
        try {
            Farmer updatedFarmer = farmerService.updateFarmer(id, request);
            return ResponseEntity.ok(updatedFarmer);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteFarmer(@PathVariable Long id) {
        try {
            farmerService.deleteFarmer(id);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.notFound().build();
        }
    }
}
