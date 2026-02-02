package com.razu.uslbd.requst;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class LoanReq {
    @Schema(defaultValue = "null")
    @NotBlank(message = "Customer Name is required!")
    private String customerName;

    @Schema(defaultValue = "0")
    @NotNull(message = "Principal Amount is required!")
    @DecimalMin(value = "1.00", inclusive = false, message = "Principal Amount must be at least 1.00!")
    private BigDecimal principalAmount;

    @Schema(defaultValue = "0")
    @NotNull(message = "Interest Rate is required!")
    @DecimalMin(value = "1.00", inclusive = false, message = "Interest Rate must be at least 1.00!")
    private BigDecimal interestRate;

    @Schema(defaultValue = "0")
    @NotNull(message = "Tenure Months is required!")
    @DecimalMin(value = "1.00", inclusive = false, message = "Tenure Months must be at least 1.00!")
    private Integer tenureMonths;
}