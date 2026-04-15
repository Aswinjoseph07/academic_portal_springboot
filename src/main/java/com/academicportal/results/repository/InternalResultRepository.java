package com.academicportal.results.repository;

import com.academicportal.results.models.AcademicResult;
import com.academicportal.results.models.InternalResult;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface InternalResultRepository extends JpaRepository<InternalResult, Long> {

    List<InternalResult> findByStudentIdAndYearAndSemester(
            Long studentId, String year, Integer semester);

    List<InternalResult> findByStudentId(Long studentId);
}
