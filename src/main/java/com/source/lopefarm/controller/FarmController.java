package com.source.lopefarm.controller;

import com.source.lopefarm.dto.FarmDTO;
import com.source.lopefarm.dto.FarmRequestDTO;
import com.source.lopefarm.service.FarmService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/farms")
@RequiredArgsConstructor
public class FarmController {

    private final FarmService farmService;

    @GetMapping
    public ResponseEntity<List<FarmDTO>> findAll() {
        return ResponseEntity.ok(farmService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<FarmDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(farmService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<FarmDTO> create(@RequestBody @Valid FarmRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(farmService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<FarmDTO> update(@PathVariable Integer id, @RequestBody @Valid FarmRequestDTO request) {
        return ResponseEntity.ok(farmService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        farmService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
