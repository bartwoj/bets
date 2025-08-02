package com.sporty.bets.runner;

import com.sporty.bets.model.Jackpot;
import com.sporty.bets.model.enums.ContributionType;
import com.sporty.bets.model.enums.RewardType;
import com.sporty.bets.repository.JackpotRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class DataInitializer implements CommandLineRunner {
    
    private final JackpotRepository jackpotRepository;

    public DataInitializer(JackpotRepository jackpotRepository) {
        this.jackpotRepository = jackpotRepository;
    }

    @Override
    public void run(String... args) {
        if (jackpotRepository.count() == 0) {
            // Fixed contribution and reward jackpot
            Jackpot fixedJackpot = new Jackpot();
            fixedJackpot.setId("JACKPOT_001");
            fixedJackpot.setInitialPoolValue(BigDecimal.valueOf(1000));
            fixedJackpot.setCurrentPoolValue(BigDecimal.valueOf(1000));
            fixedJackpot.setContributionType(ContributionType.FIXED);
            fixedJackpot.setContributionPercentage(BigDecimal.valueOf(5)); // 5%
            fixedJackpot.setRewardType(RewardType.FIXED);
            fixedJackpot.setRewardPercentage(BigDecimal.valueOf(0.1)); // 0.1% chance
            
            // Variable contribution and reward jackpot
            Jackpot variableJackpot = new Jackpot();
            variableJackpot.setId("JACKPOT_002");
            variableJackpot.setInitialPoolValue(BigDecimal.valueOf(500));
            variableJackpot.setCurrentPoolValue(BigDecimal.valueOf(500));
            variableJackpot.setContributionType(ContributionType.VARIABLE);
            variableJackpot.setContributionPercentage(BigDecimal.valueOf(10)); // Starting at 10%
            variableJackpot.setRewardType(RewardType.VARIABLE);
            variableJackpot.setRewardPercentage(BigDecimal.valueOf(0.05)); // Starting at 0.05%
            variableJackpot.setRewardLimit(BigDecimal.valueOf(10000)); // 100% chance at 10k
            
            jackpotRepository.save(fixedJackpot);
            jackpotRepository.save(variableJackpot);
        }
    }
}