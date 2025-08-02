package com.sporty.bets.service;


import com.sporty.bets.model.Bet;
import com.sporty.bets.model.Jackpot;
import com.sporty.bets.model.JackpotContribution;
import com.sporty.bets.model.JackpotReward;
import com.sporty.bets.model.enums.ContributionType;
import com.sporty.bets.model.enums.RewardType;
import com.sporty.bets.repository.JackpotContributionRepository;

import com.sporty.bets.repository.JackpotRepository;
import com.sporty.bets.repository.JackpotRewardRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Optional;
import java.util.Random;

@Service
public class JackpotService {
    
    private final JackpotRepository jackpotRepository;
    
    private final JackpotContributionRepository contributionRepository;
    
    private final JackpotRewardRepository rewardRepository;
    
    private final Random random = new Random();

    public JackpotService(JackpotRepository jackpotRepository, JackpotContributionRepository contributionRepository, JackpotRewardRepository rewardRepository) {
        this.jackpotRepository = jackpotRepository;
        this.contributionRepository = contributionRepository;
        this.rewardRepository = rewardRepository;
    }

    @Transactional
    public void processBet(Bet bet) {
        jackpotRepository.findById(bet.getJackpotId()).ifPresent(jackpot -> {
            BigDecimal contributionAmount = calculateContribution(jackpot, bet.getBetAmount());

            // Update jackpot pool
            jackpot.setCurrentPoolValue(jackpot.getCurrentPoolValue().add(contributionAmount));
            jackpotRepository.save(jackpot);

            // Save contribution record
            contributionRepository.save(
                    new JackpotContribution(
                        bet.getBetId(),
                        bet.getUserId(),
                        bet.getJackpotId(),
                        bet.getBetAmount(),
                        contributionAmount,
                        jackpot.getCurrentPoolValue()
            ));
        });
    }
    
    @Transactional
    public Optional<BigDecimal> evaluateReward(String betId) {
        return contributionRepository.findByBetId(betId)
                .flatMap(contribution -> jackpotRepository.findById(contribution.getJackpotId())
                        .map(jackpot -> {
                            System.out.println("HAS WON? " + random.nextDouble() * 100 + " " + calculateRewardChance(jackpot));
                            if (random.nextDouble() * 100 >= calculateRewardChance(jackpot)) {
                                return BigDecimal.ZERO;
                            }

                            // Winner case
                            BigDecimal rewardAmount = jackpot.getCurrentPoolValue();

                            JackpotReward reward = new JackpotReward();
                            reward.setBetId(betId);
                            reward.setUserId(contribution.getUserId());
                            reward.setJackpotId(contribution.getJackpotId());
                            reward.setJackpotRewardAmount(rewardAmount);

                            rewardRepository.save(reward);

                            // Reset jackpot to initial value
                            jackpot.setCurrentPoolValue(jackpot.getInitialPoolValue());
                            jackpotRepository.save(jackpot);

                            return rewardAmount;
                        }));
    }
    
    private BigDecimal calculateContribution(Jackpot jackpot, BigDecimal betAmount) {
        BigDecimal percentage = jackpot.getContributionPercentage();
        
        if (jackpot.getContributionType() == ContributionType.VARIABLE) {
            // Variable contribution: higher percentage when pool is lower
            BigDecimal poolRatio = jackpot.getCurrentPoolValue()
                .divide(jackpot.getInitialPoolValue(), 4, RoundingMode.HALF_UP);
            
            // Reduce percentage as pool grows (simple linear reduction)
            percentage = percentage.multiply(BigDecimal.ONE.subtract(poolRatio.multiply(BigDecimal.valueOf(0.5))));
            percentage = percentage.max(BigDecimal.valueOf(0.1)); // Minimum 0.1%
        }
        
        return betAmount.multiply(percentage).divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);
    }
    
    private double calculateRewardChance(Jackpot jackpot) {
        double baseChance = jackpot.getRewardPercentage().doubleValue();
        
        if (jackpot.getRewardType() != RewardType.VARIABLE) {
            return baseChance;
        }

        if (jackpot.getRewardLimit() != null &&
            jackpot.getCurrentPoolValue().compareTo(jackpot.getRewardLimit()) >= 0) {
            return 100.0; // 100% chance when limit is reached
        }

        // Variable chance: increases as pool grows
        double poolRatio = jackpot.getCurrentPoolValue()
            .divide(jackpot.getInitialPoolValue(), 4, RoundingMode.HALF_UP)
            .doubleValue();

        return baseChance * (1 + poolRatio);

    }
}