package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Race;
import com.source.lopefarm.dto.RaceDTO;
import com.source.lopefarm.dto.RaceRequestDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.RaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RaceService {

    private final RaceRepository raceRepository;

    public List<RaceDTO> findAll() {
        return raceRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public RaceDTO findById(Integer id) {
        return toDTO(getRaceOrThrow(id));
    }

    public RaceDTO create(RaceRequestDTO request) {
        Race race = new Race();
        race.setName(request.name());
        race.setMediumHeight(request.mediumHeight());
        return toDTO(raceRepository.save(race));
    }

    public RaceDTO update(Integer id, RaceRequestDTO request) {
        Race race = getRaceOrThrow(id);
        race.setName(request.name());
        race.setMediumHeight(request.mediumHeight());
        return toDTO(raceRepository.save(race));
    }

    public void delete(Integer id) {
        raceRepository.delete(getRaceOrThrow(id));
    }

    private Race getRaceOrThrow(Integer id) {
        return raceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Raça não encontrada com id: " + id));
    }

    private RaceDTO toDTO(Race race) {
        return new RaceDTO(race.getId(), race.getName(), race.getMediumHeight());
    }
}
