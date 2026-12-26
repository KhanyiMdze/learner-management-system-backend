package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.DownloadEvent;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DownloadEventRepository extends JpaRepository<DownloadEvent, Long> {
}