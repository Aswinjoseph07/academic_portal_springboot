package com.academicportal.results.models;

import com.academicportal.subject.model.Subject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Entity
@Table(name = "academic_result_items")
@Getter @Setter
public class AcademicResultItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "subject_id")
    private Subject subject;

    private String subjectCode;
    private String subjectName;
    private Integer credits;

    private String grade;
    private Float gradePoints;

    private Boolean isExtra = false;

    @ManyToOne
    @JoinColumn(name = "result_id")
    @JsonManagedReference
    @JsonIgnore
    private AcademicResult result;
}
