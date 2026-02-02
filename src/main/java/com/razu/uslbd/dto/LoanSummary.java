package com.razu.uslbd.dto;

import com.razu.uslbd.enity.Loan;
import com.razu.uslbd.enums.LoanStatus;
import lombok.Builder;
import lombok.Data;

import java.math.BigDecimal;

/**
 * @author razu ahmmed
 */

@Data
@Builder
public class LoanSummary {
    private Loan loan;
    private BigDecimal totalPaid;
    private BigDecimal remainingBalance;
    private LoanStatus status;
}