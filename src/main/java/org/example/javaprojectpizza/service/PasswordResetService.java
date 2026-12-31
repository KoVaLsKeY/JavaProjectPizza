package org.example.javaprojectpizza.service;

import jakarta.transaction.Transactional;
import org.example.javaprojectpizza.dto.token.GeneratedToken;
import org.example.javaprojectpizza.entity.AuthToken;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

@Service
public class PasswordResetService {

    private final UserRepository userRepository;
    private final AuthTokenService authTokenService;
    private final EmailService emailService;
    private final PasswordEncoder passwordEncoder;

    public PasswordResetService(
            UserRepository userRepository,
            AuthTokenService authTokenService,
            EmailService emailService,
            PasswordEncoder passwordEncoder
    ) {
        this.userRepository = userRepository;
        this.authTokenService = authTokenService;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    public void sendPasswordResetEmail(String email) {
        String normalizedEmail = email == null ? "" : email.trim();
        User user = userRepository.findByEmail(normalizedEmail).orElse(null);

        if (user == null) {
            throw new IllegalArgumentException(
                    "Účet s týmto e-mailom neexistuje. Zadajte prosím e-mail, pre ktorý chcete obnoviť heslo."
            );
        }

        String baseUrl = ServletUriComponentsBuilder
                .fromCurrentContextPath()
                .build()
                .toUriString();

        GeneratedToken generated =
                authTokenService.generatePasswordResetToken(user);

        emailService.sendResetEmail(
                normalizedEmail,
                baseUrl + "/auth/reset-password?token=" + generated.rawToken()
        );
    }

    @Transactional
    public void resetPassword(String rawToken, String newPassword) {
        AuthToken authToken = authTokenService.consumePasswordResetToken(rawToken);

        User user = authToken.getUser();
        user.setPasswordHash(passwordEncoder.encode(newPassword));

        userRepository.save(user);
    }
}
