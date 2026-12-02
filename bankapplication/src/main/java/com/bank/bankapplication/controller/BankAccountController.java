package com.bank.bankapplication.controller;

import com.bank.bankapplication.dto.Request.CreateAccountRequest;
import com.bank.bankapplication.dto.Request.DepositRequest;
import com.bank.bankapplication.dto.Response.BankAccountResponse;
import com.bank.bankapplication.dto.Response.TransactionResponse;
import com.bank.bankapplication.service.BankAccountService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/accounts")
public class BankAccountController {
    private final BankAccountService bankAccountService;

    public BankAccountController(BankAccountService bankAccountService) {
        this.bankAccountService = bankAccountService;
    }

    @PostMapping
    public ResponseEntity<BankAccountResponse> createAccount(@Valid @RequestBody CreateAccountRequest request, Authentication authentication) {

        String email = authentication.getName();

        BankAccountResponse response =
                bankAccountService.createAccount(request, email);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    @PostMapping("/{accountId}/deposit")
    public ResponseEntity<TransactionResponse> deposit(
            @PathVariable Long accountId,
            @Valid @RequestBody DepositRequest request,
            Authentication authentication
    ) {
        String email = authentication.getName();
        TransactionResponse response = bankAccountService.deposit(accountId, request, email);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<java.util.List<BankAccountResponse>> getAccounts(Authentication authentication) {
        String email = authentication.getName();
        java.util.List<BankAccountResponse> response = bankAccountService.getAccounts(email);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{accountId}/transactions")
    public ResponseEntity<java.util.List<TransactionResponse>> getTransactions(
            @PathVariable Long accountId,
            Authentication authentication
    ) {
        String email = authentication.getName();
        java.util.List<TransactionResponse> response = bankAccountService.getAccountTransactions(accountId, email);
        return ResponseEntity.ok(response);
    }
}

