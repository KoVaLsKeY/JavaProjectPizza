package org.example.javaprojectpizza.service;

import org.example.javaprojectpizza.dto.auth.RegistrationForm;
import org.example.javaprojectpizza.entity.User;
import org.example.javaprojectpizza.enums.UserRole;
import org.example.javaprojectpizza.exception.EmailAlreadyExistsException;
import org.example.javaprojectpizza.exception.PasswordMismatchException;
import org.example.javaprojectpizza.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.example.javaprojectpizza.dto.user.ProfileForm;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Transactional
    public void register(RegistrationForm form) {
        if (form.getPassword() != null && form.getConfirmPassword() != null && !form.getPassword().equals(form.getConfirmPassword())) {
            throw new PasswordMismatchException();
        }

        if (userRepository.existsByEmail(form.getEmail())) {
            throw new EmailAlreadyExistsException(form.getEmail());
        }

        User user = new User();
        user.setFirstName(form.getFirstName());
        user.setLastName(form.getLastName());
        user.setEmail(form.getEmail());
        user.setPasswordHash(passwordEncoder.encode(form.getPassword()));
        user.setRole(UserRole.CUSTOMER);
        user.setPhoneNumber(form.getPhone());

        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public ProfileForm findProfileForm(Long userId) {
        return ProfileForm.from(findUser(userId));
    }

    @Transactional
    public void updateProfile(Long userId, ProfileForm form) {
        User user = findUser(userId);
        String address = form.getAddress();

        user.setFirstName(form.getFirstName().trim());
        user.setLastName(form.getLastName().trim());
        user.setPhoneNumber(form.getPhone());
        user.setAddress(address == null || address.isBlank() ? null : address.trim());

        userRepository.save(user);
    }

    private User findUser(Long userId) {
        return userRepository.findById(userId)
                .orElseThrow(() -> new IllegalArgumentException("Používateľ nebol nájdený."));
    }
}
