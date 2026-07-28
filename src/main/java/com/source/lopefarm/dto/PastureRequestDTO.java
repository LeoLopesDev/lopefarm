package com.source.lopefarm.dto;

import com.source.lopefarm.enums.PastureType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record PastureRequestDTO(
        @NotNull(message = "O tipo de piquete é obrigatório")
        PastureType type,

        @NotNull(message = "O tamanho médio é obrigatório")
        @Positive(message = "O tamanho médio deve ser positivo")
        Float mediumSize,

        @NotNull(message = "A situação (ativo/inativo) é obrigatória")
        Boolean isActive,

        @NotNull(message = "A fazenda é obrigatória")
        Integer farmId
) {}
