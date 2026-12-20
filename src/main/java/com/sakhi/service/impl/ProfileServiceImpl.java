package com.sakhi.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sakhi.entity.User;
import com.sakhi.repository.UserRepository;
import com.sakhi.service.ProfileService;
import com.sakhi.exception.ResourceNotFoundException;

@Service
public class ProfileServiceImpl implements ProfileService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public ProfileServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    // 1. View profile
    @Override
    @Transactional(readOnly = true)
    public User getProfile(String email) {

        return userRepository.findByEmail(email)
                .orElseThrow(() ->
                    new ResourceNotFoundException("User not found"));
    }

    // 2. Update profile
    @Override
    @Transactional
    public void updateProfile(
            String email,
            String fullName,
            String phone) {

        User user = getProfile(email);

        if (fullName == null || fullName.isBlank()) {
            throw new IllegalArgumentException(
                    "Full name is required.");
        }

        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException(
                    "Phone number is required.");
        }

        user.setFullName(fullName.trim());
        user.setPhone(phone.trim());

        userRepository.save(user);
    }

    // 3. Change password
    @Override
    @Transactional
    public void changePassword(
            String email,
            String currentPassword,
            String newPassword) {

        User user = getProfile(email);

        // Verify current password
        if (!passwordEncoder.matches(
                currentPassword, user.getPassword())) {

            throw new IllegalArgumentException(
                    "Current password is incorrect.");
        }

        // Validate new password
        if (newPassword == null || newPassword.length() < 8) {
            throw new IllegalArgumentException(
                    "New password must contain at least 8 characters.");
        }

        // Hash new password using BCrypt
        user.setPassword(
                passwordEncoder.encode(newPassword)
        );

        userRepository.save(user);
    }
}