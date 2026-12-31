package org.example.javaprojectpizza.entity;

import jakarta.persistence.Embeddable;

import java.util.Objects;
import java.io.Serializable;

@Embeddable
public class CartItemIngredientId implements Serializable {

    private Long cartItemId;
    private Long ingredientId;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof CartItemIngredientId that)) return false;
        return Objects.equals(cartItemId, that.cartItemId)
                && Objects.equals(ingredientId, that.ingredientId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(cartItemId, ingredientId);
    }
}