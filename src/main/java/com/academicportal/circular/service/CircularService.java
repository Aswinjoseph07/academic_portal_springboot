package com.academicportal.circular.service;

import com.academicportal.circular.dto.CircularRequest;
import com.academicportal.circular.dto.CircularResponse;
import com.academicportal.circular.model.Circular;
import com.academicportal.circular.model.CircularTargetType;
import com.academicportal.circular.repository.CircularRepository;
import com.academicportal.staff.model.Staff;
import com.academicportal.staff.repository.StaffRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CircularService {

    private final CircularRepository circularRepository;
    private final StaffRepository staffRepository;
    private final StudentRepository studentRepository;

    public CircularService(CircularRepository circularRepository,
                           StaffRepository staffRepository,
                           StudentRepository studentRepository) {
        this.circularRepository = circularRepository;
        this.staffRepository = staffRepository;
        this.studentRepository = studentRepository;
    }

    @Transactional
    public CircularResponse createCircular(CircularRequest request, Long staffUserId) {
        Staff staff = staffRepository.findByUserId(staffUserId)
                .orElseThrow(() -> new IllegalArgumentException("Staff not found"));

        Circular circular = new Circular();
        circular.setTitle(request.getTitle());
        circular.setContent(request.getContent());
        circular.setTargetType(request.getTargetType());
        if (request.getTargetType() == CircularTargetType.STUDENT && request.getTargetStudentId() != null) {
            Student student = studentRepository.findById(request.getTargetStudentId())
                    .orElseThrow(() -> new IllegalArgumentException("Student not found"));
            circular.setTargetStudent(student);
        } else if (request.getTargetType() == CircularTargetType.YEAR && request.getTargetYear() != null) {
            circular.setTargetYear(request.getTargetYear());
        }
        circular.setCreatedAt(Instant.now());
        circular.setCreatedBy(staff);
        circular.setPublished(false);

        return toResponse(circularRepository.save(circular));
    }

    @Transactional
    public CircularResponse updateCircular(Long id, CircularRequest request) {
        Circular circular = circularRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Circular not found"));

        circular.setTitle(request.getTitle());
        circular.setContent(request.getContent());
        circular.setTargetType(request.getTargetType());
        circular.setTargetStudent(null);
        circular.setTargetYear(null);
        if (request.getTargetType() == CircularTargetType.STUDENT && request.getTargetStudentId() != null) {
            Student student = studentRepository.findById(request.getTargetStudentId())
                    .orElseThrow(() -> new IllegalArgumentException("Student not found"));
            circular.setTargetStudent(student);
        } else if (request.getTargetType() == CircularTargetType.YEAR && request.getTargetYear() != null) {
            circular.setTargetYear(request.getTargetYear());
        }

        return toResponse(circularRepository.save(circular));
    }

    @Transactional
    public void deleteCircular(Long id) {
        circularRepository.deleteById(id);
    }

    @Transactional
    public CircularResponse publish(Long id) {
        Circular circular = circularRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Circular not found"));
        circular.setPublished(true);
        return toResponse(circularRepository.save(circular));
    }

    @Transactional(readOnly = true)
    public List<CircularResponse> listAll() {
        return circularRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<CircularResponse> listForStudent(Long studentId, Integer year) {
        return circularRepository.findForStudent(studentId, year).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private CircularResponse toResponse(Circular circular) {
        Long targetStudentId = Optional.ofNullable(circular.getTargetStudent())
                .map(Student::getId)
                .orElse(null);

        return CircularResponse.builder()
                .id(circular.getId())
                .title(circular.getTitle())
                .content(circular.getContent())
                .targetType(circular.getTargetType())
                .targetStudentId(targetStudentId)
                .targetYear(circular.getTargetYear())
                .createdAt(circular.getCreatedAt())
                .published(circular.isPublished())
                .build();
    }
}

