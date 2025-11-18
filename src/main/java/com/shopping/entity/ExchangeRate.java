package com.shopping.entity;

import javax.persistence.*;
import java.util.Date;

/**
 * 汇率实体
 */
@Entity
@Table(name="exchange_rate")
public class ExchangeRate {
    private int id;
    private String fromCurrency; // 源货币代码
    private String toCurrency; // 目标货币代码
    private double rate; // 汇率
    private Date updateTime; // 更新时间
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    @Column(name="from_currency", nullable = false)
    public String getFromCurrency() {
        return fromCurrency;
    }
    
    public void setFromCurrency(String fromCurrency) {
        this.fromCurrency = fromCurrency;
    }
    
    @Column(name="to_currency", nullable = false)
    public String getToCurrency() {
        return toCurrency;
    }
    
    public void setToCurrency(String toCurrency) {
        this.toCurrency = toCurrency;
    }
    
    @Column(name="rate", precision = 10, scale = 6)
    public double getRate() {
        return rate;
    }
    
    public void setRate(double rate) {
        this.rate = rate;
    }
    
    @Column(name="update_time")
    @Temporal(TemporalType.TIMESTAMP)
    public Date getUpdateTime() {
        return updateTime;
    }
    
    public void setUpdateTime(Date updateTime) {
        this.updateTime = updateTime;
    }
}