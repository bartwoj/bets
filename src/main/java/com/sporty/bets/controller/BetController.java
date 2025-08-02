package com.sporty.bets.controller;

import com.sporty.bets.messaging.producer.KafkaProducerService;
import com.sporty.bets.model.Bet;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import static com.sporty.bets.controller.RestEndpoints.BETS;

@RestController
@RequestMapping(BETS)
public class BetController {
    
    private final KafkaProducerService kafkaProducerService;

    public BetController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @PostMapping
    public ResponseEntity<String> publishBet(@Valid @RequestBody Bet bet) {
        kafkaProducerService.publishBet(bet);
        return ResponseEntity.ok("Bet published successfully");
    }
}