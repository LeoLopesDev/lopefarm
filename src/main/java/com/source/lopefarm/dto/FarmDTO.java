package com.source.lopefarm.dto;

import java.time.LocalDateTime;
import java.util.List;

public record FarmDTO(
        Integer id,
        Double fullSize,
        Integer parts,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        List<UserDTO> users,
        List<PastureDTO> pastures
) {}
