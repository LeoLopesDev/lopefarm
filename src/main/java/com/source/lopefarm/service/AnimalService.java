package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Animal;
import com.source.lopefarm.Entity.Pasture;
import com.source.lopefarm.Entity.Race;
import com.source.lopefarm.dto.AnimalDTO;
import com.source.lopefarm.dto.AnimalRequestDTO;
import com.source.lopefarm.dto.RaceDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.AnimalRepository;
import com.source.lopefarm.repository.PastureRepository;
import com.source.lopefarm.repository.RaceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AnimalService {

    private final AnimalRepository animalRepository;
    private final RaceRepository raceRepository;
    private final PastureRepository pastureRepository;

    public List<AnimalDTO> findAll() {
        return animalRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public AnimalDTO findById(Integer id) {
        return toDTO(getAnimalOrThrow(id));
    }

    public AnimalDTO create(AnimalRequestDTO request) {
        Race race = findRaceOrThrow(request.raceId());
        Pasture pasture = findPastureOrThrow(request.pastureId());

        Animal animal = new Animal();
        animal.setWeight(request.weight());
        animal.setRace(race);
        animal.setPasture(pasture);

        return toDTO(animalRepository.save(animal));
    }

    public AnimalDTO update(Integer id, AnimalRequestDTO request) {
        Animal animal = getAnimalOrThrow(id);
        animal.setWeight(request.weight());
        animal.setRace(findRaceOrThrow(request.raceId()));
        animal.setPasture(findPastureOrThrow(request.pastureId()));

        return toDTO(animalRepository.save(animal));
    }

    public void delete(Integer id) {
        animalRepository.delete(getAnimalOrThrow(id));
    }

    private Animal getAnimalOrThrow(Integer id) {
        return animalRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Animal não encontrado com id: " + id));
    }

    private Race findRaceOrThrow(Integer id) {
        return raceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Raça não encontrada com id: " + id));
    }

    private Pasture findPastureOrThrow(Integer id) {
        return pastureRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Piquete não encontrado com id: " + id));
    }

    private AnimalDTO toDTO(Animal animal) {
        RaceDTO raceDTO = animal.getRace() != null
                ? new RaceDTO(animal.getRace().getId(), animal.getRace().getName(), animal.getRace().getMediumHeight())
                : null;

        return new AnimalDTO(
                animal.getId(),
                animal.getWeight(),
                raceDTO,
                animal.getPasture() != null ? animal.getPasture().getId() : null
        );
    }
}
