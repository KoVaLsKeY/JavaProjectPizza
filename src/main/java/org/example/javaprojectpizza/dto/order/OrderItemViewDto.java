package org.example.javaprojectpizza.dto.order;

import java.math.BigDecimal;
import java.util.List;

public record OrderItemViewDto(
        Long id,
        String name,
        String size,
        BigDecimal price,
        List<String> addedIngredients,
        List<String> removedIngredients
) {
}
