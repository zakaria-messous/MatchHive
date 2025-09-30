// com/matchhive/user/dto/UserResponse.java
package com.matchhive.user.dto;

public record UserResponse(
        Long id,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        String role
) {}
