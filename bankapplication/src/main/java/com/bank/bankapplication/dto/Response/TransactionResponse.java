package com.bank.bankapplication.dto.Response;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionResponse {
    private String message;
    private Long transactionId;
    private String transactionReference;
    private Long accountId;
    private String accountNumber;
    private String transactionType;
    private BigDecimal amount;
    private BigDecimal currentBalance;
    private String status;
    private LocalDateTime timestamp;

    public TransactionResponse() {
    }

    public TransactionResponse(String message, Long transactionId, String transactionReference, Long accountId, String accountNumber, String transactionType, BigDecimal amount, BigDecimal currentBalance, String status, LocalDateTime timestamp) {
        this.message = message;
        this.transactionId = transactionId;
        this.transactionReference = transactionReference;
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;
        this.currentBalance = currentBalance;
        this.status = status;
        this.timestamp = timestamp;
    }

    public static TransactionResponseBuilder builder() {
        return new TransactionResponseBuilder();
    }

    public static class TransactionResponseBuilder {
        private String message;
        private Long transactionId;
        private String transactionReference;
        private Long accountId;
        private String accountNumber;
        private String transactionType;
        private BigDecimal amount;
        private BigDecimal currentBalance;
        private String status;
        private LocalDateTime timestamp;

        public TransactionResponseBuilder message(String message) { this.message = message; return this; }
        public TransactionResponseBuilder transactionId(Long transactionId) { this.transactionId = transactionId; return this; }
        public TransactionResponseBuilder transactionReference(String transactionReference) { this.transactionReference = transactionReference; return this; }
        public TransactionResponseBuilder accountId(Long accountId) { this.accountId = accountId; return this; }
        public TransactionResponseBuilder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public TransactionResponseBuilder transactionType(String transactionType) { this.transactionType = transactionType; return this; }
        public TransactionResponseBuilder amount(BigDecimal amount) { this.amount = amount; return this; }
        public TransactionResponseBuilder currentBalance(BigDecimal currentBalance) { this.currentBalance = currentBalance; return this; }
        public TransactionResponseBuilder status(String status) { this.status = status; return this; }
        public TransactionResponseBuilder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }

        public TransactionResponse build() {
            return new TransactionResponse(message, transactionId, transactionReference, accountId, accountNumber, transactionType, amount, currentBalance, status, timestamp);
        }
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getTransactionId() { return transactionId; }
    public void setTransactionId(Long transactionId) { this.transactionId = transactionId; }
    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }
    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getTransactionType() { return transactionType; }
    public void setTransactionType(String transactionType) { this.transactionType = transactionType; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public BigDecimal getCurrentBalance() { return currentBalance; }
    public void setCurrentBalance(BigDecimal currentBalance) { this.currentBalance = currentBalance; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
