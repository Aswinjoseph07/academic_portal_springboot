package com.academicportal.fee.dto;

import lombok.Builder;
import lombok.Getter;

import java.math.BigDecimal;

@Getter
@Builder
public class FeeResponse {

    private BigDecimal totalFee;
    private BigDecimal paidFee;
    private BigDecimal balanceFee;
}

