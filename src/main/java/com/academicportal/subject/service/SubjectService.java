package com.academicportal.subject.service;

import com.academicportal.subject.model.Subject;
import com.academicportal.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SubjectService {

    private final SubjectRepository subjectRepository;

    public List<Subject> getSubjects(String department, Integer year) {
        return subjectRepository.findByDepartmentAndYear(department, year);
    }
}