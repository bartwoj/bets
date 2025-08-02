package com.sporty.bets.controller;

import com.sporty.bets.service.JackpotService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.Optional;

import static com.sporty.bets.controller.RestEndpoints.JACKPOTS;

@RestController
@RequestMapping(JACKPOTS)
public class JackpotController {
    
    private final JackpotService jackpotService;

    public JackpotController(JackpotService jackpotService) {
        this.jackpotService = jackpotService;
    }

    @GetMapping("/evaluate/{betId}")
    public ResponseEntity<Map<String, Object>> evaluateReward(@PathVariable String betId) {
        Optional<BigDecimal> reward = jackpotService.evaluateReward(betId);
        
        if (reward.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        
        boolean hasWon = reward.get().compareTo(BigDecimal.ZERO) > 0;
        
        return ResponseEntity.ok(Map.of(
            "betId", betId,
            "hasWon", hasWon,
            "rewardAmount", reward.get()
        ));
    }
}