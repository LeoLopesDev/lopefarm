package com.source.lopefarm.dto;

import com.source.lopefarm.enums.UserRole;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

// Usado por administradores (OWNER) para criar/editar usuários diretamente.
// Para autocadastro, use RegisterRequestDTO via /api/auth/register.
public record UserRequestDTO(
        @NotBlank(message = "O nome é obrigatório")
        String name,

        @NotBlank(message = "O e-mail é obrigatório")
        @Email(message = "E-mail inválido")
        String email,

        @NotBlank(message = "A senha é obrigatória")
        @Size(min = 8, message = "A senha deve ter no mínimo 8 caracteres")
        String password,

        @NotNull(message = "O papel do usuário é obrigatório")
        UserRole role,

        @NotNull(message = "A fazenda é obrigatória")
        Integer farmId
) {}
