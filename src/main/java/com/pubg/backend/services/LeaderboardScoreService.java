package com.pubg.backend.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pubg.backend.dtos.LeaderboardScoreDto.*;
import com.pubg.backend.entities.LeaderboardScore;
import com.pubg.backend.entities.Player;
import com.pubg.backend.repositories.LeaderboardScoreRepository;
import com.pubg.backend.repositories.PlayerRepository;

@Service
public class LeaderboardScoreService {
    @Autowired LeaderboardScoreRepository leaderboardScoreRepository;
    @Autowired PlayerRepository playerRepository;

    @Transactional
    public ResponseEntity<LeaderboardScoreResponse> submitScore(LeaderboardScoreRequest request) {
        Optional<Player> optionalPlayer = playerRepository.findById(request.getPlayerId());
        if(optionalPlayer.isEmpty()) {
            throw new RuntimeException("Player not present");
        }
        LeaderboardScore newLeaderboardScore = LeaderboardScore.builder()
                                                            .player(optionalPlayer.get())
                                                            .game(request.getGameId())
                                                            .score(request.getScore())
                                                            .country(request.getCountry())
                                                            .build();
        LeaderboardScore addedLeaderboardScore = leaderboardScoreRepository.save(newLeaderboardScore);
        LeaderboardScoreResponse response = LeaderboardScoreToLeaderboardScoreResponse(addedLeaderboardScore);
        return ResponseEntity.ok(response);
    }

    @Cacheable(value = "leaderboards", key = "#gameId + '-' + #limit")
    public ResponseEntity<List<LeaderboardScoreResponse>> topXGlobal(String gameId, int limit) {
        List<LeaderboardScore> scores;
        scores = leaderboardScoreRepository
                    .findTopByGameIdOrderByScoreDesc(gameId, PageRequest.of(0, limit));

        List<LeaderboardScoreResponse> scoreResponses = scores.stream()
                .map(score -> LeaderboardScoreToLeaderboardScoreResponse(score))
                .toList();

        return ResponseEntity.ok(scoreResponses);
    }

    @Cacheable(value = "country_leaderboards", key = "#gameId + '-' + #country + '-' + #limit")
    public ResponseEntity<List<LeaderboardScoreResponse>> topXOfCountry(String gameId, int limit, String country) {
        List<LeaderboardScore> scores;
            scores = leaderboardScoreRepository
                    .findTopByGameIdAndCountryOrderByScoreDesc(gameId, country, PageRequest.of(0, limit));

        List<LeaderboardScoreResponse> scoreResponses = scores.stream()
                .map(score -> LeaderboardScoreToLeaderboardScoreResponse(score))
                .toList();

        return ResponseEntity.ok(scoreResponses);
    }


    public static LeaderboardScoreResponse LeaderboardScoreToLeaderboardScoreResponse(LeaderboardScore leaderboardScore) {
        LeaderboardScoreResponse response = new LeaderboardScoreResponse();
        response.setPlayerId(leaderboardScore.getPlayer().getId());
        response.setScore(leaderboardScore.getScore());
        response.setCountry(leaderboardScore.getCountry());
        return response;
    }
}
