package org.example.javaprojectpizza.dto.order;

import org.example.javaprojectpizza.enums.OrderStatusType;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record StaffOrderDto(
        Long id,
        String customerName,
        String customerPhone,
        String address,
        BigDecimal totalPrice,
        LocalDateTime createdAt,
        OrderStatusType currentStatus,
        Long assignedCookId,
        String assignedCookName,
        Long assignedCourierId,
        String assignedCourierName,
        List<OrderItemViewDto> items
) {
}
