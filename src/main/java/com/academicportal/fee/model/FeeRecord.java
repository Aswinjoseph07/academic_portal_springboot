package com.academicportal.fee.model;

import com.academicportal.student.model.Student;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.Instant;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Entity
@Table(name = "fee_records")
public class FeeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(optional = false)
    @JoinColumn(name = "student_id", nullable = false, unique = true)
    private Student student;

    @Column(name = "total_fee", nullable = false)
    private BigDecimal totalFee;

    @Column(name = "paid_fee", nullable = false)
    private BigDecimal paidFee;

    @Column(name = "balance_fee", nullable = false)
    private BigDecimal balanceFee;

    @Column(name = "last_updated", nullable = false)
    private Instant lastUpdated;
}

