package com.source.lopefarm.controller;

import com.source.lopefarm.dto.PastureDTO;
import com.source.lopefarm.dto.PastureRequestDTO;
import com.source.lopefarm.service.PastureService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pastures")
@RequiredArgsConstructor
public class PastureController {

    private final PastureService pastureService;

    @GetMapping
    public ResponseEntity<List<PastureDTO>> findAll() {
        return ResponseEntity.ok(pastureService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<PastureDTO> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(pastureService.findById(id));
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<PastureDTO> create(@RequestBody @Valid PastureRequestDTO request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(pastureService.create(request));
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasAnyRole('OWNER', 'MANAGER')")
    public ResponseEntity<PastureDTO> update(@PathVariable Integer id, @RequestBody @Valid PastureRequestDTO request) {
        return ResponseEntity.ok(pastureService.update(id, request));
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('OWNER')")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        pastureService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
