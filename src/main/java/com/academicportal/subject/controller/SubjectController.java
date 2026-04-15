package com.academicportal.subject.controller;

import com.academicportal.subject.model.Subject;
import com.academicportal.subject.service.SubjectService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/subjects")
@RequiredArgsConstructor
public class SubjectController {

    private final SubjectService subjectService;

    @GetMapping
    public List<Subject> getSubjects(
            @RequestParam String department,
            @RequestParam Integer year
    ) {
        return subjectService.getSubjects(department, year);
    }
}
