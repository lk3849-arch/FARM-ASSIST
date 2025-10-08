package com.farmassist.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "farming_schedule")
public class FarmingSchedule {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "farmer_id", nullable = false)
    private Long farmerId;
    
    @ManyToOne
    @JoinColumn(name = "crop_id", nullable = false)
    private Crop crop;
    
    @Column(name = "planting_date")
    private LocalDate plantingDate;
    
    @Column(name = "expected_harvest_date")
    private LocalDate expectedHarvestDate;
    
    @Column(name = "area_allocated")
    private Double areaAllocated; // in hectares
    
    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private FarmingStatus status;
    
    @Column(name = "actual_harvest_date")
    private LocalDate actualHarvestDate;
    
    @Column(name = "actual_yield")
    private Double actualYield; // in kg
    
    @Column(columnDefinition = "TEXT")
    private String notes;

    // Default constructor
    public FarmingSchedule() {}
    
    // Constructor with all fields
    public FarmingSchedule(Long farmerId, Crop crop, LocalDate plantingDate, LocalDate expectedHarvestDate,
                          Double areaAllocated, FarmingStatus status, LocalDate actualHarvestDate,
                          Double actualYield, String notes) {
        this.farmerId = farmerId;
        this.crop = crop;
        this.plantingDate = plantingDate;
        this.expectedHarvestDate = expectedHarvestDate;
        this.areaAllocated = areaAllocated;
        this.status = status;
        this.actualHarvestDate = actualHarvestDate;
        this.actualYield = actualYield;
        this.notes = notes;
    }
    
    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public Long getFarmerId() { return farmerId; }
    public void setFarmerId(Long farmerId) { this.farmerId = farmerId; }
    
    public Crop getCrop() { return crop; }
    public void setCrop(Crop crop) { this.crop = crop; }
    
    public LocalDate getPlantingDate() { return plantingDate; }
    public void setPlantingDate(LocalDate plantingDate) { this.plantingDate = plantingDate; }
    
    public LocalDate getExpectedHarvestDate() { return expectedHarvestDate; }
    public void setExpectedHarvestDate(LocalDate expectedHarvestDate) { this.expectedHarvestDate = expectedHarvestDate; }
    
    public Double getAreaAllocated() { return areaAllocated; }
    public void setAreaAllocated(Double areaAllocated) { this.areaAllocated = areaAllocated; }
    
    public FarmingStatus getStatus() { return status; }
    public void setStatus(FarmingStatus status) { this.status = status; }
    
    public LocalDate getActualHarvestDate() { return actualHarvestDate; }
    public void setActualHarvestDate(LocalDate actualHarvestDate) { this.actualHarvestDate = actualHarvestDate; }
    
    public Double getActualYield() { return actualYield; }
    public void setActualYield(Double actualYield) { this.actualYield = actualYield; }
    
    public String getNotes() { return notes; }
    public void setNotes(String notes) { this.notes = notes; }
    
    public enum FarmingStatus {
        PLANNED, PLANTED, GROWING, HARVESTED, COMPLETED
    }
}
