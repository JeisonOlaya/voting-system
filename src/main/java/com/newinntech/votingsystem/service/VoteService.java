package com.newinntech.votingsystem.service;

import com.newinntech.votingsystem.dto.VoteDTOs.*;
import com.newinntech.votingsystem.exception.CustomExceptions.BadRequestException;
import com.newinntech.votingsystem.exception.CustomExceptions.ResourceNotFoundException;
import com.newinntech.votingsystem.model.Candidate;
import com.newinntech.votingsystem.model.Vote;
import com.newinntech.votingsystem.model.Voter;
import com.newinntech.votingsystem.repository.CandidateRepository;
import com.newinntech.votingsystem.repository.VoteRepository;
import com.newinntech.votingsystem.repository.VoterRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class VoteService {

    private final VoteRepository voteRepository;
    private final VoterRepository voterRepository;
    private final CandidateRepository candidateRepository;

    public VoteService(VoteRepository voteRepository, VoterRepository voterRepository, CandidateRepository candidateRepository) {
        this.voteRepository = voteRepository;
        this.voterRepository = voterRepository;
        this.candidateRepository = candidateRepository;
    }

    @Transactional
    public VoteRes castVote(VoteReq req) {
        Voter voter = voterRepository.findById(req.voterId())
                .orElseThrow(() -> new ResourceNotFoundException("Votante no encontrado."));

        if (voter.getHasVoted()) {
            throw new BadRequestException("Este votante ya ha emitido su voto. Solo se permite un voto por persona.");
        }

        Candidate candidate = candidateRepository.findById(req.candidateId())
                .orElseThrow(() -> new ResourceNotFoundException("Candidato no encontrado."));

        // 1. Registrar voto
        Vote vote = Vote.builder().voter(voter).candidate(candidate).build();
        Vote savedVote = voteRepository.save(vote);

        // 2. Actualizar estado del votante
        voter.setHasVoted(true);
        voterRepository.save(voter);

        // 3. Incrementar votos del candidato
        candidate.setVotes(candidate.getVotes() + 1);
        candidateRepository.save(candidate);

        return new VoteRes(savedVote.getId(), voter.getId(), candidate.getId());
    }

    public List<VoteRes> getAllVotes() {
        return voteRepository.findAll().stream()
                .map(v -> new VoteRes(v.getId(), v.getVoter().getId(), v.getCandidate().getId()))
                .collect(Collectors.toList());
    }

    public VoteStatistics getStatistics() {
        long totalVotes = voteRepository.count();
        List<Candidate> candidates = candidateRepository.findAll();

        List<CandidateStats> stats = candidates.stream().map(c -> {
            double percentage = totalVotes == 0 ? 0.0 : ((double) c.getVotes() / totalVotes) * 100;
            return new CandidateStats(c.getName(), c.getVotes(), Math.round(percentage * 100.0) / 100.0);
        }).collect(Collectors.toList());

        return new VoteStatistics(stats, totalVotes);
    }
}