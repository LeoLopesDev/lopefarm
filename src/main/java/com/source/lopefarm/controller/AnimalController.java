package com.source.lopefarm.controller;

import com.source.lopefarm.dto.AnimalDTO;
import com.source.lopefarm.dto.AnimalRequestDTO;
import com.source.lopefarm.service.AnimalService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
@RequiredArgsConstructor
public class AnimalController {

    private final AnimalService animalService;

    @GetMapping
    public ResponseEntity<List<AnimalDTO>> findAll() {
        return ResponseEntity.ok(animalService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<AnimalDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(animalService.findById(id));
    }

    // Criação/edição liberada para quem lida com o manejo diário dos animais
    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER', 'EMPLOYEE', 'VETERINARIAN')")
    public ResponseEntity<AnimalDTO> create(@RequestBody @Valid AnimalRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(animalService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER', 'EMPLOYEE', 'VETERINARIAN')")
    public ResponseEntity<AnimalDTO> update(@PathVariable Integer id, @RequestBody @Valid AnimalRequestDTO request) {
        return ResponseEntity.ok(animalService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        animalService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
