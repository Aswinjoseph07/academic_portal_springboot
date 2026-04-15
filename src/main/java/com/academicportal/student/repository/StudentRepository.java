package com.academicportal.student.repository;

import com.academicportal.auth.model.User;
import com.academicportal.student.model.Student;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findByUserId(Long userId);

    Optional<Student> findByUser(User user);

    Optional<Student> findByRegisterNumber(String registerNumber);

    List<Student> findByAcademicYear(Integer academicYear);

    List<Student> findByNameContainingIgnoreCaseOrRegisterNumberContainingIgnoreCase(String name, String registerNumber);
}

