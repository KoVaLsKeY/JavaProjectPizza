package org.example.javaprojectpizza.dto.token;

import org.example.javaprojectpizza.entity.AuthToken;

public record GeneratedToken(
        AuthToken authToken,
        String rawToken
) {}