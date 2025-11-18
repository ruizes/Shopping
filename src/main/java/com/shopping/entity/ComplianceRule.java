package com.shopping.entity;

import javax.persistence.*;

/**
 * 合规性规则实体
 */
@Entity
@Table(name="compliance_rule")
public class ComplianceRule {
    private int id;
    private String countryCode; // 国家代码
    private String productCategory; // 产品类别
    private String ruleName; // 规则名称
    private String ruleDescription; // 规则描述
    private boolean isForbidden; // 是否禁止进口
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
    
    @Column(name="rule_name", nullable = false)
    public String getRuleName() {
        return ruleName;
    }
    
    public void setRuleName(String ruleName) {
        this.ruleName = ruleName;
    }
    
    @Column(name="rule_description")
    public String getRuleDescription() {
        return ruleDescription;
    }
    
    public void setRuleDescription(String ruleDescription) {
        this.ruleDescription = ruleDescription;
    }
    
    @Column(name="is_forbidden")
    public boolean isForbidden() {
        return isForbidden;
    }
    
    public void setForbidden(boolean isForbidden) {
        this.isForbidden = isForbidden;
    }
    
    @Column(name="is_active")
    public boolean isActive() {
        return isActive;
    }
    
    public void setActive(boolean isActive) {
        this.isActive = isActive;
    }
}