package com.razu.uslbd.enity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long loanId;

    @Column(precision = 19, scale = 2)
    private BigDecimal amountPaid;

    private LocalDate paymentDate;

    private LocalDateTime insertDate;
}