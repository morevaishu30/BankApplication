package com.bank.bankapplication.service.Impl;

import com.bank.bankapplication.dto.Request.CreateAccountRequest;
import com.bank.bankapplication.dto.Request.DepositRequest;
import com.bank.bankapplication.dto.Response.BankAccountResponse;
import com.bank.bankapplication.dto.Response.TransactionResponse;
import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.entity.BankAccount;
import com.bank.bankapplication.entity.Transaction;
import com.bank.bankapplication.entity.UserRegistration;
import com.bank.bankapplication.exception.AccountInactiveException;
import com.bank.bankapplication.exception.AccountNotFoundException;
import com.bank.bankapplication.exception.InvalidAmountException;
import com.bank.bankapplication.exception.UnauthorizedAccountAccessException;
import com.bank.bankapplication.kafka.TransactionEventProducer;
import com.bank.bankapplication.repository.BankAccountRepository;
import com.bank.bankapplication.repository.TransactionRepository;
import com.bank.bankapplication.repository.UserRepository;
import com.bank.bankapplication.service.BankAccountService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Random;
import java.util.UUID;

@Service
public class BankAccountServiceImpl implements BankAccountService {
    private final BankAccountRepository bankAccountRepository;
    private final UserRepository userRepository;
    private final TransactionRepository transactionRepository;
    private final TransactionEventProducer transactionEventProducer;

    @Autowired
    public BankAccountServiceImpl(
            BankAccountRepository bankAccountRepository,
            UserRepository userRepository,
            TransactionRepository transactionRepository,
            TransactionEventProducer transactionEventProducer
    ) {
        this.bankAccountRepository = bankAccountRepository;
        this.userRepository = userRepository;
        this.transactionRepository = transactionRepository;
        this.transactionEventProducer = transactionEventProducer;
    }

    @Override
    public BankAccountResponse createAccount(
            CreateAccountRequest request,
            String email
    ) {

        // Find logged-in customer
        UserRegistration user = userRepository
                .findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        // Validate account type
        String accountType = request.getAccountType().toUpperCase();

        if (!accountType.equals("SAVINGS")
                && !accountType.equals("CURRENT")) {

            throw new RuntimeException(
                    "Account type must be SAVINGS or CURRENT"
            );
        }

        // Generate unique account number
        String accountNumber = generateAccountNumber();

        // Create account
        BankAccount bankAccount = BankAccount.builder()
                .accountNumber(accountNumber)
                .accountType(accountType)
                .balance(request.getInitialDeposit())
                .status("ACTIVE")
                .createdAt(LocalDateTime.now())
                .updatedAt(LocalDateTime.now())
                .user(user)
                .build();

        // Save account
        BankAccount savedAccount =
                bankAccountRepository.save(bankAccount);

        // Return response
        return BankAccountResponse.builder()
                .message("Bank account created successfully")
                .accountId(savedAccount.getId())
                .accountNumber(savedAccount.getAccountNumber())
                .accountType(savedAccount.getAccountType())
                .balance(savedAccount.getBalance())
                .status(savedAccount.getStatus())
                .createdAt(savedAccount.getCreatedAt())
                .build();
    }

    private String generateAccountNumber() {

        Random random = new Random();

        String accountNumber;

        do {
            accountNumber = "1000"
                    + String.format(
                    "%08d",
                    random.nextInt(100000000)
            );

        } while (
                bankAccountRepository
                        .existsByAccountNumber(accountNumber)
        );

        return accountNumber;
    }

    @Override
    @Transactional
    public TransactionResponse deposit(Long accountId, DepositRequest request, String email) {
        // 1. Validate deposit amount
        if (request.getAmount() == null || request.getAmount().compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException("Deposit amount must be greater than zero");
        }

        // 2. Retrieve authenticated customer
        UserRegistration user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        // 3. Retrieve bank account
        BankAccount account = bankAccountRepository
                .findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + accountId));

        // 4. Verify account ownership
        if (account.getUser() == null || !account.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedAccountAccessException("Unauthorized: You can deposit money only into your own account");
        }

        // 5. Verify account is active
        if (!"ACTIVE".equalsIgnoreCase(account.getStatus())) {
            throw new AccountInactiveException("Account is not active. Deposit rejected");
        }

        // 6. Update account balance
        BigDecimal newBalance = account.getBalance().add(request.getAmount());
        account.setBalance(newBalance);
        account.setUpdatedAt(LocalDateTime.now());
        BankAccount updatedAccount = bankAccountRepository.save(account);

        // 7. Record transaction details
        String transactionRef = "TXN" + System.currentTimeMillis() + String.format("%04d", new Random().nextInt(10000));
        Transaction transaction = Transaction.builder()
                .transactionReference(transactionRef)
                .account(updatedAccount)
                .transactionType("DEPOSIT")
                .amount(request.getAmount())
                .balanceAfterTransaction(newBalance)
                .description(request.getDescription() != null && !request.getDescription().isBlank()
                        ? request.getDescription()
                        : "Account Deposit")
                .status("SUCCESS")
                .createdAt(LocalDateTime.now())
                .build();

        Transaction savedTransaction = transactionRepository.save(transaction);

        // 8. Publish Kafka event asynchronously
        TransactionEvent event = TransactionEvent.builder()
                .eventId(UUID.randomUUID().toString())
                .eventType("DEPOSIT_COMPLETED")
                .transactionReference(savedTransaction.getTransactionReference())
                .accountId(updatedAccount.getId())
                .accountNumber(updatedAccount.getAccountNumber())
                .customerEmail(user.getEmail())
                .customerName(user.getFirstName() + " " + user.getLastName())
                .amount(request.getAmount())
                .balanceAfterTransaction(newBalance)
                .status(savedTransaction.getStatus())
                .description(savedTransaction.getDescription())
                .timestamp(savedTransaction.getCreatedAt())
                .build();

        transactionEventProducer.publishTransactionEvent(event);

        // 9. Build and return response
        return TransactionResponse.builder()
                .message("Deposit completed successfully")
                .transactionId(savedTransaction.getId())
                .transactionReference(savedTransaction.getTransactionReference())
                .accountId(updatedAccount.getId())
                .accountNumber(updatedAccount.getAccountNumber())
                .transactionType(savedTransaction.getTransactionType())
                .amount(savedTransaction.getAmount())
                .currentBalance(newBalance)
                .status(savedTransaction.getStatus())
                .timestamp(savedTransaction.getCreatedAt())
                .build();
    }

    @Override
    public List<BankAccountResponse> getAccounts(String email) {
        List<BankAccount> accounts = bankAccountRepository.findByUserEmail(email);
        return accounts.stream()
                .map(acc -> BankAccountResponse.builder()
                        .message("Account retrieved successfully")
                        .accountId(acc.getId())
                        .accountNumber(acc.getAccountNumber())
                        .accountType(acc.getAccountType())
                        .balance(acc.getBalance())
                        .status(acc.getStatus())
                        .createdAt(acc.getCreatedAt())
                        .build())
                .toList();
    }

    @Override
    public List<TransactionResponse> getAccountTransactions(Long accountId, String email) {
        UserRegistration user = userRepository
                .findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        BankAccount account = bankAccountRepository
                .findById(accountId)
                .orElseThrow(() -> new AccountNotFoundException("Account not found with ID: " + accountId));

        if (account.getUser() == null || !account.getUser().getId().equals(user.getId())) {
            throw new UnauthorizedAccountAccessException("Unauthorized: You can view transactions only for your own account");
        }

        List<Transaction> transactions = transactionRepository.findByAccountIdOrderByCreatedAtDesc(accountId);
        return transactions.stream()
                .map(t -> TransactionResponse.builder()
                        .message("Transaction record")
                        .transactionId(t.getId())
                        .transactionReference(t.getTransactionReference())
                        .accountId(account.getId())
                        .accountNumber(account.getAccountNumber())
                        .transactionType(t.getTransactionType())
                        .amount(t.getAmount())
                        .currentBalance(t.getBalanceAfterTransaction())
                        .status(t.getStatus())
                        .timestamp(t.getCreatedAt())
                        .build())
                .toList();
    }
}

