package com.razu.uslbd.enity;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.razu.uslbd.enums.LoanStatus;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String customerName;

    @Column(precision = 19, scale = 2)
    private BigDecimal principalAmount;

    @Column(precision = 5, scale = 2)
    private BigDecimal interestRate;

    private Integer tenureMonths;

    @Enumerated(EnumType.STRING)
    private LoanStatus status;

    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MMM-yyyy", locale = "en")
    private LocalDateTime createdDate;

    private LocalDateTime updatedDate;

    @Column(precision = 19, scale = 2)
    private BigDecimal totalInterest;

    @Column(precision = 19, scale = 2)
    private BigDecimal totalExpectedAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal expectedEmiAmount;

    @Column(precision = 19, scale = 2)
    private BigDecimal remainingBalance;
}