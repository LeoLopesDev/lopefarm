package com.source.lopefarm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record RaceRequestDTO(
        @NotBlank(message = "O nome da raça é obrigatório")
        String name,

        @NotNull(message = "A altura média é obrigatória")
        @Positive(message = "A altura média deve ser positiva")
        Float mediumHeight
) {}
