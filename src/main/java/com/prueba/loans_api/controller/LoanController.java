package com.prueba.loans_api.controller;

import com.prueba.loans_api.dto.*;
import com.prueba.loans_api.domain.Loan;
import com.prueba.loans_api.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/loans")
@RequiredArgsConstructor
public class LoanController {

    private final LoanService loanService;

    @PostMapping
    public ResponseEntity<LoanDto> createLoan(@RequestBody CreateLoanRequest request) {
        Loan loan = loanService.createLoan(request.getUserId(), request.getAmount(), request.getTermMonths());
        return ResponseEntity.status(HttpStatus.CREATED).body(toDto(loan));
    }

    @GetMapping
    public List<LoanDto> getLoans(@RequestParam(required = false) Long userId) {
        List<Loan> loans = (userId == null) ? loanService.getPendingLoans() : loanService.getLoansByUser(userId);
        return loans.stream().map(this::toDto).collect(Collectors.toList());
    }

    @PostMapping("/{id}/approve")
    public LoanDto approve(@PathVariable Long id, @RequestBody ApproveRequest req) {
        Loan loan = loanService.approveLoan(id, req.getApproverId());
        return toDto(loan);
    }

    @PostMapping("/{id}/reject")
    public LoanDto reject(@PathVariable Long id, @RequestBody RejectRequest req) {
        Loan loan = loanService.rejectLoan(id, req.getApproverId(), req.getReason());
        return toDto(loan);
    }

    private LoanDto toDto(Loan loan) {
        return LoanDto.builder()
                .id(loan.getId())
                .userId(loan.getUser() != null ? loan.getUser().getId() : null)
                .userEmail(loan.getUser() != null ? loan.getUser().getEmail() : null)
                .amount(loan.getAmount())
                .termMonths(loan.getTermMonths())
                .status(loan.getStatus().name())
                .requestedAt(loan.getRequestedAt())
                .approvedAt(loan.getApprovedAt())
                .approvedBy(loan.getApprovedBy())
                .rejectionReason(loan.getRejectionReason())
                .build();
    }
}
