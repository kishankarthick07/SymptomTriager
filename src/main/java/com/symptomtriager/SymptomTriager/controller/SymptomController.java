package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.model.Symptom;
import com.symptomtriager.SymptomTriager.repository.SymptomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/symptoms")
public class SymptomController {
    
    @Autowired
    private SymptomRepository symptomRepository;
    
    @PostMapping
    public ResponseEntity<Symptom> addSymptom(@RequestBody Symptom symptom) {
        try {
            Symptom savedSymptom = symptomRepository.save(symptom);
            return ResponseEntity.ok(savedSymptom);
        } catch (Exception e) {
            return ResponseEntity.badRequest().build();
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Symptom>> getAllSymptoms() {
        List<Symptom> symptoms = symptomRepository.findAll();
        return ResponseEntity.ok(symptoms);
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<Symptom> getSymptomById(@PathVariable Long id) {
        return symptomRepository.findById(id)
            .map(symptom -> ResponseEntity.ok(symptom))
            .orElse(ResponseEntity.notFound().build());
    }
}