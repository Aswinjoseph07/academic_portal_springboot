package com.academicportal.fee.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;

@Getter
@Setter
public class FeeRequest {

    @NotNull
    private BigDecimal totalFee;

    @NotNull
    private BigDecimal paidFee;
}

