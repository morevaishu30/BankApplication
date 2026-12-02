package com.bank.bankapplication.kafka;

import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.service.EmailService;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.apache.kafka.common.TopicPartition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.concurrent.CompletableFuture;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TransactionEventProducerTest {

    @Mock
    private KafkaTemplate<String, Object> kafkaTemplate;

    @Mock
    private EmailService emailService;

    private TransactionEventProducer producer;

    @BeforeEach
    void setUp() {
        producer = new TransactionEventProducer(kafkaTemplate, "bank-transactions", emailService);
    }

    @Test
    @DisplayName("Should publish transaction event with account number as partition key")
    void testPublishTransactionEvent_Success() {
        TransactionEvent event = TransactionEvent.builder()
                .eventId("evt-12345")
                .eventType("DEPOSIT_COMPLETED")
                .transactionReference("TXN10001")
                .accountId(1L)
                .accountNumber("100012345678")
                .customerEmail("user@bank.com")
                .customerName("John Doe")
                .amount(new BigDecimal("5000.00"))
                .balanceAfterTransaction(new BigDecimal("15000.00"))
                .status("SUCCESS")
                .timestamp(LocalDateTime.now())
                .build();

        RecordMetadata metadata = new RecordMetadata(new TopicPartition("bank-transactions", 0), 0, 0, 0, 0, 0);
        SendResult<String, Object> sendResult = new SendResult<>(null, metadata);
        CompletableFuture<SendResult<String, Object>> future = CompletableFuture.completedFuture(sendResult);

        when(kafkaTemplate.send(eq("bank-transactions"), eq("100012345678"), any(TransactionEvent.class)))
                .thenReturn(future);

        producer.publishTransactionEvent(event);

        verify(kafkaTemplate, times(1))
                .send("bank-transactions", "100012345678", event);
    }
}
