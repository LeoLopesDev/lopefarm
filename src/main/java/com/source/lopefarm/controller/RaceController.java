package com.source.lopefarm.controller;

import com.source.lopefarm.dto.RaceDTO;
import com.source.lopefarm.dto.RaceRequestDTO;
import com.source.lopefarm.service.RaceService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/races")
@RequiredArgsConstructor
public class RaceController {

    private final RaceService raceService;

    @GetMapping
    public ResponseEntity<List<RaceDTO>> findAll() {
        return ResponseEntity.ok(raceService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<RaceDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(raceService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<RaceDTO> create(@RequestBody @Valid RaceRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(raceService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<RaceDTO> update(@PathVariable Integer id, @RequestBody @Valid RaceRequestDTO request) {
        return ResponseEntity.ok(raceService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        raceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
