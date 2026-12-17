package com.foodwaste.dto;

import com.foodwaste.entity.User;
import com.foodwaste.entity.Role;

public record UserResponse(Long id, String name, String email, Role role) {
    public static UserResponse from(User user) {
        return new UserResponse(user.getId(), user.getName(), user.getEmail(), user.getRole());
    }
}
