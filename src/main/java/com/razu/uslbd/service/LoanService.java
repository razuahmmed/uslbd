package com.razu.uslbd.service;

import com.razu.uslbd.dto.LoanSummary;
import com.razu.uslbd.enity.Loan;
import com.razu.uslbd.enums.LoanStatus;
import com.razu.uslbd.requst.LoanReq;
import org.springframework.data.domain.Page;

public interface LoanService {
    Loan createLoan(LoanReq loan);

    Page<Loan> listLoan(int page, int size, LoanStatus status);

    LoanSummary summaryLoan(Long loanId);

    Loan defaultedLoan(Long loanId);
}