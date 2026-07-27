package com.newinntech.votingsystem.controller;

import com.newinntech.votingsystem.dto.CandidateDTOs.*;
import com.newinntech.votingsystem.service.CandidateService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/candidates")
@Tag(name = "Candidatos", description = "Gestión de Candidatos")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    @SecurityRequirement(name = "Bearer Authentication")
    @Operation(summary = "Registrar un candidato (Requiere Token JWT)")
    public ResponseEntity<CandidateRes> registerCandidate(@Valid @RequestBody CandidateReq req) {
        return new ResponseEntity<>(candidateService.registerCandidate(req), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener lista paginada de candidatos (Público)")
    public ResponseEntity<Page<CandidateRes>> getAllCandidates(Pageable pageable) {
        return ResponseEntity.ok(candidateService.getAllCandidates(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener candidato por ID (Público)")
    public ResponseEntity<CandidateRes> getCandidateById(@PathVariable UUID id) {
        return ResponseEntity.ok(candidateService.getCandidateById(id));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "Bearer Authentication")
    @Operation(summary = "Eliminar un candidato (Requiere Token JWT)")
    public ResponseEntity<Void> deleteCandidate(@PathVariable UUID id) {
        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }
}