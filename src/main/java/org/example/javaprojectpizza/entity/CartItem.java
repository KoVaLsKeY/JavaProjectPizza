package org.example.javaprojectpizza.entity;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "cart_item")
public class CartItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cart_id", nullable = false)
    private Cart cart;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumns({
            @JoinColumn(name = "pizza_id", referencedColumnName = "pizza_id", nullable = false),
            @JoinColumn(name = "size_id", referencedColumnName = "size_id", nullable = false)
    })
    private SizePrice sizePrice;

    @OneToMany(mappedBy = "cartItem", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<CartItemIngredient> ingredients = new ArrayList<>();

    public CartItem() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }

    public SizePrice getSizePrice() {
        return sizePrice;
    }

    public void setSizePrice(SizePrice sizePrice) {
        this.sizePrice = sizePrice;
    }

    public List<CartItemIngredient> getIngredients() {
        return ingredients;
    }

    public void setIngredients(List<CartItemIngredient> ingredients) {
        this.ingredients = ingredients;
    }
}
