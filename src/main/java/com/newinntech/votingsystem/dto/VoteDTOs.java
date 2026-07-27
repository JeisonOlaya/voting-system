package com.newinntech.votingsystem.dto;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public class VoteDTOs {
    public record VoteReq(
            @NotNull(message = "El ID del votante es obligatorio") UUID voterId,
            @NotNull(message = "El ID del candidato es obligatorio") UUID candidateId
    ) {}

    public record VoteRes(UUID id, UUID voterId, UUID candidateId) {}

    public record CandidateStats(String candidateName, Integer totalVotes, Double percentage) {}

    public record VoteStatistics(java.util.List<CandidateStats> candidateStats, Long totalVotersWhoVoted) {}
}