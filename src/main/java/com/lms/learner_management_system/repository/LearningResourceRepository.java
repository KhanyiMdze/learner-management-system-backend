package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.LearningResource;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LearningResourceRepository extends JpaRepository<LearningResource, Long> {

    @Query("""
            SELECT r FROM LearningResource r
            WHERE (:grade IS NULL OR r.grade = :grade)
              AND (:subject IS NULL OR LOWER(r.subject) = LOWER(:subject))
              AND (:year IS NULL OR r.year = :year)
            ORDER BY r.uploadedAt DESC
            """)
    List<LearningResource> search(
            @Param("grade") Integer grade,
            @Param("subject") String subject,
            @Param("year") Integer year
    );
}