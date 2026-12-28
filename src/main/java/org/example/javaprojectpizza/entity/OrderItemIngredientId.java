package org.example.javaprojectpizza.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class OrderItemIngredientId implements Serializable {

    private Long orderItemId;
    private Long ingredientId;

    public OrderItemIngredientId() {
    }

    public OrderItemIngredientId(Long orderItemId, Long ingredientId) {
        this.orderItemId = orderItemId;
        this.ingredientId = ingredientId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof OrderItemIngredientId that)) return false;
        return Objects.equals(orderItemId, that.orderItemId)
                && Objects.equals(ingredientId, that.ingredientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderItemId, ingredientId);
    }
}