package com.symptomtriager.SymptomTriager.controller;

import com.symptomtriager.SymptomTriager.model.*;
import com.symptomtriager.SymptomTriager.repository.*;
import com.symptomtriager.SymptomTriager.service.TriageService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Controller
public class WebController {
    
    @Autowired
    private TriageService triageService;
    
    @Autowired
    private SymptomRepository symptomRepository;
    
    @Autowired
    private MedicalConditionRepository conditionRepository;
    
    @Autowired
    private SymptomConditionMappingRepository mappingRepository;
    
    @GetMapping("/")
    public String home() {
        return "submit";
    }
    
    @GetMapping("/admin")
    public String adminPanel(Model model) {
        System.out.println("Admin page accessed!");
        model.addAttribute("symptoms", symptomRepository.findAll());
        model.addAttribute("conditions", conditionRepository.findAll());
        return "admin";
    }
    
    @PostMapping("/admin/symptom")
    public String addSymptom(@RequestParam("name") String name,
                            @RequestParam("description") String description,
                            Model model) {
        try {
            Symptom symptom = new Symptom(name, description);
            symptomRepository.save(symptom);
            model.addAttribute("success", "Symptom '" + name + "' added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add symptom: " + e.getMessage());
        }
        return "admin";
    }
    
    @PostMapping("/admin/condition")
    public String addCondition(@RequestParam("name") String name,
                              @RequestParam("description") String description,
                              @RequestParam("severity") String severity,
                              Model model) {
        try {
            MedicalCondition condition = new MedicalCondition(name, description, severity);
            conditionRepository.save(condition);
            model.addAttribute("success", "Condition '" + name + "' added successfully!");
        } catch (Exception e) {
            model.addAttribute("error", "Failed to add condition: " + e.getMessage());
        }
        return "admin";
    }
    
    @GetMapping("/admin/mapping")
    public String mappingPage(Model model) {
        model.addAttribute("symptoms", symptomRepository.findAll());
        model.addAttribute("conditions", conditionRepository.findAll());
        return "mapping";
    }
    
    @PostMapping("/admin/mapping")
    public String createMapping(@RequestParam("symptomId") Long symptomId,
                               @RequestParam("conditionId") Long conditionId,
                               Model model) {
        try {
            Symptom symptom = symptomRepository.findById(symptomId).orElse(null);
            MedicalCondition condition = conditionRepository.findById(conditionId).orElse(null);
            
            if (symptom == null || condition == null) {
                model.addAttribute("error", "Invalid symptom or condition selected");
            } else {
                SymptomConditionMapping mapping = new SymptomConditionMapping(symptom, condition);
                mappingRepository.save(mapping);
                model.addAttribute("success", "Mapping created: " + symptom.getName() + " → " + condition.getName());
            }
        } catch (Exception e) {
            model.addAttribute("error", "Failed to create mapping: " + e.getMessage());
        }
        
        model.addAttribute("symptoms", symptomRepository.findAll());
        model.addAttribute("conditions", conditionRepository.findAll());
        return "mapping";
    }
    
    @GetMapping("/submit")
    public String submitForm() {
        return "submit";
    }
    
    @PostMapping("/submit")
    public String processSubmission(@RequestParam("name") String name,
                                  @RequestParam("email") String email,
                                  @RequestParam("contactNo") String contactNo,
                                  @RequestParam("symptoms") String symptoms, 
                                  Model model) {
        if (symptoms == null || symptoms.trim().isEmpty()) {
            model.addAttribute("error", "Please enter at least one symptom");
            return "submit";
        }
        
        // Create or find user
        System.out.println("Form submitted with: " + name + ", " + email + ", " + contactNo);
        Long userId = triageService.createOrFindUser(name, email, contactNo);
        System.out.println("User ID returned: " + userId);
        
        // Split symptoms by comma and clean them
        List<String> symptomList = Arrays.asList(symptoms.split(","));
        
        Map<String, String> triageResult = triageService.triageSymptomsWithDescription(symptomList, userId);
        
        model.addAttribute("name", name);
        model.addAttribute("symptoms", symptoms);
        model.addAttribute("suggestedCondition", triageResult.get("condition"));
        model.addAttribute("conditionDescription", triageResult.get("description"));
        model.addAttribute("userId", userId);
        
        return "result";
    }
}