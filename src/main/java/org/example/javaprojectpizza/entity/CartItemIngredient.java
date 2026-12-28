package org.example.javaprojectpizza.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "cart_item_has_ingredient")
public class CartItemIngredient {

    @EmbeddedId
    private CartItemIngredientId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("cartItemId")
    @JoinColumn(
            name = "cart_item_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cart_item_has_ingredient_cart_item1")
    )
    private CartItem cartItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ingredientId")
    @JoinColumn(
            name = "ingredient_id",
            nullable = false,
            foreignKey = @ForeignKey(name = "fk_cart_item_has_ingredient_ingredient1")
    )
    private Ingredient ingredient;

    @Column(nullable = false)
    private Integer added;

    public Integer getAdded() {
        return added;
    }

    public void setAdded(Integer added) {
        this.added = added;
    }


}