package com.shopping.entity;

import javax.persistence.*;
import java.util.Date;

/**
 * 价格历史记录实体
 */
@Entity
@Table(name="price_history")
public class PriceHistory {
    private int id;
    private int productId;
    private double oldPrice;
    private double newPrice;
    private String reason;
    private Date changeTime;
    private String changedBy;
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    @Column(name="product_id", nullable = false)
    public int getProductId() {
        return productId;
    }
    
    public void setProductId(int productId) {
        this.productId = productId;
    }
    
    @Column(name="old_price", precision = 10, scale = 2)
    public double getOldPrice() {
        return oldPrice;
    }
    
    public void setOldPrice(double oldPrice) {
        this.oldPrice = oldPrice;
    }
    
    @Column(name="new_price", precision = 10, scale = 2, nullable = false)
    public double getNewPrice() {
        return newPrice;
    }
    
    public void setNewPrice(double newPrice) {
        this.newPrice = newPrice;
    }
    
    @Column(name="reason", length = 255)
    public String getReason() {
        return reason;
    }
    
    public void setReason(String reason) {
        this.reason = reason;
    }
    
    @Column(name="change_time")
    @Temporal(TemporalType.TIMESTAMP)
    public Date getChangeTime() {
        return changeTime;
    }
    
    public void setChangeTime(Date changeTime) {
        this.changeTime = changeTime;
    }
    
    @Column(name="changed_by", length = 50)
    public String getChangedBy() {
        return changedBy;
    }
    
    public void setChangedBy(String changedBy) {
        this.changedBy = changedBy;
    }
}
