package com.source.lopefarm.dto;

public record AnimalDTO(
        Integer id,
        Double weight,
        RaceDTO race,
        Integer pastureId
) {}
