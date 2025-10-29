package com.symptomtriager.SymptomTriager.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "user_submissions")
public class UserSubmission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "submission_id")
    private Long submissionId;
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private User user;
    
    @Column(name = "submission_date")
    private LocalDateTime submissionDate;
    
    @Column(name = "suggested_condition")
    private String suggestedCondition;
    
    @Column(name = "symptoms_reported")
    private String symptomsReported;
    
    public UserSubmission() {
        this.submissionDate = LocalDateTime.now();
    }
    
    public UserSubmission(User user, String suggestedCondition, String symptomsReported) {
        this.user = user;
        this.suggestedCondition = suggestedCondition;
        this.symptomsReported = symptomsReported;
        this.submissionDate = LocalDateTime.now();
    }
    
    // Getters and Setters
    public Long getSubmissionId() { return submissionId; }
    public void setSubmissionId(Long submissionId) { this.submissionId = submissionId; }
    
    public User getUser() { return user; }
    public void setUser(User user) { this.user = user; }
    
    public LocalDateTime getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDateTime submissionDate) { this.submissionDate = submissionDate; }
    
    public String getSuggestedCondition() { return suggestedCondition; }
    public void setSuggestedCondition(String suggestedCondition) { this.suggestedCondition = suggestedCondition; }
    
    public String getSymptomsReported() { return symptomsReported; }
    public void setSymptomsReported(String symptomsReported) { this.symptomsReported = symptomsReported; }
}