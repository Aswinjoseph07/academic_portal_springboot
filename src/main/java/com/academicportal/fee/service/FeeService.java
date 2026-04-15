package com.academicportal.fee.service;

import com.academicportal.fee.dto.FeeRequest;
import com.academicportal.fee.dto.FeeResponse;
import com.academicportal.fee.model.FeeRecord;
import com.academicportal.fee.repository.FeeRecordRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.Instant;

@Service
public class FeeService {

    private final FeeRecordRepository feeRecordRepository;
    private final StudentRepository studentRepository;

    public FeeService(FeeRecordRepository feeRecordRepository,
                      StudentRepository studentRepository) {
        this.feeRecordRepository = feeRecordRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public FeeResponse createOrUpdateForStudent(Long studentId, FeeRequest request) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new IllegalArgumentException("Student not found"));

        FeeRecord record = feeRecordRepository.findByStudentId(studentId)
                .orElse(FeeRecord.builder().student(student).build());

        record.setTotalFee(request.getTotalFee());
        record.setPaidFee(request.getPaidFee());
        BigDecimal balance = request.getTotalFee().subtract(request.getPaidFee());
        if (balance.compareTo(BigDecimal.ZERO) < 0) {
            balance = BigDecimal.ZERO;
        }
        record.setBalanceFee(balance);
        record.setLastUpdated(Instant.now());

        feeRecordRepository.save(record);

        return toResponse(record);
    }

    @Transactional(readOnly = true)
    public FeeResponse getForStudent(Long studentId) {
        FeeRecord record = feeRecordRepository.findByStudentId(studentId).orElse(null);
        if (record == null) {
            return FeeResponse.builder()
                    .totalFee(BigDecimal.ZERO)
                    .paidFee(BigDecimal.ZERO)
                    .balanceFee(BigDecimal.ZERO)
                    .build();
        }
        return toResponse(record);
    }

    private FeeResponse toResponse(FeeRecord record) {
        return FeeResponse.builder()
                .totalFee(record.getTotalFee())
                .paidFee(record.getPaidFee())
                .balanceFee(record.getBalanceFee())
                .build();
    }
}

