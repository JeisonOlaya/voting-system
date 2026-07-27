package com.newinntech.votingsystem.service;

import com.newinntech.votingsystem.dto.CandidateDTOs.CandidateReq;
import com.newinntech.votingsystem.dto.CandidateDTOs.CandidateRes;
import com.newinntech.votingsystem.exception.CustomExceptions.BadRequestException;
import com.newinntech.votingsystem.exception.CustomExceptions.ResourceNotFoundException;
import com.newinntech.votingsystem.model.Candidate;
import com.newinntech.votingsystem.repository.CandidateRepository;
import com.newinntech.votingsystem.repository.VoterRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;
    private final VoterRepository voterRepository;

    public CandidateService(CandidateRepository candidateRepository, VoterRepository voterRepository) {
        this.candidateRepository = candidateRepository;
        this.voterRepository = voterRepository;
    }

    public CandidateRes registerCandidate(CandidateReq req) {
        if (candidateRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Ya existe un candidato con este email.");
        }
        if (voterRepository.existsByEmail(req.email())) {
            throw new BadRequestException("Este email pertenece a un votante. Un votante no puede ser candidato.");
        }

        Candidate candidate = Candidate.builder()
                .name(req.name())
                .email(req.email())
                .party(req.party())
                .votes(0)
                .build();

        Candidate savedCandidate = candidateRepository.save(candidate);
        return mapToRes(savedCandidate);
    }

    public Page<CandidateRes> getAllCandidates(Pageable pageable) {
        return candidateRepository.findAll(pageable).map(this::mapToRes);
    }

    public CandidateRes getCandidateById(UUID id) {
        Candidate candidate = candidateRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Candidato no encontrado con id: " + id));
        return mapToRes(candidate);
    }

    public void deleteCandidate(UUID id) {
        if (!candidateRepository.existsById(id)) {
            throw new ResourceNotFoundException("Candidato no encontrado con id: " + id);
        }
        candidateRepository.deleteById(id);
    }

    private CandidateRes mapToRes(Candidate c) {
        return new CandidateRes(c.getId(), c.getName(), c.getEmail(), c.getParty(), c.getVotes());
    }
}