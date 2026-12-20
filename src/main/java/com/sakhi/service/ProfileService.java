package com.sakhi.service;

import com.sakhi.entity.User;

public interface ProfileService {

    User getProfile(String email);

    void updateProfile(
            String email,
            String fullName,
            String phone
    );

    void changePassword(
            String email,
            String currentPassword,
            String newPassword
    );
}