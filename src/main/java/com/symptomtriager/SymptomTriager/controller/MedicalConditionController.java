package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.model.MedicalCondition;
import com.symptomtriager.SymptomTriager.repository.MedicalConditionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/conditions")
public class MedicalConditionController {
    
    @Autowired
    private MedicalConditionRepository conditionRepository;
    
    @PostMapping
    public ResponseEntity<MedicalCondition> addCondition(@RequestBody MedicalCondition condition) {
        try {
            MedicalCondition savedCondition = conditionRepository.save(condition);
            return ResponseEntity.ok(savedCondition);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<MedicalCondition>> getAllConditions() {
        List<MedicalCondition> conditions = conditionRepository.findAll();
        return ResponseEntity.ok(conditions);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<MedicalCondition> getConditionById(@PathVariable Long id) {
        return conditionRepository.findById(id)
            .map(condition -> ResponseEntity.ok(condition))
            .orElse(ResponseEntity.notFound().build());
    }
}