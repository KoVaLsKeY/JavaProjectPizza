package org.example.javaprojectpizza.service;

import jakarta.transaction.Transactional;
import org.example.javaprojectpizza.dto.token.GeneratedToken;
import org.example.javaprojectpizza.entity.AuthToken;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.enums.AuthTokenType;
import org.example.javaprojectpizza.repository.AuthTokenRepository;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.HexFormat;

@Service
public class AuthTokenService {
    private static final long EMAIL_VERIFICATION_HOURS = 24;
    private static final long PASSWORD_RESET_MINUTES = 30;

    private final AuthTokenRepository authTokenRepository;

    public AuthTokenService(AuthTokenRepository authTokenRepository) {
        this.authTokenRepository = authTokenRepository;
    }

    private String hashToken(String token) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");

            byte[] hash = digest.digest(
                    token.getBytes(StandardCharsets.UTF_8)
            );

            return HexFormat.of().formatHex(hash);

        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException(e);
        }
    }

    private String generateTokenString() {
        byte[] bytes = new byte[32];
        new SecureRandom().nextBytes(bytes);

        return Base64.getUrlEncoder()
                .withoutPadding()
                .encodeToString(bytes);
    }

    private GeneratedToken generateToken(User user, AuthTokenType type, LocalDateTime expiresAt) {
        String rawToken = generateTokenString();

        AuthToken authToken = new AuthToken();
        authToken.setUser(user);
        authToken.setToken(hashToken(rawToken));
        authToken.setType(type);
        authToken.setRevoked(false);
        authToken.setExpiresAt(expiresAt);
        authTokenRepository.save(authToken);

        return new GeneratedToken(authToken, rawToken);
    }

    public GeneratedToken generatePasswordResetToken(User user) {
        return generateToken(
                user,
                AuthTokenType.PASSWORD_RESET,
                LocalDateTime.now().plusMinutes(PASSWORD_RESET_MINUTES)
        );
    }

    public GeneratedToken generateEmailVerificationToken(User user) {
        return generateToken(
                user,
                AuthTokenType.EMAIL_VERIFICATION,
                LocalDateTime.now().plusHours(EMAIL_VERIFICATION_HOURS)
        );
    }

    private AuthToken consumeToken(String rawToken, AuthTokenType type) {
        String hashedToken = hashToken(rawToken);

        AuthToken authToken = authTokenRepository
                .findByTokenAndType(hashedToken, type)
                .orElseThrow(() -> new IllegalArgumentException("Invalid token"));

        if (authToken.isRevoked() || !authToken.getExpiresAt().isAfter(LocalDateTime.now())) {
            throw new IllegalArgumentException("Invalid or expired token");
        }

        authToken.setRevoked(true);
        authTokenRepository.save(authToken);

        return authToken;
    }

    @Transactional
    public AuthToken consumePasswordResetToken(String rawToken) {
        return consumeToken(rawToken, AuthTokenType.PASSWORD_RESET);
    }

    @Transactional
    public AuthToken consumeEmailVerificationToken(String rawToken) {
        return consumeToken(rawToken, AuthTokenType.EMAIL_VERIFICATION);
    }
}
