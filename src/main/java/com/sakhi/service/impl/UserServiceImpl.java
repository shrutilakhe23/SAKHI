package com.sakhi.service.impl;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sakhi.dto.UserRegistrationDto;
import com.sakhi.entity.User;
import com.sakhi.enums.Role;
import com.sakhi.exception.ResourceAlreadyExistsException;
import com.sakhi.repository.UserRepository;
import com.sakhi.service.UserService;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserServiceImpl(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public User registerUser(UserRegistrationDto dto) {

        if (userRepository.existsByEmail(dto.getEmail())) {
            throw new ResourceAlreadyExistsException(
                "Email already registered!"
            );
        }

        User user = new User();

        // Convert DTO into Entity
        user.setFullName(dto.getFullName());
        user.setEmail(dto.getEmail());
        user.setPhone(dto.getPhone());

        // Hash password
        user.setPassword(
            passwordEncoder.encode(dto.getPassword())
        );

        // Assign default role
        user.setRole(Role.USER);

        // Save user
        return userRepository.save(user);
    }

    @Override
    public boolean emailExists(String email) {
        return userRepository.existsByEmail(email);
    }
}
