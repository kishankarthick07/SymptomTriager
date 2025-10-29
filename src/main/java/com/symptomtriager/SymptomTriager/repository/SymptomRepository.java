package com.symptomtriager.SymptomTriager.repository;

import com.symptomtriager.SymptomTriager.model.Symptom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.util.Optional;
import java.util.List;

@Repository
public interface SymptomRepository extends JpaRepository<Symptom, Long> {
    Optional<Symptom> findByNameIgnoreCase(String name);
    
    @Query("SELECT s.name, COUNT(us) as frequency FROM Symptom s " +
           "JOIN s.mappings m JOIN UserSubmission us ON us.symptomsReported LIKE CONCAT('%', s.name, '%') " +
           "GROUP BY s.name ORDER BY frequency DESC")
    List<Object[]> findPopularSymptoms();
}