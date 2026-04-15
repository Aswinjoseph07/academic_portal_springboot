package com.academicportal.circular.model;

import com.academicportal.staff.model.Staff;
import com.academicportal.student.model.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "circulars")
public class Circular {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 200)
    private String title;

    @Lob
    @Column(nullable = false)
    private String content;

    @Enumerated(EnumType.STRING)
    @Column(name = "target_type", nullable = false, length = 20)
    private CircularTargetType targetType;

    @ManyToOne
    @JoinColumn(name = "target_student_id")
    private Student targetStudent;

    @Column(name = "target_year")
    private Integer targetYear;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @ManyToOne
    @JoinColumn(name = "created_by_staff_id")
    private Staff createdBy;

    @Column(name = "published", nullable = false)
    private boolean published;
}

