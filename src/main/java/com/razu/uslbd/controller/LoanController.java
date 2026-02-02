package com.razu.uslbd.controller;

import com.razu.uslbd.dto.LoanSummary;
import com.razu.uslbd.enity.Loan;
import com.razu.uslbd.enums.LoanStatus;
import com.razu.uslbd.requst.LoanReq;
import com.razu.uslbd.service.LoanService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Tag(name = "LOAN", description = "Loan Api")
@RestController
@RequestMapping("/loans")
public class LoanController {

    private final LoanService loanService;

    public LoanController(LoanService loanService) {
        this.loanService = loanService;
    }

    @PostMapping
    public ResponseEntity<Loan> loanCreate(@RequestBody @Valid LoanReq req) {
        Loan loan = loanService.createLoan(req);
        return ResponseEntity.ok(loan);
    }

    @GetMapping
    public ResponseEntity<Page<Loan>> loanList(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) LoanStatus status
    ) {
        Page<Loan> loans = loanService.listLoan(page, size, status);
        return ResponseEntity.ok(loans);
    }

    @GetMapping("/{loanId}/summary")
    public ResponseEntity<LoanSummary> loanSummary(@PathVariable Long loanId) {
        var summary = loanService.summaryLoan(loanId);
        return ResponseEntity.ok(summary);
    }

    @PatchMapping("/{loanId}/mock-default")
    public ResponseEntity<Loan> mockDefault(@PathVariable("loanId") Long id) {
        Loan loan = loanService.defaultedLoan(id);
        return ResponseEntity.ok(loan);
    }
}