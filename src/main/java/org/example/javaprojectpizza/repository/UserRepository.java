package org.example.javaprojectpizza.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.example.javaprojectpizza.entity.User;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User, Long> {
    boolean existsByEmail(String email);
    Optional<User> findByEmail(String email);
}
