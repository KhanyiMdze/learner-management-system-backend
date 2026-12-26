package com.lms.learner_management_system.repository;

import com.lms.learner_management_system.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {

    Optional<User> findByUsername(String username);

    Optional<User> findByStudentNumber(String studentNumber);

    List<User> findBySchoolId(Long schoolId);
}