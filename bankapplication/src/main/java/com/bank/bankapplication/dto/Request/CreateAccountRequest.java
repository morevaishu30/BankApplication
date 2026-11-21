package com.bank.bankapplication.dto.Request;

import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;

public class CreateAccountRequest {

    @NotBlank(message = "Account type is required")
    private String accountType;

    @DecimalMin(
            value = "0.00",
            message = "Initial deposit cannot be negative"
    )
    @DecimalMax(
            value = "1000000.00",
            message = "Initial deposit cannot exceed 1000000"
    )
    private BigDecimal initialDeposit;

    public CreateAccountRequest() {
    }

    public CreateAccountRequest(String accountType, BigDecimal initialDeposit) {
        this.accountType = accountType;
        this.initialDeposit = initialDeposit;
    }

    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public BigDecimal getInitialDeposit() { return initialDeposit; }
    public void setInitialDeposit(BigDecimal initialDeposit) { this.initialDeposit = initialDeposit; }
}
