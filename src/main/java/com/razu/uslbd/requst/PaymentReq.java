package com.razu.uslbd.requst;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class PaymentReq {
    @Schema(defaultValue = "null")
    @NotNull(message = "Loan ID is required!")
    private Long loanId;

    @Schema(defaultValue = "0")
    @NotNull(message = "Amount Paid is required!")
    @DecimalMin(value = "1.00", inclusive = false, message = "Amount Paid must be at least 1.00!")
    private BigDecimal amountPaid;

    @Schema(defaultValue = "null")
    @NotBlank(message = "Payment Date is required!")
    private String paymentDate;
}