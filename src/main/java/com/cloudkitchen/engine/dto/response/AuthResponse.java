package com.cloudkitchen.engine.dto.response;

import com.cloudkitchen.engine.model.enums.Role;

public record AuthResponse(
        String token,
        String tokenType,
        String userId,
        String email,
        Role role
) {}