package com.farmassist.repository;

import com.farmassist.model.FarmingSchedule;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.time.LocalDate;
import java.util.List;

@Repository
public interface FarmingScheduleRepository extends JpaRepository<FarmingSchedule, Long> {
    
    List<FarmingSchedule> findByFarmerId(Long farmerId);
    
    List<FarmingSchedule> findByFarmerIdAndStatus(Long farmerId, FarmingSchedule.FarmingStatus status);
    
    @Query("SELECT fs FROM FarmingSchedule fs WHERE fs.farmerId = :farmerId AND fs.plantingDate BETWEEN :startDate AND :endDate")
    List<FarmingSchedule> findByFarmerIdAndPlantingDateRange(
        @Param("farmerId") Long farmerId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    @Query("SELECT fs FROM FarmingSchedule fs WHERE fs.farmerId = :farmerId AND fs.expectedHarvestDate BETWEEN :startDate AND :endDate")
    List<FarmingSchedule> findByFarmerIdAndHarvestDateRange(
        @Param("farmerId") Long farmerId,
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate
    );
    
    @Query("SELECT SUM(fs.areaAllocated) FROM FarmingSchedule fs WHERE fs.farmerId = :farmerId AND fs.status != 'COMPLETED'")
    Double getTotalAllocatedAreaByFarmerId(@Param("farmerId") Long farmerId);
    
    @Query("SELECT SUM(fs.actualYield) FROM FarmingSchedule fs WHERE fs.farmerId = :farmerId AND fs.status = 'COMPLETED'")
    Double getTotalYieldByFarmerId(@Param("farmerId") Long farmerId);
}
