package com.symptomtriager.SymptomTriager.repository;

import com.symptomtriager.SymptomTriager.model.MedicalCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface MedicalConditionRepository extends JpaRepository<MedicalCondition, Long> {
    Optional<MedicalCondition> findByNameIgnoreCase(String name);
    
    @Query("SELECT mc.name, COUNT(us) as frequency FROM MedicalCondition mc " +
           "JOIN UserSubmission us ON us.suggestedCondition = mc.name " +
           "GROUP BY mc.name ORDER BY frequency DESC")
    List<Object[]> findCommonConditions();
}