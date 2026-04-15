package com.academicportal.results.repository;

import com.academicportal.results.models.AcademicResult;
import com.academicportal.student.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AcademicResultRepository extends JpaRepository<AcademicResult, Long> {

    List<AcademicResult> findByStudentId(Long studentId);

    Optional<AcademicResult> findByStudentIdAndSemester(Long studentId, Integer semester);

    List<AcademicResult> findByStudentIdAndYearAndSemester(
            Long studentId, String year, Integer semester);
}
