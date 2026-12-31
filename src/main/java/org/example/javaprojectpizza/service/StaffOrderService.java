package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.dto.order.OrderItemViewDto;
import org.example.javaprojectpizza.dto.order.StaffOrderDto;
import org.example.javaprojectpizza.entity.OrderItem;
import org.example.javaprojectpizza.entity.OrderItemIngredient;
import org.example.javaprojectpizza.entity.OrderStatus;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.entity.UserOrder;
import org.example.javaprojectpizza.enums.OrderStatusType;
import org.example.javaprojectpizza.repository.UserOrderRepository;
import org.example.javaprojectpizza.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.EnumSet;
import java.util.List;
import java.util.Set;

@Service
public class StaffOrderService {

    private static final List<OrderStatusType> COOK_EDITABLE_STATUSES = List.of(
            OrderStatusType.CONFIRMED,
            OrderStatusType.COOKING,
            OrderStatusType.READY,
            OrderStatusType.CANCELLED
    );

    private static final Set<OrderStatusType> COOK_ACTIVE_STATES = EnumSet.of(
            OrderStatusType.CONFIRMED,
            OrderStatusType.COOKING
    );

    private final UserOrderRepository userOrderRepository;
    private final UserRepository userRepository;

    public StaffOrderService(UserOrderRepository userOrderRepository,
                             UserRepository userRepository) {
        this.userOrderRepository = userOrderRepository;
        this.userRepository = userRepository;
    }

    public List<OrderStatusType> getAllowedCookStatuses() {
        return COOK_EDITABLE_STATUSES;
    }

    @Transactional(readOnly = true)
    public List<StaffOrderDto> findNewOrdersForCook() {
        return userOrderRepository.findAllByOrderByCreatedAtDescIdDesc()
                .stream()
                .filter(order -> {
                    OrderStatus current = order.getCurrentStatus();
                    return current != null
                            && current.getType() == OrderStatusType.NEW
                            && order.getAssignedCook() == null;
                })
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffOrderDto> findOrdersForCook(Long cookId) {
        return userOrderRepository.findAllByOrderByCreatedAtDescIdDesc()
                .stream()
                .filter(order -> order.getAssignedCook() != null
                        && order.getAssignedCook().getId().equals(cookId))
                .filter(order -> {
                    OrderStatus current = order.getCurrentStatus();
                    return current != null && (
                            current.getType() == OrderStatusType.CONFIRMED
                                    || current.getType() == OrderStatusType.COOKING
                                    || current.getType() == OrderStatusType.READY
                    );
                })
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void acceptOrderByCook(Long orderId, Long cookId) {
        UserOrder order = userOrderRepository.findWithStaffById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Objednávka #" + orderId + " nebola nájdená."));

        OrderStatus current = order.getCurrentStatus();
        if (current == null || current.getType() != OrderStatusType.NEW || order.getAssignedCook() != null) {
            throw new IllegalArgumentException("Objednávka #" + orderId + " už bola prijatá alebo nie je v stave Nová.");
        }

        User cook = userRepository.findById(cookId)
                .orElseThrow(() -> new IllegalArgumentException("Kuchár nebol nájdený."));

        order.setAssignedCook(cook);
        order.getStatuses().add(new OrderStatus(order, OrderStatusType.CONFIRMED));
        userOrderRepository.save(order);
    }

    @Transactional
    public void updateOrderStatusByCook(Long orderId, Long cookId, OrderStatusType newStatus) {
        if (newStatus == null || !COOK_EDITABLE_STATUSES.contains(newStatus)) {
            throw new IllegalArgumentException("Kuchár môže nastaviť iba stav Potvrdená, Pripravuje sa, Pripravená alebo Zrušená.");
        }

        UserOrder order = userOrderRepository.findWithStaffById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Objednávka #" + orderId + " nebola nájdená."));

        if (order.getAssignedCook() == null || !order.getAssignedCook().getId().equals(cookId)) {
            throw new IllegalArgumentException("Túto objednávku nemáte priradenú.");
        }

        OrderStatus current = order.getCurrentStatus();
        if (current == null || !COOK_ACTIVE_STATES.contains(current.getType())) {
            throw new IllegalArgumentException("Stav tejto objednávky už kuchár nemôže meniť.");
        }

        if (current.getType() == newStatus) {
            return;
        }

        order.getStatuses().add(new OrderStatus(order, newStatus));
        userOrderRepository.save(order);
    }

    @Transactional(readOnly = true)
    public List<StaffOrderDto> findReadyOrdersForCourier() {
        return userOrderRepository.findAllByOrderByCreatedAtDescIdDesc()
                .stream()
                .filter(order -> {
                    OrderStatus current = order.getCurrentStatus();
                    return current != null
                            && current.getType() == OrderStatusType.READY
                            && order.getAssignedCourier() == null;
                })
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffOrderDto> findActiveDeliveriesForCourier(Long courierId) {
        return userOrderRepository.findAllByOrderByCreatedAtDescIdDesc()
                .stream()
                .filter(order -> order.getAssignedCourier() != null
                        && order.getAssignedCourier().getId().equals(courierId))
                .filter(order -> {
                    OrderStatus current = order.getCurrentStatus();
                    return current != null && current.getType() == OrderStatusType.DELIVERING;
                })
                .map(this::toDto)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<StaffOrderDto> findDeliveredOrdersForCourier(Long courierId) {
        return userOrderRepository.findAllByOrderByCreatedAtDescIdDesc()
                .stream()
                .filter(order -> order.getAssignedCourier() != null
                        && order.getAssignedCourier().getId().equals(courierId))
                .filter(order -> {
                    OrderStatus current = order.getCurrentStatus();
                    return current != null && current.getType() == OrderStatusType.DELIVERED;
                })
                .map(this::toDto)
                .toList();
    }

    @Transactional
    public void takeOrderByCourier(Long orderId, Long courierId) {
        UserOrder order = userOrderRepository.findWithStaffById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Objednávka #" + orderId + " nebola nájdená."));

        OrderStatus current = order.getCurrentStatus();
        if (current == null || current.getType() != OrderStatusType.READY || order.getAssignedCourier() != null) {
            throw new IllegalArgumentException("Objednávka #" + orderId + " už nie je pripravená na prevzatie.");
        }

        User courier = userRepository.findById(courierId)
                .orElseThrow(() -> new IllegalArgumentException("Kuriér nebol nájdený."));

        order.setAssignedCourier(courier);
        order.getStatuses().add(new OrderStatus(order, OrderStatusType.DELIVERING));
        userOrderRepository.save(order);
    }

    @Transactional
    public void markOrderDelivered(Long orderId, Long courierId) {
        UserOrder order = userOrderRepository.findWithStaffById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Objednávka #" + orderId + " nebola nájdená."));

        if (order.getAssignedCourier() == null || !order.getAssignedCourier().getId().equals(courierId)) {
            throw new IllegalArgumentException("Túto objednávku nemáte priradenú na doručenie.");
        }

        OrderStatus current = order.getCurrentStatus();
        if (current == null || current.getType() != OrderStatusType.DELIVERING) {
            throw new IllegalArgumentException("Ako doručenú možno označiť iba objednávku v stave Doručuje sa.");
        }

        order.getStatuses().add(new OrderStatus(order, OrderStatusType.DELIVERED));
        userOrderRepository.save(order);
    }

    private StaffOrderDto toDto(UserOrder order) {
        OrderStatus current = order.getCurrentStatus();
        List<OrderItemViewDto> itemDtos = order.getItems().stream()
                .map(this::toItemDto)
                .toList();

        return new StaffOrderDto(
                order.getId(),
                order.getFullUserName(),
                order.getUserPhone(),
                order.getAddress(),
                order.getTotalPrice(),
                order.getCreatedAt(),
                current != null ? current.getType() : null,
                order.getAssignedCook() != null ? order.getAssignedCook().getId() : null,
                order.getAssignedCook() != null ? order.getAssignedCook().getFullName() : null,
                order.getAssignedCourier() != null ? order.getAssignedCourier().getId() : null,
                order.getAssignedCourier() != null ? order.getAssignedCourier().getFullName() : null,
                itemDtos
        );
    }

    private OrderItemViewDto toItemDto(OrderItem item) {
        List<String> added = item.getIngredients().stream()
                .filter(ing -> Boolean.TRUE.equals(ing.getAdded()))
                .map(OrderItemIngredient::getName)
                .toList();

        List<String> removed = item.getIngredients().stream()
                .filter(ing -> Boolean.FALSE.equals(ing.getAdded()))
                .map(OrderItemIngredient::getName)
                .toList();

        return new OrderItemViewDto(
                item.getId(),
                item.getName(),
                item.getSize(),
                item.getPrice(),
                added,
                removed
        );
    }
}
