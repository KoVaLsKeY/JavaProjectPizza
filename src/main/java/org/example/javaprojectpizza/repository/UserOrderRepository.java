package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.UserOrder;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface UserOrderRepository extends JpaRepository<UserOrder, Long> {

    @EntityGraph(attributePaths = {"assignedCook", "assignedCourier"})
    List<UserOrder> findAllByOrderByCreatedAtDescIdDesc();

    @EntityGraph(attributePaths = {"assignedCook", "assignedCourier"})
    Optional<UserOrder> findWithStaffById(Long id);
}
