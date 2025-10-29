package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.model.*;
import com.symptomtriager.SymptomTriager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/mapping")
public class MappingController {
    
    @Autowired
    private SymptomConditionMappingRepository mappingRepository;
    
    @Autowired
    private SymptomRepository symptomRepository;
    
    @Autowired
    private MedicalConditionRepository conditionRepository;
    
    @PostMapping
    public ResponseEntity<SymptomConditionMapping> createMapping(@RequestBody Map<String, Long> request) {
        try {
            Long symptomId = request.get("symptomId");
            Long conditionId = request.get("conditionId");
            
            Symptom symptom = symptomRepository.findById(symptomId).orElse(null);
            MedicalCondition condition = conditionRepository.findById(conditionId).orElse(null);
            
            if (symptom == null || condition == null) {
                return ResponseEntity.badRequest().build();
            }
            
            SymptomConditionMapping mapping = new SymptomConditionMapping(symptom, condition);
            SymptomConditionMapping savedMapping = mappingRepository.save(mapping);
            
            return ResponseEntity.ok(savedMapping);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<SymptomConditionMapping>> getAllMappings() {
        List<SymptomConditionMapping> mappings = mappingRepository.findAll();
        return ResponseEntity.ok(mappings);
    }
}