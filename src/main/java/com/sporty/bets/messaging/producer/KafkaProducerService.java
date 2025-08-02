package com.sporty.bets.messaging.producer;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.sporty.bets.model.Bet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import static com.sporty.bets.messaging.KafkaTopics.JACKPOT_BETS;

@Service
public class KafkaProducerService {
    
    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    private final KafkaTemplate<String, String> kafkaTemplate;
    private final ObjectMapper objectMapper;

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate, ObjectMapper objectMapper) {
        this.kafkaTemplate = kafkaTemplate;
        this.objectMapper = objectMapper;
    }

    public void publishBet(Bet bet) {
        try {
            String betJson = objectMapper.writeValueAsString(bet);
            kafkaTemplate.send(JACKPOT_BETS, bet.getBetId(), betJson);
            logger.info("Published bet to Kafka: {}", betJson);
        } catch (JsonProcessingException e) {
            logger.error("Error serializing bet: {}", e.getMessage());
            logger.info("Bet payload (mock): BetId={}, UserId={}, JackpotId={}, Amount={}",
                bet.getBetId(), bet.getUserId(), bet.getJackpotId(), bet.getBetAmount());
        }
    }
}