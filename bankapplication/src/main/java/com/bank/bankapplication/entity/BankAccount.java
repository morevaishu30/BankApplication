package com.bank.bankapplication.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "bank_accounts")
public class BankAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "account_number", nullable = false, unique = true)
    private String accountNumber;

    @Column(name = "account_type", nullable = false)
    private String accountType;

    @Column(nullable = false, precision = 15, scale = 2)
    private BigDecimal balance;

    @Column(nullable = false)
    private String status;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private LocalDateTime updatedAt;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", nullable = false)
    private UserRegistration user;

    public BankAccount() {
    }

    public BankAccount(Long id, String accountNumber, String accountType, BigDecimal balance, String status, LocalDateTime createdAt, LocalDateTime updatedAt, UserRegistration user) {
        this.id = id;
        this.accountNumber = accountNumber;
        this.accountType = accountType;
        this.balance = balance;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
        this.user = user;
    }

    public static BankAccountBuilder builder() {
        return new BankAccountBuilder();
    }

    public static class BankAccountBuilder {
        private Long id;
        private String accountNumber;
        private String accountType;
        private BigDecimal balance;
        private String status;
        private LocalDateTime createdAt;
        private LocalDateTime updatedAt;
        private UserRegistration user;

        public BankAccountBuilder id(Long id) { this.id = id; return this; }
        public BankAccountBuilder accountNumber(String accountNumber) { this.accountNumber = accountNumber; return this; }
        public BankAccountBuilder accountType(String accountType) { this.accountType = accountType; return this; }
        public BankAccountBuilder balance(BigDecimal balance) { this.balance = balance; return this; }
        public BankAccountBuilder status(String status) { this.status = status; return this; }
        public BankAccountBuilder createdAt(LocalDateTime createdAt) { this.createdAt = createdAt; return this; }
        public BankAccountBuilder updatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; return this; }
        public BankAccountBuilder user(UserRegistration user) { this.user = user; return this; }

        public BankAccount build() {
            return new BankAccount(id, accountNumber, accountType, balance, status, createdAt, updatedAt, user);
        }
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    public UserRegistration getUser() { return user; }
    public void setUser(UserRegistration user) { this.user = user; }
}
