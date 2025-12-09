package com.pubg.backend.dtos;

import java.util.UUID;

import lombok.Data;

public class LeaderboardScoreDto {
    @Data
    public static class LeaderboardScoreRequest {
        private String gameId;
        private UUID playerId;
        private String country;
        private Integer score;
    }

    @Data
    public static class LeaderboardScoreResponse {
        private UUID playerId;
        private String country;
        private Integer score;
    }
}