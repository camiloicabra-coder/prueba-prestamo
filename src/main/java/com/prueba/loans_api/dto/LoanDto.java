package com.prueba.loans_api.dto;

import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;
import java.time.Instant;

@Data
@Builder
public class LoanDto {
    private Long id;
    private Long userId;
    private String userEmail;
    private BigDecimal amount;
    private Integer termMonths;
    private String status;
    private Instant requestedAt;
    private Instant approvedAt;
    private Long approvedBy;
    private String rejectionReason;
}
