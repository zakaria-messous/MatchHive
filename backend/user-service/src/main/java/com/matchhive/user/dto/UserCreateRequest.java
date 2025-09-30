// com/matchhive/user/dto/UserCreateRequest.java
package com.matchhive.user.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UserCreateRequest(
        @NotBlank String firstName,
        @NotBlank String lastName,
        @NotBlank @Email String email,
        @NotBlank @Size(min = 6, max = 72) String password,  // BCrypt <= 72
        String phoneNumber,
        @NotBlank String role
) {}
