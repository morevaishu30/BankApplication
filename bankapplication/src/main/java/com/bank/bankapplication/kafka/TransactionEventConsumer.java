package com.bank.bankapplication.kafka;

import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.support.KafkaHeaders;
import org.springframework.messaging.handler.annotation.Header;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.stereotype.Service;

@Service
public class TransactionEventConsumer {

    private static final Logger log = LoggerFactory.getLogger(TransactionEventConsumer.class);

    private final EmailService emailService;

    @Autowired
    public TransactionEventConsumer(EmailService emailService) {
        this.emailService = emailService;
    }

    @KafkaListener(
            topics = "${app.kafka.topic.transactions:bank-transactions}",
            groupId = "${spring.kafka.consumer.group-id:banking-consumer-group}",
            containerFactory = "kafkaListenerContainerFactory"
    )
    public void consumeTransactionEvent(
            @Payload TransactionEvent event,
            @Header(value = KafkaHeaders.RECEIVED_KEY, required = false) String key,
            @Header(value = KafkaHeaders.RECEIVED_PARTITION, required = false) Integer partition,
            @Header(value = KafkaHeaders.OFFSET, required = false) Long offset
    ) {
        log.info("==================== KAFKA EVENT CONSUMED ====================");
        log.info("Received event from partition: {}, offset: {}, key: {}", partition, offset, key);
        log.info("Event ID             : {}", event.getEventId());
        log.info("Event Type           : {}", event.getEventType());
        log.info("Transaction Ref      : {}", event.getTransactionReference());
        log.info("Account Number       : {}", event.getAccountNumber());
        log.info("Amount               : {}", event.getAmount());
        log.info("Updated Balance      : {}", event.getBalanceAfterTransaction());
        log.info("Customer Email       : {}", event.getCustomerEmail());
        log.info("Timestamp            : {}", event.getTimestamp());

        // 1. Process Real-Time Customer Notification
        processCustomerNotification(event);

        // 2. Audit Trail
        processAuditTrail(event);

        log.info("=============================================================");
    }

    private void processCustomerNotification(TransactionEvent event) {
        log.info("[NOTIFICATION SERVICE] Processing notification for customer: {}", event.getCustomerEmail());
        log.info("[NOTIFICATION CONTENT] Dear {}, your account {} has been credited with INR {}. New Balance: INR {}. Ref: {}",
                event.getCustomerName(),
                event.getAccountNumber(),
                event.getAmount(),
                event.getBalanceAfterTransaction(),
                event.getTransactionReference());

        // Dispatch Real Email
        emailService.sendDepositEmailNotification(event);
    }

    private void processAuditTrail(TransactionEvent event) {
        log.info("[AUDIT SERVICE] Immutable transaction audit logged for Reference: {}", event.getTransactionReference());
    }
}
