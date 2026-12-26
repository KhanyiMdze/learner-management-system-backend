package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.Announcement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface AnnouncementRepository extends JpaRepository<Announcement, Long> {

    List<Announcement> findBySchoolIdOrderByPublishDateDesc(Long schoolId);

    @Query("""
            SELECT a FROM Announcement a
            WHERE a.school.id = :schoolId
              AND (a.expiryDate IS NULL OR a.expiryDate >= :today)
            ORDER BY a.publishDate DESC
            """)
    List<Announcement> findActiveBySchoolId(
            @Param("schoolId") Long schoolId,
            @Param("today") LocalDate today
    );
}