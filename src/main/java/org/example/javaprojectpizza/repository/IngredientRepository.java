package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {
    List<Ingredient> findByDeletedAtIsNullOrderByNameAsc();
}
