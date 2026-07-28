package com.source.lopefarm.dto;

public record AuthResponseDTO(
        String token,
        String type,
        Integer userId,
        String name,
        String email,
        String role
) {
    public AuthResponseDTO(String token, Integer userId, String name, String email, String role) {
        this(token, "Bearer", userId, name, email, role);
    }
}
