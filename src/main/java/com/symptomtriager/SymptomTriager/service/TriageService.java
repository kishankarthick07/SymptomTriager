package com.symptomtriager.SymptomTriager.service;

import com.symptomtriager.SymptomTriager.model.*;
import com.symptomtriager.SymptomTriager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class TriageService {
    
    @Autowired
    private SymptomRepository symptomRepository;
    
    @Autowired
    private MedicalConditionRepository conditionRepository;
    
    @Autowired
    private SymptomConditionMappingRepository mappingRepository;
    
    @Autowired
    private UserSubmissionRepository submissionRepository;
    
    @Autowired
    private UserRepository userRepository;
    
    public String triageSymptoms(List<String> symptoms, Long userId) {
        if (symptoms == null || symptoms.isEmpty()) {
            return "Please provide at least one symptom";
        }
        
        // Clean and normalize symptoms
        List<String> normalizedSymptoms = symptoms.stream()
            .map(String::toLowerCase)
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());
        
        if (normalizedSymptoms.isEmpty()) {
            return "Please provide valid symptoms";
        }
        
        // Find matching conditions
        List<SymptomConditionMapping> mappings = mappingRepository.findBySymptomNames(normalizedSymptoms);
        
        if (mappings.isEmpty()) {
            return handleUnknownSymptoms(normalizedSymptoms, userId);
        }
        
        // Count condition occurrences
        Map<String, Integer> conditionCounts = new HashMap<>();
        for (SymptomConditionMapping mapping : mappings) {
            String conditionName = mapping.getCondition().getName();
            conditionCounts.put(conditionName, conditionCounts.getOrDefault(conditionName, 0) + 1);
        }
        
        // Find the most likely condition
        String suggestedCondition = conditionCounts.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse("Unknown condition");
        
        // Save submission
        saveSubmission(userId, suggestedCondition, String.join(", ", symptoms));
        
        return suggestedCondition;
    }
    
    private String handleUnknownSymptoms(List<String> symptoms, Long userId) {
        // Basic triage logic for common symptoms
        String symptomsStr = String.join(" ", symptoms);
        String suggestion = "General consultation recommended";
        
        if (symptomsStr.contains("fever") && symptomsStr.contains("cough")) {
            suggestion = "Common Cold or Flu";
        } else if (symptomsStr.contains("headache") && symptomsStr.contains("nausea")) {
            suggestion = "Migraine or Tension Headache";
        } else if (symptomsStr.contains("chest pain")) {
            suggestion = "Urgent medical attention required";
        } else if (symptomsStr.contains("fever")) {
            suggestion = "Viral or Bacterial Infection";
        } else if (symptomsStr.contains("cough")) {
            suggestion = "Respiratory Condition";
        }
        
        saveSubmission(userId, suggestion, String.join(", ", symptoms));
        return suggestion;
    }
    
    private void saveSubmission(Long userId, String condition, String symptoms) {
        if (userId != null) {
            Optional<User> userOpt = userRepository.findById(userId);
            if (userOpt.isPresent()) {
                UserSubmission submission = new UserSubmission(userOpt.get(), condition, symptoms);
                submissionRepository.save(submission);
            }
        }
    }
    
    public List<Object[]> getPopularSymptoms() {
        return symptomRepository.findPopularSymptoms();
    }
    
    public List<Object[]> getCommonConditions() {
        return conditionRepository.findCommonConditions();
    }
    
    public Long createOrFindUser(String name, String email, String contactNo) {
        System.out.println("Creating user: " + name + ", " + email + ", " + contactNo);
        
        // Check if user exists by email
        Optional<User> existingUser = userRepository.findByEmail(email);
        if (existingUser.isPresent()) {
            System.out.println("User exists with ID: " + existingUser.get().getUserId());
            return existingUser.get().getUserId();
        }
        
        // Create new user
        User newUser = new User();
        newUser.setName(name);
        newUser.setEmail(email);
        newUser.setContactNo(contactNo);
        
        User savedUser = userRepository.save(newUser);
        System.out.println("New user created with ID: " + savedUser.getUserId());
        return savedUser.getUserId();
    }
    
    public Map<String, String> triageSymptomsWithDescription(List<String> symptoms, Long userId) {
        Map<String, String> result = new HashMap<>();
        
        if (symptoms == null || symptoms.isEmpty()) {
            result.put("condition", "Please provide at least one symptom");
            result.put("description", "");
            return result;
        }
        
        // Clean and normalize symptoms
        List<String> normalizedSymptoms = symptoms.stream()
            .map(String::toLowerCase)
            .map(String::trim)
            .filter(s -> !s.isEmpty())
            .collect(Collectors.toList());
        
        if (normalizedSymptoms.isEmpty()) {
            result.put("condition", "Please provide valid symptoms");
            result.put("description", "");
            return result;
        }
        
        // Find matching conditions
        List<SymptomConditionMapping> mappings = mappingRepository.findBySymptomNames(normalizedSymptoms);
        
        if (mappings.isEmpty()) {
            String condition = handleUnknownSymptoms(normalizedSymptoms, userId);
            result.put("condition", condition);
            result.put("description", "General health assessment based on common symptom patterns.");
            return result;
        }
        
        // Count condition occurrences and get the best match
        Map<MedicalCondition, Integer> conditionCounts = new HashMap<>();
        for (SymptomConditionMapping mapping : mappings) {
            MedicalCondition condition = mapping.getCondition();
            conditionCounts.put(condition, conditionCounts.getOrDefault(condition, 0) + 1);
        }
        
        // Find the most likely condition
        MedicalCondition bestCondition = conditionCounts.entrySet().stream()
            .max(Map.Entry.comparingByValue())
            .map(Map.Entry::getKey)
            .orElse(null);
        
        if (bestCondition != null) {
            result.put("condition", bestCondition.getName());
            result.put("description", bestCondition.getDescription() != null ? bestCondition.getDescription() : "No description available.");
            
            // Save submission
            saveSubmission(userId, bestCondition.getName(), String.join(", ", symptoms));
        } else {
            result.put("condition", "Unknown condition");
            result.put("description", "");
        }
        
        return result;
    }
}