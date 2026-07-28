package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Farm;
import com.source.lopefarm.dto.FarmDTO;
import com.source.lopefarm.dto.FarmRequestDTO;
import com.source.lopefarm.dto.PastureDTO;
import com.source.lopefarm.dto.UserDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.FarmRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class FarmService {

    private final FarmRepository farmRepository;

    public List<FarmDTO> findAll() {
        return farmRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public FarmDTO findById(Integer id) {
        return toDTO(getFarmOrThrow(id));
    }

    public FarmDTO create(FarmRequestDTO request) {
        Farm farm = new Farm();
        farm.setFullSize(request.fullSize());
        farm.setParts(request.parts());
        return toDTO(farmRepository.save(farm));
    }

    public FarmDTO update(Integer id, FarmRequestDTO request) {
        Farm farm = getFarmOrThrow(id);
        farm.setFullSize(request.fullSize());
        farm.setParts(request.parts());
        return toDTO(farmRepository.save(farm));
    }

    public void delete(Integer id) {
        farmRepository.delete(getFarmOrThrow(id));
    }

    private Farm getFarmOrThrow(Integer id) {
        return farmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fazenda não encontrada com id: " + id));
    }

    private FarmDTO toDTO(Farm farm) {
        List<UserDTO> userDTOs = farm.getUsers() == null
                ? List.of()
                : farm.getUsers().stream()
                    .map(u -> new UserDTO(u.getId(), u.getName(), u.getEmail(), u.getRole(), farm.getId()))
                    .toList();

        List<PastureDTO> pastureDTOs = farm.getPastures() == null
                ? List.of()
                : farm.getPastures().stream()
                    .map(p -> new PastureDTO(p.getId(), p.getType(), p.getMediumSize(), p.getIsActive(), farm.getId(), List.of()))
                    .toList();

        return new FarmDTO(
                farm.getId(),
                farm.getFullSize(),
                farm.getParts(),
                farm.getCreatedAt(),
                farm.getUpdatedAt(),
                userDTOs,
                pastureDTOs
        );
    }
}
