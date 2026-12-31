package org.example.javaprojectpizza.dto.manager;

import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.enums.UserRole;

public record ManagerUserDto(
        Long id,
        String fullName,
        String email,
        String phoneNumber,
        UserRole role
) {
    public static ManagerUserDto from(User user) {
        return new ManagerUserDto(
                user.getId(),
                user.getFullName(),
                user.getEmail(),
                user.getPhoneNumber(),
                user.getRole()
        );
    }

    public boolean isManager() {
        return role == UserRole.MANAGER;
    }
}
