package com.bank.bankapplication.kafka;

import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.service.EmailService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

@ExtendWith(MockitoExtension.class)
class TransactionEventConsumerTest {

    @Mock
    private EmailService emailService;

    private TransactionEventConsumer consumer;

    @BeforeEach
    void setUp() {
        consumer = new TransactionEventConsumer(emailService);
    }

    @Test
    @DisplayName("Should consume transaction event successfully without throwing exceptions")
    void testConsumeTransactionEvent_Success() {
        TransactionEvent event = TransactionEvent.builder()
                .eventId("evt-999")
                .eventType("DEPOSIT_COMPLETED")
                .transactionReference("TXN999")
                .accountId(1L)
                .accountNumber("100012345678")
                .customerEmail("customer@bank.com")
                .customerName("Jane Doe")
                .amount(new BigDecimal("2000.00"))
                .balanceAfterTransaction(new BigDecimal("7000.00"))
                .status("SUCCESS")
                .description("ATM deposit")
                .timestamp(LocalDateTime.now())
                .build();

        assertDoesNotThrow(() ->
                consumer.consumeTransactionEvent(event, "100012345678", 0, 10L)
        );
    }
}
