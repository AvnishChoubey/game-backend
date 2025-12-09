package com.pubg.backend.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.pubg.backend.dtos.LeaderboardScoreDto.*;
import com.pubg.backend.services.LeaderboardScoreService;

@RestController
@RequestMapping("api/v1/leaderboard")
public class LeaderboardScoreController {
    @Autowired LeaderboardScoreService leaderboardScoreService;

    @PostMapping("/submit")
    public ResponseEntity<LeaderboardScoreResponse> submit(@RequestBody LeaderboardScoreRequest request) {
        return leaderboardScoreService.submitScore(request);
    }


    @GetMapping("/{gameId}")
    public ResponseEntity<List<LeaderboardScoreResponse>> topXGlobal(@PathVariable String gameId, @RequestParam(defaultValue = "50") int limit) {
        return leaderboardScoreService.topXGlobal(gameId, limit);
    }

    @GetMapping("/{gameId}/country")
    public ResponseEntity<List<LeaderboardScoreResponse>> topXOfCountry(@PathVariable String gameId, @RequestParam(defaultValue = "50") int limit, @RequestParam(required = false) String country) {
        return leaderboardScoreService.topXOfCountry(gameId, limit, country);
    }
}
