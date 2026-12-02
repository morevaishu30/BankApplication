package com.bank.bankapplication.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class BankAccountResponse {
    private String message;
    private Long accountId;
    private String accountNumber;
    private String accountType;
    private BigDecimal balance;
    private String status;
    private LocalDateTime createdAt;

    public BankAccountResponse() {
    }

    public BankAccountResponse(String message, Long accountId, String accountNumber, String accountType, BigDecimal balance, String status, LocalDateTime createdAt) {
        this.message = message;
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.createdAt = createdAt;
    }

    public static BankAccountResponseBuilder builder() {
        return new BankAccountResponseBuilder();
    }

    public static class BankAccountResponseBuilder {
        private String message;
        private Long accountId;
        private String accountNumber;
        private String accountType;
        private BigDecimal balance;
        private String status;
        private LocalDateTime createdAt;

        public BankAccountResponseBuilder message(String message) { this.message = message; return this; }
        public BankAccountResponseBuilder accountId(Long accountId) { this.accountId = accountId; return this; }
        public BankAccountResponseBuilder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public BankAccountResponseBuilder accountType(String accountType) { this.accountType = accountType; return this; }
        public BankAccountResponseBuilder balance(BigDecimal balance) { this.balance = balance; return this; }
        public BankAccountResponseBuilder status(String status) { this.status = status; return this; }
        public BankAccountResponseBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }

        public BankAccountResponse build() {
            return new BankAccountResponse(message, accountId, accountNumber, accountType, balance, status, createdAt);
        }
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getAccountType() { return accountType; }
    public void setAccountType(String accountType) { this.accountType = accountType; }
    public BigDecimal getBalance() { return balance; }
    public void setBalance(BigDecimal balance) { this.balance = balance; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
