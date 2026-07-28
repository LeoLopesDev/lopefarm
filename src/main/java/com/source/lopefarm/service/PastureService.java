package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Farm;
import com.source.lopefarm.Entity.Pasture;
import com.source.lopefarm.dto.AnimalDTO;
import com.source.lopefarm.dto.PastureDTO;
import com.source.lopefarm.dto.PastureRequestDTO;
import com.source.lopefarm.dto.RaceDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.FarmRepository;
import com.source.lopefarm.repository.PastureRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PastureService {

    private final PastureRepository pastureRepository;
    private final FarmRepository farmRepository;

    public List<PastureDTO> findAll() {
        return pastureRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public PastureDTO findById(Integer id) {
        return toDTO(getPastureOrThrow(id));
    }

    public PastureDTO create(PastureRequestDTO request) {
        Farm farm = findFarmOrThrow(request.farmId());

        Pasture pasture = new Pasture();
        pasture.setType(request.type());
        pasture.setMediumSize(request.mediumSize());
        pasture.setIsActive(request.isActive());
        pasture.setFarm(farm);

        return toDTO(pastureRepository.save(pasture));
    }

    public PastureDTO update(Integer id, PastureRequestDTO request) {
        Pasture pasture = getPastureOrThrow(id);
        pasture.setType(request.type());
        pasture.setMediumSize(request.mediumSize());
        pasture.setIsActive(request.isActive());
        pasture.setFarm(findFarmOrThrow(request.farmId()));

        return toDTO(pastureRepository.save(pasture));
    }

    public void delete(Integer id) {
        pastureRepository.delete(getPastureOrThrow(id));
    }

    private Pasture getPastureOrThrow(Integer id) {
        return pastureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Piquete não encontrado com id: " + id));
    }

    private Farm findFarmOrThrow(Integer id) {
        return farmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fazenda não encontrada com id: " + id));
    }

    private PastureDTO toDTO(Pasture pasture) {
        List<AnimalDTO> animalDTOs = pasture.getAnimals() == null
                ? List.of()
                : pasture.getAnimals().stream()
                    .map(animal -> new AnimalDTO(
                            animal.getId(),
                            animal.getWeight(),
                            animal.getRace() != null
                                    ? new RaceDTO(animal.getRace().getId(), animal.getRace().getName(), animal.getRace().getMediumHeight())
                                    : null,
                            pasture.getId()
                    ))
                    .toList();

        return new PastureDTO(
                pasture.getId(),
                pasture.getType(),
                pasture.getMediumSize(),
                pasture.getIsActive(),
                pasture.getFarm() != null ? pasture.getFarm().getId() : null,
                animalDTOs
        );
    }
}
