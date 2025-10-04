package com.prueba.loans_api.dto;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class CreateLoanRequest {
    private Long userId;
    private BigDecimal amount;
    private Integer termMonths;
}
