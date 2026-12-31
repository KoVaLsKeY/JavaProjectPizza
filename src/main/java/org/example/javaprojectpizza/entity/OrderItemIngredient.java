package org.example.javaprojectpizza.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "order_item_has_ingredient")
public class OrderItemIngredient {

    @EmbeddedId
    private OrderItemIngredientId id;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("orderItemId")
    @JoinColumn(name = "order_item_id", nullable = false)
    private OrderItem orderItem;

    @ManyToOne(fetch = FetchType.LAZY)
    @MapsId("ingredientId")
    @JoinColumn(name = "ingredient_id", nullable = false)
    private Ingredient ingredient;

    @Column(name = "name", nullable = false, length = 100)
    private String name;

    @Column(name = "added", nullable = false)
    private Boolean added;

    @Column(name = "price", precision = 10, scale = 2)
    private BigDecimal price;

    public OrderItemIngredient() {
    }

    public OrderItemIngredient(OrderItem orderItem, Ingredient ingredient,
                                  String name, Boolean added, BigDecimal price) {
        this.orderItem = orderItem;
        this.ingredient = ingredient;
        this.id = new OrderItemIngredientId(
                orderItem.getId(),
                ingredient.getId()
        );
        this.name = name;
        this.added = added;
        this.price = price;
    }

    public OrderItemIngredientId getId() {
        return id;
    }

    public OrderItem getOrderItem() {
        return orderItem;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public String getName() {
        return name;
    }

    public Boolean getAdded() {
        return added;
    }

    public BigDecimal getPrice() {
        return price;
    }
}