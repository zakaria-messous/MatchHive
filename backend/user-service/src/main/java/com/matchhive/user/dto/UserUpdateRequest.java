package com.matchhive.user.dto;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Size;

public record UserUpdateRequest(
        String firstName,
        String lastName,
        @Email String email,                 // autorisé si tu veux permettre le changement d'email
        @Size(min = 6, max = 72) String password, // optionnel: si fourni, on re-hash
        String phoneNumber,
        String role
) {}

