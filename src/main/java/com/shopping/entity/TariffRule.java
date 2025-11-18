package com.shopping.entity;

import javax.persistence.*;

/**
 * 关税规则实体
 */
@Entity
@Table(name="tariff_rule")
public class TariffRule {
    private int id;
    private String countryCode; // 国家代码
    private String productCategory; // 产品类别
    private double tariffRate; // 关税率（百分比）
    private double minimumThreshold; // 最低征税阈值
    private double maximumThreshold; // 最高征税阈值
    private boolean isActive; // 是否有效
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    @Column(name="country_code", nullable = false)
    public String getCountryCode() {
        return countryCode;
    }
    
    public void setCountryCode(String countryCode) {
        this.countryCode = countryCode;
    }
    
    @Column(name="product_category")
    public String getProductCategory() {
        return productCategory;
    }
    
    public void setProductCategory(String productCategory) {
        this.productCategory = productCategory;
    }
    
    @Column(name="tariff_rate", precision = 5, scale = 2)
    public double getTariffRate() {
        return tariffRate;
    }
    
    public void setTariffRate(double tariffRate) {
        this.tariffRate = tariffRate;
    }
    
    @Column(name="minimum_threshold", precision = 10, scale = 2)
    public double getMinimumThreshold() {
        return minimumThreshold;
    }
    
    public void setMinimumThreshold(double minimumThreshold) {
        this.minimumThreshold = minimumThreshold;
    }
    
    @Column(name="maximum_threshold", precision = 10, scale = 2)
    public double getMaximumThreshold() {
        return maximumThreshold;
    }
    
    public void setMaximumThreshold(double maximumThreshold) {
        this.maximumThreshold = maximumThreshold;
    }
    
    @Column(name="is_active")
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}