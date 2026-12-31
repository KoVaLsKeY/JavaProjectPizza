package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.AuthToken;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.enums.AuthTokenType;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface AuthTokenRepository extends JpaRepository<AuthToken, Long> {
    List<AuthToken> findAuthTokensByUserAndType(User user, AuthTokenType type);
    Optional<AuthToken> findByTokenAndType(String token, AuthTokenType type);
    void deleteByUser(User user);
}