package com.farmassist.repository;

import com.farmassist.model.Farmer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface FarmerRepository extends JpaRepository<Farmer, Long> {
    
    Optional<Farmer> findByEmail(String email);
    
    List<Farmer> findByLocation(String location);
    
    boolean existsByEmail(String email);
    
    List<Farmer> findByFarmSizeGreaterThan(Double farmSize);
    
    List<Farmer> findByFarmingExperienceGreaterThan(Integer experience);
}
