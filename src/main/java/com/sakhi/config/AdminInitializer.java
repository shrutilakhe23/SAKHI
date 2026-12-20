package com.sakhi.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.sakhi.entity.User;
import com.sakhi.enums.Role;
import com.sakhi.repository.UserRepository;

@Configuration
public class AdminInitializer {

    @Bean
    CommandLineRunner createAdmin(
            UserRepository userRepository,
            PasswordEncoder passwordEncoder) {

        return args -> {

            String adminEmail = "admin@sakhi.com";

            if (!userRepository.existsByEmail(adminEmail)) {

                User admin = new User();

                admin.setFullName("SAKHI Admin");
                admin.setEmail(adminEmail);
                admin.setPhone("9999999999");

                // Password is encoded before saving
                admin.setPassword(
                    passwordEncoder.encode("Admin@123")
                );

                admin.setRole(Role.ADMIN);

                userRepository.save(admin);

                System.out.println("Admin account created!");
            } else {
                System.out.println("Admin account already exists!");
            }
        };
    }
}