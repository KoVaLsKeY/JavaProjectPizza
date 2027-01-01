package org.example.javaprojectpizza.dto.pizza;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record PizzaCardDto(
        Long id,
        String slug,
        String name,
        String description,
        String imageUrl,
        BigDecimal defaultPrice,
        String defaultSizeLabel,
        List<String> tags,
        LocalDateTime createdAt
) {
}