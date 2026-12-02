package com.bank.bankapplication.service.Impl;

import com.bank.bankapplication.dto.Event.TransactionEvent;
import com.bank.bankapplication.service.EmailService;
import jakarta.mail.internet.MimeMessage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

@Service
public class EmailServiceImpl implements EmailService {

    private static final Logger log = LoggerFactory.getLogger(EmailServiceImpl.class);

    private final JavaMailSender mailSender;

    @Value("${spring.mail.username:}")
    private String senderEmail;

    @Autowired(required = false)
    public EmailServiceImpl(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    @Override
    public void sendDepositEmailNotification(TransactionEvent event) {
        if (event == null || event.getCustomerEmail() == null || event.getCustomerEmail().isBlank()) {
            return;
        }

        if (mailSender == null || senderEmail == null || senderEmail.isBlank()) {
            log.info("[NOTIFICATION SERVICE] Real email skipped (MAIL_USERNAME/MAIL_PASSWORD not set in application.yaml). Simulated log displayed.");
            return;
        }

        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");

            helper.setFrom(senderEmail, "Apex Secure Bank");
            helper.setTo(event.getCustomerEmail());
            helper.setSubject("Transaction Alert: Account Credited with INR " + event.getAmount());

            String customerName = event.getCustomerName() != null ? event.getCustomerName() : "Customer";
            String eventTime = event.getTimestamp() != null ? event.getTimestamp().toString() : "Just now";

            String htmlBody = """
                <div style="font-family: Arial, sans-serif; max-width: 600px; margin: auto; border: 1px solid #e2e8f0; border-radius: 10px; padding: 20px; color: #1e293b;">
                    <div style="background: linear-gradient(135deg, #1e3a8a, #0284c7); padding: 18px; border-radius: 8px; color: white; text-align: center;">
                        <h2 style="margin: 0; font-size: 22px;">Apex Secure Bank</h2>
                        <p style="margin: 5px 0 0; font-size: 13px; opacity: 0.9;">Digital Banking Portal - Transaction Alert</p>
                    </div>
                    <div style="padding: 20px 0;">
                        <p style="font-size: 16px;">Dear <strong>%s</strong>,</p>
                        <p>We are pleased to inform you that your account has been successfully credited with <strong>INR %s</strong>.</p>
                        <table style="width: 100%%; border-collapse: collapse; margin-top: 15px; font-size: 14px;">
                            <tr style="border-bottom: 1px solid #edf2f7;"><td style="padding: 8px 0; color: #64748b;">Account Number:</td><td style="padding: 8px 0; font-weight: bold; font-family: monospace;">%s</td></tr>
                            <tr style="border-bottom: 1px solid #edf2f7;"><td style="padding: 8px 0; color: #64748b;">Transaction Reference:</td><td style="padding: 8px 0; font-weight: bold; font-family: monospace;">%s</td></tr>
                            <tr style="border-bottom: 1px solid #edf2f7;"><td style="padding: 8px 0; color: #64748b;">Amount Credited:</td><td style="padding: 8px 0; font-weight: bold; color: #10b981;">+ INR %s</td></tr>
                            <tr style="border-bottom: 1px solid #edf2f7;"><td style="padding: 8px 0; color: #64748b;">Updated Available Balance:</td><td style="padding: 8px 0; font-weight: bold; color: #1e3a8a;">INR %s</td></tr>
                            <tr style="border-bottom: 1px solid #edf2f7;"><td style="padding: 8px 0; color: #64748b;">Date & Time:</td><td style="padding: 8px 0;">%s</td></tr>
                        </table>
                    </div>
                    <div style="border-top: 1px solid #e2e8f0; padding-top: 15px; font-size: 12px; color: #94a3b8; text-align: center;">
                        <p>This is an automated notification dispatched via Apache Kafka Event Stream. Please do not reply.</p>
                    </div>
                </div>
                """.formatted(
                    customerName,
                    event.getAmount(),
                    event.getAccountNumber(),
                    event.getTransactionReference(),
                    event.getAmount(),
                    event.getBalanceAfterTransaction(),
                    eventTime
            );

            helper.setText(htmlBody, true);

            mailSender.send(message);
            log.info("[EMAIL SENT] Real transaction confirmation email successfully dispatched to: {}", event.getCustomerEmail());

        } catch (Exception ex) {
            log.error("[EMAIL FAILED] Could not send real email to {}: {}", event.getCustomerEmail(), ex.getMessage());
        }
    }
}
