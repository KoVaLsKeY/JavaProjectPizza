package org.example.javaprojectpizza.service;

import jakarta.transaction.Transactional;
import org.example.javaprojectpizza.dto.token.GeneratedToken;
import org.example.javaprojectpizza.entity.AuthToken;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.time.LocalDateTime;

@Service
public class EmailVerificationService {

    private final UserRepository userRepository;
    private final AuthTokenService authTokenService;
    private final EmailService emailService;

    public EmailVerificationService(
            UserRepository userRepository,
            AuthTokenService authTokenService,
            EmailService emailService
    ) {
        this.userRepository = userRepository;
        this.authTokenService = authTokenService;
        this.emailService = emailService;
    }

    public void sendVerificationEmail(String email) {
        String normalizedEmail = email == null ? "" : email.trim();
        User user = userRepository.findByEmail(normalizedEmail).orElse(null);

        if (user == null) {
            throw new IllegalArgumentException("Účet s týmto e-mailom neexistuje.");
        }

        if (user.isEmailVerified()) {
            throw new IllegalArgumentException("Tento e-mail je už overený. Môžete sa prihlásiť.");
        }

        String baseUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        GeneratedToken generated =
                authTokenService.generateEmailVerificationToken(user);

        emailService.sendVerificationEmail(
                normalizedEmail,
                baseUrl + "/auth/verify-email?token=" + generated.rawToken()
        );
    }

    @Transactional
    public void verifyEmail(String rawToken) {
        AuthToken authToken = authTokenService.consumeEmailVerificationToken(rawToken);

        User user = authToken.getUser();
        user.setEmailVerifiedAt(LocalDateTime.now());

        userRepository.save(user);
    }
}