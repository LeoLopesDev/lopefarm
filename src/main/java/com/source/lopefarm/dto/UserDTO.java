package com.source.lopefarm.dto;

import com.source.lopefarm.enums.UserRole;

public record UserDTO(
        Integer id,
        String name,
        String email,
        UserRole role,
        Integer farmId
) {}
