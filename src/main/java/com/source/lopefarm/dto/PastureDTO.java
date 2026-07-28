package com.source.lopefarm.dto;

import com.source.lopefarm.enums.PastureType;

import java.util.List;

public record PastureDTO(
        Integer id,
        PastureType type,
        Float mediumSize,
        Boolean isActive,
        Integer farmId,
        List<AnimalDTO> animals
) {}
