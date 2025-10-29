package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.service.TriageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/reports")
public class ReportController {
    
    @Autowired
    private TriageService triageService;
    
    @GetMapping("/popularsymptoms")
    public ResponseEntity<List<Object[]>> getPopularSymptoms() {
        List<Object[]> popularSymptoms = triageService.getPopularSymptoms();
        return ResponseEntity.ok(popularSymptoms);
    }
    
    @GetMapping("/commonconditions")
    public ResponseEntity<List<Object[]>> getCommonConditions() {
        List<Object[]> commonConditions = triageService.getCommonConditions();
        return ResponseEntity.ok(commonConditions);
    }
}