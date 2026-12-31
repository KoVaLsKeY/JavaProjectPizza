package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.Pizza;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PizzaRepository extends JpaRepository<Pizza, Long> {

    @EntityGraph(attributePaths = {"ingredients", "tags"})
    List<Pizza> findAllByOrderByIdAsc();

    @EntityGraph(attributePaths = {"ingredients", "tags"})
    Optional<Pizza> findWithDetailsById(Long id);

    boolean existsBySlug(String slug);

    boolean existsBySlugAndIdNot(String slug, Long id);
}
