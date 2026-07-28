package com.source.lopefarm.dto;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record FarmRequestDTO(
        @NotNull(message = "O tamanho total é obrigatório")
        @Positive(message = "O tamanho total deve ser positivo")
        Double fullSize,

        @NotNull(message = "A quantidade de partes é obrigatória")
        @Positive(message = "A quantidade de partes deve ser positiva")
        Integer parts
) {}
