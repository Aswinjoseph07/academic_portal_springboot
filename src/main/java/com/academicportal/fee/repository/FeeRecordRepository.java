package com.academicportal.fee.repository;

import com.academicportal.fee.model.FeeRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface FeeRecordRepository extends JpaRepository<FeeRecord, Long> {

    Optional<FeeRecord> findByStudentId(Long studentId);
}

