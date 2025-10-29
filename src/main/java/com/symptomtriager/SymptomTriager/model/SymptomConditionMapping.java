package com.symptomtriager.SymptomTriager.model;

import jakarta.persistence.*;

@Entity
@Table(name = "symptom_condition_mapping")
public class SymptomConditionMapping {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "mapping_id")
    private Long mappingId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "symptom_id", nullable = false)
    private Symptom symptom;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "condition_id", nullable = false)
    private MedicalCondition condition;
    
    public SymptomConditionMapping() {}
    
    public SymptomConditionMapping(Symptom symptom, MedicalCondition condition) {
        this.symptom = symptom;
        this.condition = condition;
    }
    
    // Getters and Setters
    public Long getMappingId() { return mappingId; }
    public void setMappingId(Long mappingId) { this.mappingId = mappingId; }
    
    public Symptom getSymptom() { return symptom; }
    public void setSymptom(Symptom symptom) { this.symptom = symptom; }
    
    public MedicalCondition getCondition() { return condition; }
    public void setCondition(MedicalCondition condition) { this.condition = condition; }
}