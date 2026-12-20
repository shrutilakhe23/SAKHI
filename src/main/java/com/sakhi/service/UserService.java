package com.sakhi.service;

import com.sakhi.dto.*;
import com.sakhi.entity.User;

public interface UserService {

    User registerUser(UserRegistrationDto dto);

    boolean emailExists(String email);
}
