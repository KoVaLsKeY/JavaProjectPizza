package org.example.javaprojectpizza.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class SizePriceId implements Serializable {

    @Column(name = "pizza_id")
    private Long pizzaId;

    @Column(name = "size_id")
    private Long sizeId;

    public SizePriceId() {
    }

    public SizePriceId(Long pizzaId, Long sizeId) {
        this.pizzaId = pizzaId;
        this.sizeId = sizeId;
    }

    public Long getPizzaId() {
        return pizzaId;
    }

    public void setPizzaId(Long pizzaId) {
        this.pizzaId = pizzaId;
    }

    public Long getSizeId() {
        return sizeId;
    }

    public void setSizeId(Long sizeId) {
        this.sizeId = sizeId;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof SizePriceId that)) return false;
        return Objects.equals(pizzaId, that.pizzaId) && Objects.equals(sizeId, that.sizeId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(pizzaId, sizeId);
    }
}
