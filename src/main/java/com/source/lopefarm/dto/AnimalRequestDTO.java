package com.source.lopefarm.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record AnimalRequestDTO(
        @NotNull(message = "O peso é obrigatório")
        @Positive(message = "O peso deve ser positivo")
        Double weight,

        @NotNull(message = "A raça é obrigatória")
        Integer raceId,

        @NotNull(message = "O piquete é obrigatório")
        Integer pastureId
) {}
