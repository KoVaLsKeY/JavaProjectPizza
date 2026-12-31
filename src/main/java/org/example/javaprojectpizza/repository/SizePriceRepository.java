package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.SizePrice;
import org.example.javaprojectpizza.entity.SizePriceId;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SizePriceRepository extends JpaRepository<SizePrice, SizePriceId> {

    @EntityGraph(attributePaths = {"size"})
    List<SizePrice> findByPizzaIdOrderBySizeDiameterCmAsc(Long pizzaId);

    @EntityGraph(attributePaths = {"size", "pizza"})
    List<SizePrice> findByPizzaIdInOrderBySizeDiameterCmAsc(List<Long> pizzaIds);
}
