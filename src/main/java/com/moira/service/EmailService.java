package com.moira.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private static final Logger logger = LoggerFactory.getLogger(EmailService.class);

    public void sendPasswordResetEmail(String to, String token) {
        // In a real application, you would use JavaMailSender to send an email.
        // For this example, we'll just log the email content.
        String resetUrl = "http://localhost:3000/reset-password?token=" + token;
        logger.info("Password Reset Email");
        logger.info("To: " + to);
        logger.info("Subject: Reset your password");
        logger.info("To reset your password, click the link below:");
        logger.info(resetUrl);
        logger.info("If you did not request a password reset, please ignore this email.");
    }
}
