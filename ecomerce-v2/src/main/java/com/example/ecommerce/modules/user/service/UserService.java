package com.example.ecommerce.modules.user.service;

import com.example.ecommerce.modules.user.dto.RegisterRequest;
import com.example.ecommerce.modules.user.dto.UserResponse;

public interface UserService {
    UserResponse register(RegisterRequest request);
    UserResponse getProfile(Long userId);
}
