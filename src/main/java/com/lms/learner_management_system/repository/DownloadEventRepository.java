package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.DownloadEvent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DownloadEventRepository extends JpaRepository<DownloadEvent, Long> {

    @Query("""
            SELECT new com.lms.learner_management_system.dto.DownloadsPerSchoolResponse(
                s.id, s.name, COUNT(d)
            )
            FROM DownloadEvent d
            JOIN d.school s
            GROUP BY s.id, s.name
            ORDER BY COUNT(d) DESC
            """)
    List<com.lms.learner_management_system.dto.DownloadsPerSchoolResponse> countDownloadsPerSchool();

    @Query("""
            SELECT new com.lms.learner_management_system.dto.PopularResourceResponse(
                r.id, r.title, r.subject, COUNT(d)
            )
            FROM DownloadEvent d
            JOIN d.resource r
            GROUP BY r.id, r.title, r.subject
            ORDER BY COUNT(d) DESC
            """)
    List<com.lms.learner_management_system.dto.PopularResourceResponse> findPopularResources();

    @Query("""
            SELECT new com.lms.learner_management_system.dto.TeacherEngagementResponse(
                s.id, s.name, COUNT(d)
            )
            FROM DownloadEvent d
            JOIN d.school s
            WHERE d.userRole = com.lms.learner_management_system.security.Role.TEACHER
            GROUP BY s.id, s.name
            ORDER BY COUNT(d) DESC
            """)
    List<com.lms.learner_management_system.dto.TeacherEngagementResponse> findTeacherEngagementBySchool();
}