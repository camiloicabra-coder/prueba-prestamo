package com.prueba.loans_api.service;

import com.prueba.loans_api.domain.Loan;
import com.prueba.loans_api.domain.User;
import com.prueba.loans_api.repository.LoanRepository;
import com.prueba.loans_api.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.time.Instant;
import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class LoanService {

    private final LoanRepository loanRepository;
    private final UserRepository userRepository;

    public Loan createLoan(Long userId, BigDecimal amount, Integer termMonths) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
        Loan loan = Loan.builder()
                .user(user)
                .amount(amount)
                .termMonths(termMonths)
                .status(Loan.Status.PENDING)
                .build();
        return loanRepository.save(loan);
    }

    public List<Loan> getLoansByUser(Long userId) {
        return loanRepository.findByUserId(userId);
    }

    public List<Loan> getPendingLoans() {
        return loanRepository.findByStatus(Loan.Status.PENDING);
    }

    @Transactional
    public Loan approveLoan(Long loanId, Long approverId) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));
        if (loan.getStatus() != Loan.Status.PENDING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan is not pending");
        }
        loan.setStatus(Loan.Status.APPROVED);
        loan.setApprovedBy(approverId);
        loan.setApprovedAt(Instant.now());
        loan.setRejectionReason(null);
        return loanRepository.save(loan);
    }

    @Transactional
    public Loan rejectLoan(Long loanId, Long approverId, String reason) {
        Loan loan = loanRepository.findById(loanId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Loan not found"));
        if (loan.getStatus() != Loan.Status.PENDING) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Loan is not pending");
        }
        loan.setStatus(Loan.Status.REJECTED);
        loan.setApprovedBy(approverId);
        loan.setApprovedAt(Instant.now());
        loan.setRejectionReason(reason);
        return loanRepository.save(loan);
    }
}
