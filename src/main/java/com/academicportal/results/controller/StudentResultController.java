package com.academicportal.results.controller;

import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.results.dto.AcademicResultDTO;
import com.academicportal.results.models.AcademicResult;
import com.academicportal.results.models.InternalResult;
import com.academicportal.results.repository.AcademicResultRepository;
import com.academicportal.results.service.AcademicResultService;
import com.academicportal.results.service.InternalResultService;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/student")
@RequiredArgsConstructor
public class StudentResultController {

    private final AcademicResultRepository studentRepo;
    private final UserRepository useRepo;
    private final StudentRepository stuRepo;
    private final AcademicResultService academicService;
    private final InternalResultService internalService;

    @PreAuthorize("hasRole('STUDENT')")
    @GetMapping("/academic-results/me")
    public List<AcademicResultDTO> getMyResults(Authentication auth) {

        String username = auth.getName();

        return academicService.getStudentResultsByUsername(username);
    }

    @GetMapping("/academic-results/filter")
    @PreAuthorize("hasRole('STUDENT')")
    public List<AcademicResult> filterAcademic(
            Authentication auth,
            @RequestParam String year,
            @RequestParam Integer semester) {

        String username = auth.getName();

        User user = useRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Student student = stuRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return academicService.filter(student.getId(), year, semester);
    }

    @GetMapping("/internal-results/me")
    @PreAuthorize("hasRole('STUDENT')")
    public List<InternalResult> getMyInternal(Authentication auth) {

        String username = auth.getName();

        User user = useRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Student student = stuRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        return internalService.getByStudent(student.getId());
    }}
