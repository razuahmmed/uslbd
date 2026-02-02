package com.razu.uslbd.repo;

import com.razu.uslbd.enity.Payment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;

@Repository
public interface PaymentRepo extends JpaRepository<Payment, Long> {
    @Query("select coalesce(sum(p.amountPaid), 0) from Payment p where p.loanId = :loanId")
    BigDecimal sumPaymentsByLoanId(@Param("loanId") Long loanId);
}