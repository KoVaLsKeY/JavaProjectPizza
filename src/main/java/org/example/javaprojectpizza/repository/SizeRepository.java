package org.example.javaprojectpizza.repository;

import org.example.javaprojectpizza.entity.Size;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface SizeRepository extends JpaRepository<Size, Long> {
    List<Size> findByDeletedAtIsNullOrderByDiameterCmAsc();
}
