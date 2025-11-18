package com.shopping.entity;

import javax.persistence.*;
import java.util.Date;

/**
 * 物流信息实体
 */
@Entity
@Table(name="logistics_info")
public class LogisticsInfo {
    private int id;
    private String orderNumber; // 订单号
    private String logisticsCompany; // 物流公司
    private String trackingNumber; // 运单号
    private String status; // 物流状态
    private String location; // 当前位置
    private String description; // 状态描述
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
    
    @Column(name="order_number", nullable = false)
    public String getOrderNumber() {
        return orderNumber;
    }
    
    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber;
    }
    
    @Column(name="logistics_company")
    public String getLogisticsCompany() {
        return logisticsCompany;
    }
    
    public void setLogisticsCompany(String logisticsCompany) {
        this.logisticsCompany = logisticsCompany;
    }
    
    @Column(name="tracking_number", unique = true)
    public String getTrackingNumber() {
        return trackingNumber;
    }
    
    public void setTrackingNumber(String trackingNumber) {
        this.trackingNumber = trackingNumber;
    }
    
    @Column(name="status")
    public String getStatus() {
        return status;
    }
    
    public void setStatus(String status) {
        this.status = status;
    }
    
    @Column(name="location")
    public String getLocation() {
        return location;
    }
    
    public void setLocation(String location) {
        this.location = location;
    }
    
    @Column(name="description")
    public String getDescription() {
        return description;
    }
    
    public void setDescription(String description) {
        this.description = description;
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