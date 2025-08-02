package com.sporty.bets.model;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sporty.bets.model.TableNames.JACKPOT_REWARDS;

@Entity
@Table(name = JACKPOT_REWARDS)
public class JackpotReward {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false)
    private String betId;
    
    @Column(nullable = false)
    private String userId;
    
    @Column(nullable = false)
    private String jackpotId;
    
    @Column(nullable = false)
    private BigDecimal jackpotRewardAmount;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;

    public JackpotReward() {
        this.createdAt = LocalDateTime.now();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getBetId() { return betId; }
    public void setBetId(String betId) { this.betId = betId; }
    
    public String getUserId() { return userId; }
    public void setUserId(String userId) { this.userId = userId; }
    
    public String getJackpotId() { return jackpotId; }
    public void setJackpotId(String jackpotId) { this.jackpotId = jackpotId; }
    
    public BigDecimal getJackpotRewardAmount() { return jackpotRewardAmount; }
    public void setJackpotRewardAmount(BigDecimal jackpotRewardAmount) { this.jackpotRewardAmount = jackpotRewardAmount; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}