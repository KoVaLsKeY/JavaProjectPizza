package org.example.javaprojectpizza.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.thymeleaf.TemplateEngine;
import org.thymeleaf.context.Context;

@Service
public class EmailService {

    private final JavaMailSender mailSender;
    private final TemplateEngine templateEngine;

    public EmailService(JavaMailSender mailSender, TemplateEngine templateEngine) {
        this.mailSender = mailSender;
        this.templateEngine = templateEngine;
    }

    public void sendEmail(String to, String subject, String content) {
        try {
            MimeMessage message = mailSender.createMimeMessage();

            MimeMessageHelper helper = new MimeMessageHelper(
                    message, true, "UTF-8"
            );

            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(content, true);

            mailSender.send(message);

        } catch (MessagingException e) {
            throw new RuntimeException("Failed to send email", e);
        }
    }

    public void sendResetEmail(String to, String resetUrl) {
        Context context = new Context();
        context.setVariable("resetUrl", resetUrl);

        String html = templateEngine.process(
                "email/reset-password",
                context
        );

        sendEmail(to, "Obnovenie hesla", html);
    }

    public void sendVerificationEmail(String to, String verificationUrl) {
        Context context = new Context();
        context.setVariable("verificationUrl", verificationUrl);

        String html = templateEngine.process(
                "email/verify-email",
                context
        );

        sendEmail(to, "Overenie e-mailu", html);
    }
}