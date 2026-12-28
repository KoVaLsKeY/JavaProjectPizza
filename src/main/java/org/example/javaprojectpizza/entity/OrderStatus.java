package org.example.javaprojectpizza.entity;

import jakarta.persistence.*;
import org.example.javaprojectpizza.enums.OrderStatusType;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "status")
public class OrderStatus {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Enumerated(EnumType.STRING)
    @Column(name = "type", nullable = false,
            columnDefinition = "ENUM('NEW', 'CONFIRMED', 'COOKING', 'READY', 'DELIVERING', 'DELIVERED', 'CANCELLED')")
    private OrderStatusType type = OrderStatusType.NEW;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private UserOrder order;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public OrderStatus() {
    }

    public OrderStatus(UserOrder order, OrderStatusType type) {
        this.order = order;
        this.type = type;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public OrderStatusType getType() {
        return type;
    }

    public void setType(OrderStatusType type) {
        this.type = type;
    }

    public UserOrder getOrder() {
        return order;
    }

    public void setOrder(UserOrder order) {
        this.order = order;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }
}
