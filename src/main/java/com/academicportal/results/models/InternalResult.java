package com.academicportal.results.models;

import com.academicportal.student.model.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "internal_results")
@Getter @Setter
public class InternalResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String year;
    private Integer semester;

    private String subjectCode;
    private String subjectName;

    private Double marksObtained;
    private Double totalMarks;

    private String testName;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore
    private Student student;
}