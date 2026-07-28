package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Farm;
import com.source.lopefarm.Entity.User;
import com.source.lopefarm.dto.UserDTO;
import com.source.lopefarm.dto.UserRequestDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.FarmRepository;
import com.source.lopefarm.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final FarmRepository farmRepository;
    private final PasswordEncoder passwordEncoder;

    public List<UserDTO> findAll() {
        return userRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    public UserDTO findById(Integer id) {
        return toDTO(getUserOrThrow(id));
    }

    public UserDTO create(UserRequestDTO request) {
        Farm farm = findFarmOrThrow(request.farmId());

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setFarm(farm);

        return toDTO(userRepository.save(user));
    }

    public UserDTO update(Integer id, UserRequestDTO request) {
        User user = getUserOrThrow(id);
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setFarm(findFarmOrThrow(request.farmId()));

        return toDTO(userRepository.save(user));
    }

    public void delete(Integer id) {
        userRepository.delete(getUserOrThrow(id));
    }

    private User getUserOrThrow(Integer id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com id: " + id));
    }

    private Farm findFarmOrThrow(Integer id) {
        return farmRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Fazenda não encontrada com id: " + id));
    }

    private UserDTO toDTO(User user) {
        return new UserDTO(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getRole(),
                user.getFarm() != null ? user.getFarm().getId() : null
        );
    }
}
