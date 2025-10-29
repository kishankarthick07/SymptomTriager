package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.model.UserSubmission;
import com.symptomtriager.SymptomTriager.repository.UserSubmissionRepository;
import com.symptomtriager.SymptomTriager.service.TriageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/submissions")
public class SubmissionController {
    
    @Autowired
    private TriageService triageService;
    
    @Autowired
    private UserSubmissionRepository submissionRepository;
    
    @PostMapping
    public ResponseEntity<Map<String, String>> submitSymptoms(@RequestBody Map<String, Object> request) {
        try {
            @SuppressWarnings("unchecked")
            List<String> symptoms = (List<String>) request.get("symptoms");
            Long userId = request.get("userId") != null ? 
                Long.valueOf(request.get("userId").toString()) : null;
            
            if (symptoms == null || symptoms.isEmpty()) {
                return ResponseEntity.badRequest()
                    .body(Map.of("error", "Symptoms cannot be empty"));
            }
            
            String suggestedCondition = triageService.triageSymptoms(symptoms, userId);
            
            return ResponseEntity.ok(Map.of(
                "suggestedCondition", suggestedCondition,
                "message", "Triage completed successfully"
            ));
        } catch (Exception e) {
            return ResponseEntity.badRequest()
                .body(Map.of("error", "Failed to process symptoms: " + e.getMessage()));
        }
    }
    
    @GetMapping("/user/{userId}")
    public ResponseEntity<List<UserSubmission>> getUserSubmissions(@PathVariable Long userId) {
        List<UserSubmission> submissions = submissionRepository.findByUserUserIdOrderBySubmissionDateDesc(userId);
        return ResponseEntity.ok(submissions);
    }
    
    @GetMapping
    public ResponseEntity<List<UserSubmission>> getAllSubmissions() {
        List<UserSubmission> submissions = submissionRepository.findAll();
        return ResponseEntity.ok(submissions);
    }
}