package com.razu.uslbd.service.impl;

import com.razu.uslbd.dto.LoanSummary;
import com.razu.uslbd.enity.Loan;
import com.razu.uslbd.enums.LoanStatus;
import com.razu.uslbd.exception.NotFoundException;
import com.razu.uslbd.repo.LoanRepo;
import com.razu.uslbd.repo.PaymentRepo;
import com.razu.uslbd.requst.LoanReq;
import com.razu.uslbd.service.LoanService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Service("loanService")
public class LoanServiceImpl implements LoanService {

    private final static Logger logger = LoggerFactory.getLogger(LoanServiceImpl.class);
    private final LoanRepo loanRepo;
    private final PaymentRepo paymentRepo;

    @Transactional
    @Override
    public Loan createLoan(LoanReq req) {
        BigDecimal principal = req.getPrincipalAmount();
        BigDecimal interest = principal.multiply(req.getInterestRate()).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
        BigDecimal totalExpected = principal.add(interest);
        BigDecimal expectedEmi = totalExpected.divide(BigDecimal.valueOf(req.getTenureMonths()), 2, RoundingMode.HALF_UP);

        var loan = Loan.builder()
                .customerName(req.getCustomerName())
                .principalAmount(req.getPrincipalAmount())
                .interestRate(req.getInterestRate())
                .tenureMonths(req.getTenureMonths())
                .status(LoanStatus.ACTIVE)
                .createdDate(LocalDateTime.now())
                .totalInterest(interest)
                .totalExpectedAmount(totalExpected)
                .expectedEmiAmount(expectedEmi)
                .remainingBalance(totalExpected)
                .build();
        try {
            return loanRepo.save(loan);
        } catch (Exception e) {
            logger.error("Loan failed!", e);
        }

        throw new NotFoundException("Loan not created!");
    }

    @Override
    public Page<Loan> listLoan(int page, int size, LoanStatus status) {
        Pageable pageable = PageRequest.of(page, size, Sort.by("createdDate").descending());
        if (status != null) {
            return loanRepo.findByStatus(status, pageable);
        } else {
            return loanRepo.findAll(pageable);
        }
    }

    @Override
    public LoanSummary summaryLoan(Long loanId) {
        var loan = loanRepo.findById(loanId).orElseThrow(() -> new NotFoundException("Loan not found"));
        BigDecimal totalPaid = paymentRepo.sumPaymentsByLoanId(loanId);
        return LoanSummary.builder()
                .loan(loan)
                .totalPaid(totalPaid)
                .remainingBalance(loan.getRemainingBalance())
                .status(loan.getStatus())
                .build();
    }

    @Override
    public Loan defaultedLoan(Long loanId) {
        var loan = loanRepo.findById(loanId).orElseThrow(() -> new NotFoundException("Loan not found"));
        if (!LoanStatus.ACTIVE.equals(loan.getStatus())) {
            throw new NotFoundException("Loan is not active!");
        }
        loan.setStatus(LoanStatus.DEFAULTED);
        return loanRepo.saveAndFlush(loan);
    }
}