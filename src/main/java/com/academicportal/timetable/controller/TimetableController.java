package com.academicportal.timetable.controller;

import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import com.academicportal.timetable.dto.TimetableEntryRequest;
import com.academicportal.timetable.model.TimetableEntry;
import com.academicportal.timetable.service.TimetableService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/timetable")
public class TimetableController {

    private final TimetableService timetableService;
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public TimetableController(TimetableService timetableService,
                               UserRepository userRepository,
                               StudentRepository studentRepository) {
        this.timetableService = timetableService;
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    @PreAuthorize("hasRole('STAFF')")
    @PostMapping
    public ResponseEntity<TimetableEntry> save(@Valid @RequestBody TimetableEntryRequest request) {
        return ResponseEntity.ok(timetableService.saveEntry(request));
    }

    @PreAuthorize("hasRole('STAFF')")
    @GetMapping
    public ResponseEntity<List<TimetableEntry>> list(@RequestParam String department,
                                                     @RequestParam Integer year) {
        return ResponseEntity.ok(timetableService.listForDepartmentYear(department, year));
    }

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/me")
    public ResponseEntity<List<TimetableEntry>> myTimetable(Authentication authentication) {
        String username = authentication.getName();
        User user = userRepository.findByUsername(username).orElseThrow();
        Student student = studentRepository.findByUserId(user.getId()).orElseThrow();
        return ResponseEntity.ok(timetableService.listForDepartmentYear(
                student.getDepartment(), student.getAcademicYear()));
    }
}

