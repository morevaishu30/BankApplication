package com.bank.bankapplication.dto.Event;

import com.fasterxml.jackson.annotation.JsonFormat;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public class TransactionEvent implements Serializable {

    private String eventId;
    private String eventType;
    private String transactionReference;
    private Long accountId;
    private String accountNumber;
    private String customerEmail;
    private String customerName;
    private BigDecimal amount;
    private BigDecimal balanceAfterTransaction;
    private String status;
    private String description;

    @JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ss")
    private LocalDateTime timestamp;

    public TransactionEvent() {
    }

    public TransactionEvent(String eventId, String eventType, String transactionReference, Long accountId, String accountNumber, String customerEmail, String customerName, BigDecimal amount, BigDecimal balanceAfterTransaction, String status, String description, LocalDateTime timestamp) {
        this.eventId = eventId;
        this.eventType = eventType;
        this.transactionReference = transactionReference;
        this.accountId = accountId;
        this.accountNumber = accountNumber;
        this.customerEmail = customerEmail;
        this.customerName = customerName;
        this.amount = amount;
        this.balanceAfterTransaction = balanceAfterTransaction;
        this.status = status;
        this.description = description;
        this.timestamp = timestamp;
    }

    public static TransactionEventBuilder builder() {
        return new TransactionEventBuilder();
    }

    public static class TransactionEventBuilder {
        private String eventId;
        private String eventType;
        private String transactionReference;
        private Long accountId;
        private String accountNumber;
        private String customerEmail;
        private String customerName;
        private BigDecimal amount;
        private BigDecimal balanceAfterTransaction;
        private String status;
        private String description;
        private LocalDateTime timestamp;

        public TransactionEventBuilder eventId(String eventId) { this.eventId = eventId; return this; }
        public TransactionEventBuilder eventType(String eventType) { this.eventType = eventType; return this; }
        public TransactionEventBuilder transactionReference(String transactionReference) { this.transactionReference = transactionReference; return this; }
        public TransactionEventBuilder accountId(Long accountId) { this.accountId = accountId; return this; }
        public TransactionEventBuilder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public TransactionEventBuilder customerEmail(String customerEmail) { this.customerEmail = customerEmail; return this; }
        public TransactionEventBuilder customerName(String customerName) { this.customerName = customerName; return this; }
        public TransactionEventBuilder amount(BigDecimal amount) { this.amount = amount; return this; }
        public TransactionEventBuilder balanceAfterTransaction(BigDecimal balanceAfterTransaction) { this.balanceAfterTransaction = balanceAfterTransaction; return this; }
        public TransactionEventBuilder status(String status) { this.status = status; return this; }
        public TransactionEventBuilder description(String description) { this.description = description; return this; }
        public TransactionEventBuilder timestamp(LocalDateTime timestamp) { this.timestamp = timestamp; return this; }

        public TransactionEvent build() {
            return new TransactionEvent(eventId, eventType, transactionReference, accountId, accountNumber, customerEmail, customerName, amount, balanceAfterTransaction, status, description, timestamp);
        }
    }

    public String getEventId() { return eventId; }
    public void setEventId(String eventId) { this.eventId = eventId; }
    public String getEventType() { return eventType; }
    public void setEventType(String eventType) { this.eventType = eventType; }
    public String getTransactionReference() { return transactionReference; }
    public void setTransactionReference(String transactionReference) { this.transactionReference = transactionReference; }
    public Long getAccountId() { return accountId; }
    public void setAccountId(Long accountId) { this.accountId = accountId; }
    public String getAccountNumber() { return accountNumber; }
    public void setAccountNumber(String accountNumber) { this.accountNumber = accountNumber; }
    public String getCustomerEmail() { return customerEmail; }
    public void setCustomerEmail(String customerEmail) { this.customerEmail = customerEmail; }
    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
    public BigDecimal getAmount() { return amount; }
    public void setAmount(BigDecimal amount) { this.amount = amount; }
    public BigDecimal getBalanceAfterTransaction() { return balanceAfterTransaction; }
    public void setBalanceAfterTransaction(BigDecimal balanceAfterTransaction) { this.balanceAfterTransaction = balanceAfterTransaction; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}
