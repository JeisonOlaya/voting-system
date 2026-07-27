package com.newinntech.votingsystem.controller;

import com.newinntech.votingsystem.dto.VoteDTOs.*;
import com.newinntech.votingsystem.service.VoteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/votes")
@Tag(name = "Votos", description = "Gestión de Emisión y Estadísticas de Votos")
public class VoteController {

    private final VoteService voteService;

    public VoteController(VoteService voteService) {
        this.voteService = voteService;
    }

    @PostMapping
    @SecurityRequirement(name = "Bearer Authentication")
    @Operation(summary = "Emitir un voto (Requiere Token JWT)")
    public ResponseEntity<VoteRes> castVote(@Valid @RequestBody VoteReq req) {
        return new ResponseEntity<>(voteService.castVote(req), HttpStatus.CREATED);
    }

    @GetMapping
    @Operation(summary = "Obtener todos los votos emitidos (Público)")
    public ResponseEntity<List<VoteRes>> getAllVotes() {
        return ResponseEntity.ok(voteService.getAllVotes());
    }

    @GetMapping("/statistics")
    @Operation(summary = "Obtener estadísticas de la votación (Público)")
    public ResponseEntity<VoteStatistics> getStatistics() {
        return ResponseEntity.ok(voteService.getStatistics());
    }
}