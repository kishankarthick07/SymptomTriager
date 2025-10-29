package com.symptomtriager.SymptomTriager.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "medical_conditions")
public class MedicalCondition {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "condition_id")
    private Long conditionId;
    
    @Column(name = "name", nullable = false, unique = true)
    private String name;
    
    @Column(name = "description")
    private String description;
    
    @Column(name = "severity")
    private String severity;
    
    @OneToMany(mappedBy = "condition", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<SymptomConditionMapping> mappings;
    
    public MedicalCondition() {}
    
    public MedicalCondition(String name, String description, String severity) {
        this.name = name;
        this.description = description;
        this.severity = severity;
    }
    
    // Getters and Setters
    public Long getConditionId() { return conditionId; }
    public void setConditionId(Long conditionId) { this.conditionId = conditionId; }
    
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    
    public String getSeverity() { return severity; }
    public void setSeverity(String severity) { this.severity = severity; }
    
    public List<SymptomConditionMapping> getMappings() { return mappings; }
    public void setMappings(List<SymptomConditionMapping> mappings) { this.mappings = mappings; }
}