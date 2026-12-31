package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.dto.manager.ManagerUserDto;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.enums.UserRole;
import org.example.javaprojectpizza.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ManagerUserService {

    private static final List<UserRole> ASSIGNABLE_ROLES = List.of(
            UserRole.CUSTOMER,
            UserRole.COOK,
            UserRole.COURIER
    );

    private final UserRepository userRepository;

    public ManagerUserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public List<UserRole> getAssignableRoles() {
        return ASSIGNABLE_ROLES;
    }

    @Transactional(readOnly = true)
    public List<ManagerUserDto> findAllActiveUsers() {
        return userRepository.findByDeletedAtIsNullOrderByIdAsc()
                .stream()
                .map(ManagerUserDto::from)
                .toList();
    }

    @Transactional
    public void updateUserRole(Long targetUserId, UserRole newRole, Long currentManagerId) {
        if (newRole == null || newRole == UserRole.MANAGER) {
            throw new IllegalArgumentException("Rolu Manažer nie je možné priradiť – manažer môže byť iba jeden.");
        }

        User targetUser = userRepository.findById(targetUserId)
                .orElseThrow(() -> new IllegalArgumentException("Používateľ nebol nájdený."));

        if (targetUser.getRole() == UserRole.MANAGER || targetUser.getId().equals(currentManagerId)) {
            throw new IllegalArgumentException("Rolu jediného manažera nie je možné zmeniť.");
        }

        targetUser.setRole(newRole);
        userRepository.save(targetUser);
    }
}
