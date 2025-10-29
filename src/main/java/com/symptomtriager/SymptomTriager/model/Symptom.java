package com.symptomtriager.SymptomTriager.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "symptoms")
public class Symptom {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "symptom_id")
    private Long symptomId;
    
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @OneToMany(mappedBy = "symptom", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SymptomConditionMapping> mappings;
    
    public Symptom() {}
    
    public Symptom(String name, String description) {
        this.name = name;
        this.description = description;
    }
    
    // Getters and Setters
    public Long getSymptomId() { return symptomId; }
    public void setSymptomId(Long symptomId) { this.symptomId = symptomId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public List<SymptomConditionMapping> getMappings() { return mappings; }
    public void setMappings(List<SymptomConditionMapping> mappings) { this.mappings = mappings; }
}