package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.School;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SchoolRepository extends JpaRepository<School, Long> {

    Optional<School> findByCode(String code);

    List<School> findByCircuit(String circuit);

    List<School> findByActiveTrue();
}