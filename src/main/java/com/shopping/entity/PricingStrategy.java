package com.shopping.entity;

import javax.persistence.*;

/**
 * 价格调整策略实体
 */
@Entity
@Table(name="pricing_strategy")
public class PricingStrategy {
    private int id;
    private String strategyName;
    private String strategyType;
    private String condition;
    private double adjustmentRate;
    private double minimumPrice;
    private double maximumPrice;
    private boolean isActive;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    @Column(name="strategy_name", nullable = false)
    public String getStrategyName() {
        return strategyName;
    }
    
    public void setStrategyName(String strategyName) {
        this.strategyName = strategyName;
    }
    
    @Column(name="strategy_type", nullable = false)
    public String getStrategyType() {
        return strategyType;
    }
    
    public void setStrategyType(String strategyType) {
        this.strategyType = strategyType;
    }
    
    @Column(name="condition", length = 500)
    public String getCondition() {
        return condition;
    }
    
    public void setCondition(String condition) {
        this.condition = condition;
    }
    
    @Column(name="adjustment_rate", precision = 5, scale = 2)
    public double getAdjustmentRate() {
        return adjustmentRate;
    }
    
    public void setAdjustmentRate(double adjustmentRate) {
        this.adjustmentRate = adjustmentRate;
    }
    
    @Column(name="minimum_price", precision = 10, scale = 2)
    public double getMinimumPrice() {
        return minimumPrice;
    }
    
    public void setMinimumPrice(double minimumPrice) {
        this.minimumPrice = minimumPrice;
    }
    
    @Column(name="maximum_price", precision = 10, scale = 2)
    public double getMaximumPrice() {
        return maximumPrice;
    }
    
    public void setMaximumPrice(double maximumPrice) {
        this.maximumPrice = maximumPrice;
    }
    
    @Column(name="is_active")
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}
