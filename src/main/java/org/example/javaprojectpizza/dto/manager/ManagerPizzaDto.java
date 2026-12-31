package org.example.javaprojectpizza.dto.manager;

import java.math.BigDecimal;
import java.util.List;

public record ManagerPizzaDto(
        Long id,
        String slug,
        String name,
        String description,
        String imageUrl,
        boolean deleted,
        List<String> ingredientNames,
        List<String> tagNames,
        List<SizePriceView> sizePrices
) {
    public record SizePriceView(String sizeName, Short diameterCm, BigDecimal price) {
    }
}
