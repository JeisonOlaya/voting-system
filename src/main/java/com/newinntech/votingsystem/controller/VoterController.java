package com.newinntech.votingsystem.controller;

import com.newinntech.votingsystem.dto.VoterDTOs.*;
import com.newinntech.votingsystem.service.VoterService;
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
@RequestMapping("/voters")
@Tag(name = "Votantes", description = "Gestión de Votantes")
public class VoterController {

    private final VoterService voterService;

    public VoterController(VoterService voterService) {
        this.voterService = voterService;
    }

    @PostMapping
    @SecurityRequirement(name = "Bearer Authentication")
    @Operation(summary = "Registrar un nuevo votante (Requiere Token JWT)")
    public ResponseEntity<VoterRes> registerVoter(@Valid @RequestBody VoterReq req) {
        return new ResponseEntity<>(voterService.registerVoter(req), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener lista paginada de votantes (Público)")
    public ResponseEntity<Page<VoterRes>> getAllVoters(Pageable pageable) {
        return ResponseEntity.ok(voterService.getAllVoters(pageable));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener votante por ID (Público)")
    public ResponseEntity<VoterRes> getVoterById(@PathVariable UUID id) {
        return ResponseEntity.ok(voterService.getVoterById(id));
    }

    @DeleteMapping("/{id}")
    @SecurityRequirement(name = "Bearer Authentication")
    @Operation(summary = "Eliminar un votante (Requiere Token JWT)")
    public ResponseEntity<Void> deleteVoter(@PathVariable UUID id) {
        voterService.deleteVoter(id);
        return ResponseEntity.noContent().build();
    }
}