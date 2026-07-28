package com.source.lopefarm.service;

import com.source.lopefarm.Entity.Farm;
import com.source.lopefarm.Entity.User;
import com.source.lopefarm.dto.AuthResponseDTO;
import com.source.lopefarm.dto.LoginRequestDTO;
import com.source.lopefarm.dto.RegisterRequestDTO;
import com.source.lopefarm.exception.ResourceNotFoundException;
import com.source.lopefarm.repository.FarmRepository;
import com.source.lopefarm.repository.UserRepository;
import com.source.lopefarm.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final FarmRepository farmRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public AuthResponseDTO register(RegisterRequestDTO request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Já existe um usuário com este e-mail");
        }

        Farm farm = farmRepository.findById(request.farmId())
                .orElseThrow(() -> new ResourceNotFoundException("Fazenda não encontrada com id: " + request.farmId()));

        User user = new User();
        user.setName(request.name());
        user.setEmail(request.email());
        user.setPassword(passwordEncoder.encode(request.password()));
        user.setRole(request.role());
        user.setFarm(farm);

        userRepository.save(user);

        String token = jwtService.generateToken(user);
        return new AuthResponseDTO(token, user.getId(), user.getName(), user.getEmail(), user.getRole().name());
    }

    public AuthResponseDTO login(LoginRequestDTO request) {
        // Lança BadCredentialsException automaticamente se e-mail/senha forem inválidos
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado com e-mail: " + request.email()));

        String token = jwtService.generateToken(user);
        return new AuthResponseDTO(token, user.getId(), user.getName(), user.getEmail(), user.getRole().name());
    }
}
