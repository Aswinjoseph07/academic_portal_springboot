package com.academicportal.results.models;

import com.academicportal.student.model.Student;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "academic_results",
        uniqueConstraints = @UniqueConstraint(columnNames = {"student_id","semester"}))
@Getter
@Setter

public class AcademicResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String year;
    private Integer semester;

    private Float gpa;
    private Boolean isFail = false;
    private Boolean published = false;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @ManyToOne
    @JoinColumn(name = "student_id")
    @JsonIgnore
    private Student student;

    @OneToMany(mappedBy = "result", cascade = CascadeType.ALL)
    @JsonManagedReference
    @JsonIgnore
    private List<AcademicResultItem> items;
}
