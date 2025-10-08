package com.farmassist.service;

import com.farmassist.model.SoilAnalysis;
import com.farmassist.dto.SoilAnalysisRequest;
import com.farmassist.repository.SoilAnalysisRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class SoilAnalysisService {
    
    @Autowired
    private SoilAnalysisRepository soilAnalysisRepository;
    
    public SoilAnalysis createSoilAnalysis(SoilAnalysisRequest request) {
        SoilAnalysis soilAnalysis = new SoilAnalysis();
        soilAnalysis.setLocation(request.getLocation());
        soilAnalysis.setSoilType(request.getSoilType());
        soilAnalysis.setPhLevel(request.getPhLevel());
        soilAnalysis.setNitrogenContent(request.getNitrogenContent());
        soilAnalysis.setPhosphorusContent(request.getPhosphorusContent());
        soilAnalysis.setPotassiumContent(request.getPotassiumContent());
        soilAnalysis.setOrganicMatter(request.getOrganicMatter());
        soilAnalysis.setMoistureContent(request.getMoistureContent());
        soilAnalysis.setElectricalConductivity(request.getElectricalConductivity());
        soilAnalysis.setFarmerId(request.getFarmerId());
        soilAnalysis.setAnalyzedDate(LocalDateTime.now());
        
        // Calculate fertility score
        double fertilityScore = calculateFertilityScore(soilAnalysis);
        soilAnalysis.setFertilityScore(fertilityScore);
        
        // Generate recommendations
        String recommendations = generateRecommendations(soilAnalysis);
        soilAnalysis.setRecommendations(recommendations);
        
        return soilAnalysisRepository.save(soilAnalysis);
    }
    
    public List<SoilAnalysis> getSoilAnalysesByFarmerId(Long farmerId) {
        return soilAnalysisRepository.findByFarmerId(farmerId);
    }
    
    public Optional<SoilAnalysis> getLatestSoilAnalysis(Long farmerId) {
        return soilAnalysisRepository.findTopByFarmerIdOrderByAnalyzedDateDesc(farmerId);
    }
    
    public List<SoilAnalysis> getSoilAnalysesByLocation(String location) {
        return soilAnalysisRepository.findByLocation(location);
    }
    
    public List<SoilAnalysis> getSoilAnalysesBySoilType(String soilType) {
        return soilAnalysisRepository.findBySoilType(soilType);
    }
    
    public Optional<SoilAnalysis> getSoilAnalysisById(Long id) {
        return soilAnalysisRepository.findById(id);
    }
    
    public void deleteSoilAnalysis(Long id) {
        soilAnalysisRepository.deleteById(id);
    }
    
    public List<SoilAnalysis> getAllSoilAnalyses() {
        return soilAnalysisRepository.findAll();
    }
    
    public SoilAnalysis updateSoilAnalysis(Long id, SoilAnalysisRequest request) {
        Optional<SoilAnalysis> existing = soilAnalysisRepository.findById(id);
        if (existing.isPresent()) {
            SoilAnalysis soilAnalysis = existing.get();
            soilAnalysis.setLocation(request.getLocation());
            soilAnalysis.setSoilType(request.getSoilType());
            soilAnalysis.setPhLevel(request.getPhLevel());
            soilAnalysis.setNitrogenContent(request.getNitrogenContent());
            soilAnalysis.setPhosphorusContent(request.getPhosphorusContent());
            soilAnalysis.setPotassiumContent(request.getPotassiumContent());
            soilAnalysis.setOrganicMatter(request.getOrganicMatter());
            soilAnalysis.setMoistureContent(request.getMoistureContent());
            soilAnalysis.setElectricalConductivity(request.getElectricalConductivity());
            
            // Recalculate fertility score and recommendations
            double fertilityScore = calculateFertilityScore(soilAnalysis);
            soilAnalysis.setFertilityScore(fertilityScore);
            
            String recommendations = generateRecommendations(soilAnalysis);
            soilAnalysis.setRecommendations(recommendations);
            
            return soilAnalysisRepository.save(soilAnalysis);
        }
        throw new RuntimeException("Soil analysis not found with id: " + id);
    }
    
    private double calculateFertilityScore(SoilAnalysis soilAnalysis) {
        double score = 0;
        int factors = 0;
        
        // pH level score (optimal range 6.0-7.5)
        if (soilAnalysis.getPhLevel() != null) {
            double phScore;
            double ph = soilAnalysis.getPhLevel();
            if (ph >= 6.0 && ph <= 7.5) {
                phScore = 100;
            } else if (ph >= 5.5 && ph < 6.0) {
                phScore = 80;
            } else if (ph > 7.5 && ph <= 8.0) {
                phScore = 80;
            } else if (ph >= 5.0 && ph < 5.5) {
                phScore = 60;
            } else if (ph > 8.0 && ph <= 8.5) {
                phScore = 60;
            } else {
                phScore = 40;
            }
            score += phScore;
            factors++;
        }
        
        // Nitrogen content score (optimal > 0.5%)
        if (soilAnalysis.getNitrogenContent() != null) {
            double nitrogen = soilAnalysis.getNitrogenContent();
            double nitrogenScore;
            if (nitrogen > 1.0) {
                nitrogenScore = 100;
            } else if (nitrogen > 0.5) {
                nitrogenScore = 80;
            } else if (nitrogen > 0.25) {
                nitrogenScore = 60;
            } else {
                nitrogenScore = 40;
            }
            score += nitrogenScore;
            factors++;
        }
        
        // Phosphorus content score (optimal > 0.3%)
        if (soilAnalysis.getPhosphorusContent() != null) {
            double phosphorus = soilAnalysis.getPhosphorusContent();
            double phosphorusScore;
            if (phosphorus > 0.5) {
                phosphorusScore = 100;
            } else if (phosphorus > 0.3) {
                phosphorusScore = 80;
            } else if (phosphorus > 0.15) {
                phosphorusScore = 60;
            } else {
                phosphorusScore = 40;
            }
            score += phosphorusScore;
            factors++;
        }
        
        // Potassium content score (optimal > 0.8%)
        if (soilAnalysis.getPotassiumContent() != null) {
            double potassium = soilAnalysis.getPotassiumContent();
            double potassiumScore;
            if (potassium > 1.2) {
                potassiumScore = 100;
            } else if (potassium > 0.8) {
                potassiumScore = 80;
            } else if (potassium > 0.4) {
                potassiumScore = 60;
            } else {
                potassiumScore = 40;
            }
            score += potassiumScore;
            factors++;
        }
        
        // Organic matter score (optimal > 3%)
        if (soilAnalysis.getOrganicMatter() != null) {
            double organicMatter = soilAnalysis.getOrganicMatter();
            double organicScore;
            if (organicMatter > 5.0) {
                organicScore = 100;
            } else if (organicMatter > 3.0) {
                organicScore = 80;
            } else if (organicMatter > 2.0) {
                organicScore = 60;
            } else {
                organicScore = 40;
            }
            score += organicScore;
            factors++;
        }
        
        // Moisture content score (optimal 40-70%)
        if (soilAnalysis.getMoistureContent() != null) {
            double moisture = soilAnalysis.getMoistureContent();
            double moistureScore;
            if (moisture >= 40 && moisture <= 70) {
                moistureScore = 100;
            } else if (moisture >= 30 && moisture < 40) {
                moistureScore = 80;
            } else if (moisture > 70 && moisture <= 80) {
                moistureScore = 80;
            } else if (moisture >= 20 && moisture < 30) {
                moistureScore = 60;
            } else if (moisture > 80 && moisture <= 90) {
                moistureScore = 60;
            } else {
                moistureScore = 40;
            }
            score += moistureScore;
            factors++;
        }
        
        return factors > 0 ? score / factors : 50.0;
    }
    
    private String generateRecommendations(SoilAnalysis soilAnalysis) {
        StringBuilder recommendations = new StringBuilder();
        
        // pH recommendations
        if (soilAnalysis.getPhLevel() != null) {
            double ph = soilAnalysis.getPhLevel();
            if (ph < 6.0) {
                recommendations.append("Soil is acidic. Consider adding lime to increase pH. ");
            } else if (ph > 7.5) {
                recommendations.append("Soil is alkaline. Consider adding organic matter or sulfur to decrease pH. ");
            } else {
                recommendations.append("Soil pH is in optimal range. ");
            }
        }
        
        // Nutrient recommendations
        if (soilAnalysis.getNitrogenContent() != null && soilAnalysis.getNitrogenContent() < 0.5) {
            recommendations.append("Low nitrogen content detected. Apply nitrogen-rich fertilizers or compost. ");
        }
        
        if (soilAnalysis.getPhosphorusContent() != null && soilAnalysis.getPhosphorusContent() < 0.3) {
            recommendations.append("Low phosphorus content. Consider phosphate fertilizers. ");
        }
        
        if (soilAnalysis.getPotassiumContent() != null && soilAnalysis.getPotassiumContent() < 0.8) {
            recommendations.append("Low potassium content. Apply potassium-rich fertilizers. ");
        }
        
        // Organic matter recommendations
        if (soilAnalysis.getOrganicMatter() != null && soilAnalysis.getOrganicMatter() < 3.0) {
            recommendations.append("Low organic matter. Add compost, manure, or organic fertilizers. ");
        }
        
        // Moisture recommendations
        if (soilAnalysis.getMoistureContent() != null) {
            double moisture = soilAnalysis.getMoistureContent();
            if (moisture < 30) {
                recommendations.append("Soil moisture is low. Improve irrigation and consider mulching. ");
            } else if (moisture > 80) {
                recommendations.append("Soil moisture is high. Improve drainage to prevent waterlogging. ");
            }
        }
        
        // Soil type specific recommendations
        String soilType = soilAnalysis.getSoilType();
        if (soilType != null) {
            switch (soilType.toUpperCase()) {
                case "CLAY":
                    recommendations.append("Clay soil: Improve drainage with organic matter. Avoid working when wet. ");
                    break;
                case "SANDY":
                    recommendations.append("Sandy soil: Increase water retention with organic matter. Fertilize more frequently. ");
                    break;
                case "LOAMY":
                    recommendations.append("Loamy soil: Excellent for most crops. Maintain organic matter levels. ");
                    break;
                case "SILT":
                    recommendations.append("Silt soil: Good fertility but may need drainage improvement. ");
                    break;
                default:
                    recommendations.append("Consider soil amendments based on specific crop requirements. ");
            }
        }
        
        if (recommendations.length() == 0) {
            recommendations.append("Soil analysis complete. Consult with agricultural expert for specific recommendations.");
        }
        
        return recommendations.toString().trim();
    }
    
    public Double getAverageFertilityScoreByLocation(String location) {
        return soilAnalysisRepository.getAverageFertilityScoreByLocation(location);
    }
    
    public List<SoilAnalysis> getHighFertilitySoils(double minScore) {
        return soilAnalysisRepository.findByMinimumFertilityScore(minScore);
    }
}
