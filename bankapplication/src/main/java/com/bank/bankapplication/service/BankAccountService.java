package com.bank.bankapplication.service;
import com.bank.bankapplication.dto.Request.CreateAccountRequest;
import com.bank.bankapplication.dto.Request.DepositRequest;
import com.bank.bankapplication.dto.Response.BankAccountResponse;
import com.bank.bankapplication.dto.Response.TransactionResponse;

import java.util.List;

public interface BankAccountService {
    BankAccountResponse createAccount(CreateAccountRequest request, String email);
    TransactionResponse deposit(Long accountId, DepositRequest request, String email);
    List<BankAccountResponse> getAccounts(String email);
    List<TransactionResponse> getAccountTransactions(Long accountId, String email);
}

