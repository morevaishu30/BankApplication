package com.bank.bankapplication.kafka;

import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.service.EmailService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class TransactionEventProducer {

    private static final Logger log = LoggerFactory.getLogger(TransactionEventProducer.class);

    private final KafkaTemplate<String, Object> kafkaTemplate;
    private final String topicName;
    private final EmailService emailService;

    @Autowired
    public TransactionEventProducer(
            KafkaTemplate<String, Object> kafkaTemplate,
            @Value("${app.kafka.topic.transactions:bank-transactions}") String topicName,
            EmailService emailService
    ) {
        this.kafkaTemplate = kafkaTemplate;
        this.topicName = topicName;
        this.emailService = emailService;
    }

    public void publishTransactionEvent(TransactionEvent event) {
        String key = event.getAccountNumber();
        log.info("Publishing TransactionEvent to Kafka topic: [{}] with key: [{}] for eventId: [{}]",
                topicName, key, event.getEventId());

        try {
            CompletableFuture<SendResult<String, Object>> future =
                    kafkaTemplate.send(topicName, key, event);

            future.whenComplete((result, ex) -> {
                if (ex == null) {
                    log.info("Successfully published TransactionEvent [{}] to partition [{}] with offset [{}]",
                            event.getEventId(),
                            result.getRecordMetadata().partition(),
                            result.getRecordMetadata().offset());
                } else {
                    log.warn("Kafka event publishing failed for event [{}]. Triggering email fallback: {}",
                            event.getEventId(), ex.getMessage());
                    emailService.sendDepositEmailNotification(event);
                }
            });
        } catch (Exception ex) {
            log.error("Kafka broker is currently unreachable at [{}]. Triggering email fallback for event [{}]: {}",
                    topicName, event.getEventId(), ex.getMessage());
            emailService.sendDepositEmailNotification(event);
        }
    }
}
