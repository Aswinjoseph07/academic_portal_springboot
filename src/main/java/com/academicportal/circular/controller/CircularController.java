package com.academicportal.circular.controller;

import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.circular.dto.CircularRequest;
import com.academicportal.circular.dto.CircularResponse;
import com.academicportal.circular.service.CircularService;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/circulars")
public class CircularController {

    private final CircularService circularService;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public CircularController(CircularService circularService,
                              UserRepository userRepository,
                              StudentRepository studentRepository) {
        this.circularService = circularService;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping
    public ResponseEntity<CircularResponse> create(Authentication authentication,
                                                   @Valid @RequestBody CircularRequest request) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        return ResponseEntity.ok(circularService.createCircular(request, user.getId()));
    }

    @PreAuthorize("hasRole('STAFF')")
    @PutMapping("/{id}")
    public ResponseEntity<CircularResponse> update(@PathVariable Long id,
                                                   @Valid @RequestBody CircularRequest request) {
        return ResponseEntity.ok(circularService.updateCircular(id, request));
    }

    @PreAuthorize("hasRole('STAFF')")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        circularService.deleteCircular(id);
        return ResponseEntity.noContent().build();
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping("/{id}/publish")
    public ResponseEntity<CircularResponse> publish(@PathVariable Long id) {
        return ResponseEntity.ok(circularService.publish(id));
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping
    public ResponseEntity<List<CircularResponse>> listAll() {
        return ResponseEntity.ok(circularService.listAll());
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public ResponseEntity<List<CircularResponse>> myCirculars(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Student student = studentRepository.findByUserId(user.getId()).orElseThrow();
        return ResponseEntity.ok(circularService.listForStudent(student.getId(), student.getAcademicYear()));
    }
}

