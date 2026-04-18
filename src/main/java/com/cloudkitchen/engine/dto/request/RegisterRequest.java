package com.cloudkitchen.engine.dto.request;

import com.cloudkitchen.engine.model.enums.Role;
import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    String email;

    @NotBlank(message = "Password is required")
    @Size(min = 6, message = "Password must be at least 6 characters")
    @Pattern(
            regexp = "^(?=.*[A-Z])(?=.*\\d).{6,}$",
            message = "Password must be at least 6 characters, include 1 uppercase letter and 1 number"
    )
    String password;
    @NotBlank(message = "Full name is required")
    String fullName;

    @NotNull(message = "Role is required")
    Role role;

    String brandId;
}