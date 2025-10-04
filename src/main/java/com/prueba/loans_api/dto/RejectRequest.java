package com.prueba.loans_api.dto;

import lombok.Data;

@Data
public class RejectRequest {
    private Long approverId;
    private String reason;
}
