package com.bank.bankapplication.service;

import com.bank.bankapplication.dto.Event.TransactionEvent;

public interface EmailService {
    void sendDepositEmailNotification(TransactionEvent event);
}
