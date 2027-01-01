package org.example.javaprojectpizza.dto.pizza;

import java.math.BigDecimal;
import java.util.List;

public record PizzaDetailDto(
        String slug,
        String name,
        String description,
        String imageUrl,
        List<String> tags,
        List<IngredientView> ingredients,
        List<SizePriceView> sizePrices
) {
    public record IngredientView(String name, String description, String imageUrl) {
    }

    public record SizePriceView(Long sizeId, String sizeName, Short diameterCm, BigDecimal price) {
    }
}