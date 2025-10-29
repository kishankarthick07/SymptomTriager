package com.symptomtriager.SymptomTriager.repository;

import com.symptomtriager.SymptomTriager.model.SymptomConditionMapping;
import com.symptomtriager.SymptomTriager.model.Symptom;
import com.symptomtriager.SymptomTriager.model.MedicalCondition;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface SymptomConditionMappingRepository extends JpaRepository<SymptomConditionMapping, Long> {
    List<SymptomConditionMapping> findBySymptom(Symptom symptom);
    
    @Query("SELECT m FROM SymptomConditionMapping m WHERE m.symptom.name IN :symptomNames")
    List<SymptomConditionMapping> findBySymptomNames(@Param("symptomNames") List<String> symptomNames);
}