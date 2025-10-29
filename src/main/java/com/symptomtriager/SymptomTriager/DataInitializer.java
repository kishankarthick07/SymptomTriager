package com.symptomtriager.SymptomTriager;

import com.symptomtriager.SymptomTriager.model.*;
import com.symptomtriager.SymptomTriager.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {
    
    @Autowired
    private SymptomRepository symptomRepository;
    
    @Autowired
    private MedicalConditionRepository conditionRepository;
    
    @Autowired
    private SymptomConditionMappingRepository mappingRepository;
    
    @Override
    public void run(String... args) throws Exception {
        // Only initialize if database is empty
        if (symptomRepository.count() == 0) {
            initializeData();
        }
    }
    
    private void initializeData() {
        // Create symptoms
        Symptom fever = new Symptom("fever", "Elevated body temperature");
        Symptom cough = new Symptom("cough", "Persistent coughing");
        Symptom headache = new Symptom("headache", "Pain in the head or neck area");
        Symptom nausea = new Symptom("nausea", "Feeling of sickness with inclination to vomit");
        Symptom soreThroat = new Symptom("sore throat", "Pain or irritation in the throat");
        Symptom fatigue = new Symptom("fatigue", "Extreme tiredness or exhaustion");
        Symptom chestPain = new Symptom("chest pain", "Pain or discomfort in the chest area");
        Symptom runnyNose = new Symptom("runny nose", "Nasal discharge");
        
        symptomRepository.save(fever);
        symptomRepository.save(cough);
        symptomRepository.save(headache);
        symptomRepository.save(nausea);
        symptomRepository.save(soreThroat);
        symptomRepository.save(fatigue);
        symptomRepository.save(chestPain);
        symptomRepository.save(runnyNose);
        
        // Create conditions
        MedicalCondition commonCold = new MedicalCondition("Common Cold", "Viral infection of the upper respiratory tract", "Mild");
        MedicalCondition flu = new MedicalCondition("Influenza", "Viral infection affecting the respiratory system", "Moderate");
        MedicalCondition migraine = new MedicalCondition("Migraine", "Severe headache often accompanied by nausea", "Moderate");
        MedicalCondition heartCondition = new MedicalCondition("Potential Heart Condition", "Requires immediate medical attention", "Severe");
        MedicalCondition gastroenteritis = new MedicalCondition("Gastroenteritis", "Inflammation of stomach and intestines", "Mild to Moderate");
        
        conditionRepository.save(commonCold);
        conditionRepository.save(flu);
        conditionRepository.save(migraine);
        conditionRepository.save(heartCondition);
        conditionRepository.save(gastroenteritis);
        
        // Create mappings
        mappingRepository.save(new SymptomConditionMapping(fever, commonCold));
        mappingRepository.save(new SymptomConditionMapping(cough, commonCold));
        mappingRepository.save(new SymptomConditionMapping(runnyNose, commonCold));
        mappingRepository.save(new SymptomConditionMapping(soreThroat, commonCold));
        
        mappingRepository.save(new SymptomConditionMapping(fever, flu));
        mappingRepository.save(new SymptomConditionMapping(cough, flu));
        mappingRepository.save(new SymptomConditionMapping(fatigue, flu));
        mappingRepository.save(new SymptomConditionMapping(headache, flu));
        
        mappingRepository.save(new SymptomConditionMapping(headache, migraine));
        mappingRepository.save(new SymptomConditionMapping(nausea, migraine));
        
        mappingRepository.save(new SymptomConditionMapping(chestPain, heartCondition));
        
        mappingRepository.save(new SymptomConditionMapping(nausea, gastroenteritis));
        
        System.out.println("Sample data initialized successfully!");
    }
}