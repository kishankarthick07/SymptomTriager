package com.symptomtriager.SymptomTriager.repository;

import com.symptomtriager.SymptomTriager.model.UserSubmission;
import com.symptomtriager.SymptomTriager.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface UserSubmissionRepository extends JpaRepository<UserSubmission, Long> {
    List<UserSubmission> findByUserOrderBySubmissionDateDesc(User user);
    List<UserSubmission> findByUserUserIdOrderBySubmissionDateDesc(Long userId);
}