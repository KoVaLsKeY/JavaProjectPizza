package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TagRepository extends JpaRepository<Tag, Long> {
    List<Tag> findByDeletedAtIsNullOrderByIdAsc();
}
