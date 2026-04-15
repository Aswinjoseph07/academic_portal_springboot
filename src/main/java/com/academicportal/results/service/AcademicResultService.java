package com.academicportal.results.service;

import com.academicportal.auth.model.User;
import com.academicportal.auth.repository.UserRepository;
import com.academicportal.results.dto.AcademicResultRequestDTO;
import com.academicportal.results.dto.AcademicResultDTO;
import com.academicportal.results.dto.AcademicResultItemDTO;
import com.academicportal.results.models.AcademicResult;
import com.academicportal.results.models.AcademicResultItem;
import com.academicportal.results.repository.AcademicResultRepository;
import com.academicportal.student.model.Student;
import com.academicportal.student.repository.StudentRepository;
import com.academicportal.subject.model.Subject;
import com.academicportal.subject.repository.SubjectRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class AcademicResultService {

    private final AcademicResultRepository resultRepo;
    private final StudentRepository studentRepo;
    private final SubjectRepository subjectRepo;
    private final UserRepository userRepo;

    public double getGradePoint(String grade) {
        return switch (grade) {
            case "O" -> 10;
            case "A+" -> 9;
            case "A" -> 8;
            case "B+" -> 7;
            case "B" -> 6;
            case "U" -> 0;
            default -> 0;
        };
    }

    @Transactional
    public AcademicResult save(AcademicResultRequestDTO dto) {

        Student student = studentRepo.findById(dto.getStudentId())
                .orElseThrow(() -> new RuntimeException("Student not found"));

        AcademicResult result = resultRepo
                .findByStudentIdAndSemester(student.getId(), dto.getSemester())
                .orElseGet(AcademicResult::new);

        result.setStudent(student);
        result.setYear(dto.getYear());
        result.setSemester(dto.getSemester());

        if (result.getId() == null) {
            result.setCreatedAt(LocalDateTime.now());
        } else {
            result.getItems().clear(); // important to avoid duplicates
        }

        List<AcademicResultItem> items = new ArrayList<>();

        Float totalPoints = (float)0;
        Float totalCredits = (float) 0;
        boolean isFail = false;

        for (var itemDTO : dto.getItems()) {

            AcademicResultItem item = new AcademicResultItem();

            if (itemDTO.getSubjectId() != null) {
                Subject sub = subjectRepo.findById(itemDTO.getSubjectId()).orElseThrow();
                item.setSubject(sub);
                item.setSubjectCode(sub.getCode());
                item.setSubjectName(sub.getName());
                item.setCredits(sub.getCredits());
            } else {
                // Extra subject
                item.setSubjectCode(itemDTO.getSubjectCode());
                item.setSubjectName(itemDTO.getSubjectName());
                item.setCredits(itemDTO.getCredits());
                item.setIsExtra(true);
            }

            double gp = getGradePoint(itemDTO.getGrade());

            item.setGrade(itemDTO.getGrade());
            item.setGradePoints((float) gp);

            if ("U".equals(itemDTO.getGrade())) {
                isFail = true;
            }

            totalPoints += (float) (gp * item.getCredits());
            totalCredits += item.getCredits();

            item.setResult(result);
            items.add(item);
        }

        result.setItems(items);
        result.setGpa(totalPoints / totalCredits);
        result.setIsFail(isFail);

        return resultRepo.save(result);
    }

    public void publish(Long id) {
        AcademicResult result = resultRepo.findById(id).orElseThrow();
        result.setPublished(true);
        resultRepo.save(result);
    }

    public List<AcademicResultDTO> getStudentResultsByUsername(String username) {

        User user = userRepo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        Student student = studentRepo.findByUser(user)
                .orElseThrow(() -> new RuntimeException("Student not found"));

        List<AcademicResult> results = resultRepo.findByStudentId(student.getId());

        return results.stream().map(result -> {

            List<AcademicResultItemDTO> items = result.getItems().stream()
                    .map(item -> AcademicResultItemDTO.builder()
                            .subjectCode(item.getSubjectCode())
                            .subjectName(item.getSubjectName())
                            .credits(item.getCredits())
                            .grade(item.getGrade())
                            .build()
                    ).collect(Collectors.toList());

            return AcademicResultDTO.builder()
                    .semester(result.getSemester())
                    .gpa(result.getGpa())
                    .items(items)
                    .build();

        }).collect(Collectors.toList());
    }

    public List<AcademicResultDTO> getByStudentId(Long studentId) {

        List<AcademicResult> results = resultRepo.findByStudentId(studentId);

        return results.stream().map(result -> {

            List<AcademicResultItemDTO> items = result.getItems().stream()
                    .map(item -> AcademicResultItemDTO.builder()
                            .subjectCode(item.getSubjectCode())
                            .subjectName(item.getSubjectName())
                            .credits(item.getCredits())
                            .grade(item.getGrade())
                            .build()
                    ).toList();

            return AcademicResultDTO.builder()
                    .semester(result.getSemester())
                    .gpa(result.getGpa())
                    .items(items)
                    .build();

        }).toList();
    }


    public List<AcademicResult> filter(Long studentId, String year, Integer sem) {
        return resultRepo.findByStudentIdAndYearAndSemester(studentId, year, sem);
    }
}
