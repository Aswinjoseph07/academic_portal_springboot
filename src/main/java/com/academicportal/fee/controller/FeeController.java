package com.academicportal.fee.controller;

import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.fee.dto.FeeRequest;
import com.academicportal.fee.dto.FeeResponse;
import com.academicportal.fee.service.FeeService;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/fees")
public class FeeController {

    private final FeeService feeService;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public FeeController(FeeService feeService,
                         UserRepository userRepository,
                         StudentRepository studentRepository) {
        this.feeService = feeService;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/{studentId}")
    public ResponseEntity<FeeResponse> createOrUpdate(@PathVariable Long studentId,
                                                      @Valid @RequestBody FeeRequest request) {
        return ResponseEntity.ok(feeService.createOrUpdateForStudent(studentId, request));
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping("/{studentId}")
    public ResponseEntity<FeeResponse> getForStudent(@PathVariable Long studentId) {
        return ResponseEntity.ok(feeService.getForStudent(studentId));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public ResponseEntity<FeeResponse> myFees(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Student student = studentRepository.findByUserId(user.getId()).orElseThrow();
        return ResponseEntity.ok(feeService.getForStudent(student.getId()));
    }
}

