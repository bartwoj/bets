package com.sporty.bets.messaging.consumer;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.sporty.bets.model.Bet;
import com.sporty.bets.service.JackpotService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import static com.sporty.bets.messaging.KafkaTopics.JACKPOT_BETS;

@Service
public class KafkaConsumerService {
    
    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);
    
    private final ObjectMapper objectMapper;
    private final JackpotService jackpotService;

    public KafkaConsumerService(ObjectMapper objectMapper, JackpotService jackpotService) {
        this.objectMapper = objectMapper;
        this.jackpotService = jackpotService;
    }

    @KafkaListener(topics = JACKPOT_BETS, groupId = "bets-group")
    public void consumeBet(String betMessage) {
        try {
            logger.info("Received bet message: {}", betMessage);
            Bet bet = objectMapper.readValue(betMessage, Bet.class);
            jackpotService.processBet(bet);
            logger.info("Successfully processed bet: {}", bet.getBetId());
        } catch (Exception e) {
            logger.error("Error processing bet message: {}", e.getMessage());
        }
    }
}