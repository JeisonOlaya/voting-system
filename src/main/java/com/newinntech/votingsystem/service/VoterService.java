package com.newinntech.votingsystem.service;

import com.newinntech.votingsystem.dto.VoterDTOs.VoterReq;
import com.newinntech.votingsystem.dto.VoterDTOs.VoterRes;
import com.newinntech.votingsystem.exception.CustomExceptions.BadRequestException;
import com.newinntech.votingsystem.exception.CustomExceptions.ResourceNotFoundException;
import com.newinntech.votingsystem.model.Voter;
import com.newinntech.votingsystem.repository.CandidateRepository;
import com.newinntech.votingsystem.repository.VoterRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class VoterService {

    private final VoterRepository voterRepository;
    private final CandidateRepository candidateRepository;

    public VoterService(VoterRepository voterRepository, CandidateRepository candidateRepository) {
        this.voterRepository = voterRepository;
        this.candidateRepository = candidateRepository;
    }

    public VoterRes registerVoter(VoterReq req) {
        if (voterRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Ya existe un votante con este email.");
        }
        if (candidateRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Este email pertenece a un candidato. Un candidato no puede registrarse como votante.");
        }

        Voter voter = Voter.builder()
                .name(req.name())
                .email(req.email())
                .hasVoted(false)
                .build();

        Voter savedVoter = voterRepository.save(voter);
        return mapToRes(savedVoter);
    }

    public Page<VoterRes> getAllVoters(Pageable pageable) {
        return voterRepository.findAll(pageable).map(this::mapToRes);
    }

    public VoterRes getVoterById(UUID id) {
        Voter voter = voterRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Votante no encontrado con id: " + id));
        return mapToRes(voter);
    }

    public void deleteVoter(UUID id) {
        if (!voterRepository.existsById(id)) {
            throw new ResourceNotFoundException("Votante no encontrado con id: " + id);
        }
        voterRepository.deleteById(id);
    }

    private VoterRes mapToRes(Voter v) {
        return new VoterRes(v.getId(), v.getName(), v.getEmail(), v.getHasVoted());
    }
}