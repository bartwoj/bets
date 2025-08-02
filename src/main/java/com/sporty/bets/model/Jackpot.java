package com.sporty.bets.model;

import com.sporty.bets.model.enums.ContributionType;
import com.sporty.bets.model.enums.RewardType;
import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

import static com.sporty.bets.model.TableNames.JACKPOTS;

@Entity
@Table(name = JACKPOTS)
public class Jackpot {
    @Id
    private String id;
    
    @Column(nullable = false)
    private BigDecimal initialPoolValue;
    
    @Column(nullable = false)
    private BigDecimal currentPoolValue;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private ContributionType contributionType;
    
    @Column(nullable = false)
    private BigDecimal contributionPercentage;
    
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private RewardType rewardType;
    
    @Column(nullable = false)
    private BigDecimal rewardPercentage;
    
    @Column
    private BigDecimal rewardLimit;
    
    @Column(nullable = false)
    private LocalDateTime createdAt;
    
    @Column(nullable = false)
    private LocalDateTime updatedAt;

    public Jackpot() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    
    public BigDecimal getInitialPoolValue() { return initialPoolValue; }
    public void setInitialPoolValue(BigDecimal initialPoolValue) { this.initialPoolValue = initialPoolValue; }
    
    public BigDecimal getCurrentPoolValue() { return currentPoolValue; }
    public void setCurrentPoolValue(BigDecimal currentPoolValue) { this.currentPoolValue = currentPoolValue; }
    
    public ContributionType getContributionType() { return contributionType; }
    public void setContributionType(ContributionType contributionType) { this.contributionType = contributionType; }
    
    public BigDecimal getContributionPercentage() { return contributionPercentage; }
    public void setContributionPercentage(BigDecimal contributionPercentage) { this.contributionPercentage = contributionPercentage; }
    
    public RewardType getRewardType() { return rewardType; }
    public void setRewardType(RewardType rewardType) { this.rewardType = rewardType; }
    
    public BigDecimal getRewardPercentage() { return rewardPercentage; }
    public void setRewardPercentage(BigDecimal rewardPercentage) { this.rewardPercentage = rewardPercentage; }
    
    public BigDecimal getRewardLimit() { return rewardLimit; }
    public void setRewardLimit(BigDecimal rewardLimit) { this.rewardLimit = rewardLimit; }
    
    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    
    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
    
    @PreUpdate
    public void onUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}