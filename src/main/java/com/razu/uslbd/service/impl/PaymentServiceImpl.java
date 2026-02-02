package com.razu.uslbd.service.impl;

import com.razu.uslbd.enity.Loan;
import com.razu.uslbd.enity.Payment;
import com.razu.uslbd.enums.LoanStatus;
import com.razu.uslbd.exception.NotFoundException;
import com.razu.uslbd.repo.LoanRepo;
import com.razu.uslbd.repo.PaymentRepo;
import com.razu.uslbd.requst.PaymentReq;
import com.razu.uslbd.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@RequiredArgsConstructor
@Service("paymentService")
public class PaymentServiceImpl implements PaymentService {

    private final static Logger logger = LoggerFactory.getLogger(PaymentServiceImpl.class);
    private final PaymentRepo paymentRepo;
    private final LoanRepo loanRepo;

    @Transactional
    @Override
    public Payment payments(PaymentReq req) {
        Loan loan = loanRepo.findById(req.getLoanId()).orElseThrow(() -> new NotFoundException("Loan not found!"));

        if (LoanStatus.CLOSED.equals(loan.getStatus())) {
            throw new NotFoundException("Loan is closed!");
        } else if (req.getAmountPaid().compareTo(loan.getRemainingBalance()) > 0) {
            throw new NotFoundException("Payment amount is greater than loan amount!");
        }

        LocalDate date = LocalDate.parse(req.getPaymentDate(), DateTimeFormatter.ofPattern("dd-MM-yyyy"));

        try {
            var pay = Payment.builder()
                    .loanId(req.getLoanId())
                    .amountPaid(req.getAmountPaid())
                    .paymentDate(date)
                    .insertDate(LocalDateTime.now())
                    .build();
            var pays = paymentRepo.saveAndFlush(pay);

            BigDecimal totalPaid = paymentRepo.sumPaymentsByLoanId(loan.getId());
            BigDecimal remaining = loan.getTotalExpectedAmount().subtract(totalPaid);
            loan.setRemainingBalance(remaining.max(BigDecimal.ZERO));

            if (remaining.compareTo(BigDecimal.ZERO) <= 0) {
                loan.setStatus(LoanStatus.CLOSED);
                loan.setRemainingBalance(BigDecimal.ZERO);
            }

            loan.setUpdatedDate(LocalDateTime.now());
            loanRepo.save(loan);

            return pays;
        } catch (Exception e) {
            logger.error("Payment failed!", e);
        }

        throw new NotFoundException("Payment not success!");
    }
}