package com.academicportal.results.service;


import com.academicportal.results.dto.InternalResultDTO;
import com.academicportal.results.models.AcademicResult;
import com.academicportal.results.models.InternalResult;
import com.academicportal.results.repository.InternalResultRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class InternalResultService {

    private final InternalResultRepository repo;
    private final StudentRepository studentRepo;

    public InternalResult save(InternalResultDTO dto) {

        Student student = studentRepo.findById(dto.getStudentId())
                .orElseThrow();

        InternalResult r = new InternalResult();
        r.setStudent(student);
        r.setYear(dto.getYear());
        r.setSemester(dto.getSemester());
        r.setSubjectCode(dto.getSubjectCode());
        r.setSubjectName(dto.getSubjectName());
        r.setMarksObtained(dto.getMarksObtained());
        r.setTotalMarks(dto.getTotalMarks());
        r.setTestName(dto.getTestName());

        return repo.save(r);
    }

    public List<InternalResult> filter(Long studentId, String year, Integer sem) {
        return repo.findByStudentIdAndYearAndSemester(studentId, year, sem);
    }

    public List<InternalResult> getByStudent(Long studentId) {
        return repo.findByStudentId(studentId);

    }

    public List<InternalResultDTO> getByStudentId(Long studentId) {

        List<InternalResult> results = repo.findByStudentId(studentId);

        return results.stream().map(result -> {

            InternalResultDTO dto = new InternalResultDTO();

            dto.setStudentId(result.getStudent().getId());
            dto.setYear(result.getYear());
            dto.setSemester(result.getSemester());

            dto.setSubjectCode(result.getSubjectCode());
            dto.setSubjectName(result.getSubjectName());

            dto.setMarksObtained(result.getMarksObtained());
            dto.setTotalMarks(result.getTotalMarks());

            dto.setTestName(result.getTestName());

            return dto;

        }).toList();
    }
}
