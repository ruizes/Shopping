package com.shopping.entity;

import javax.persistence.*;

/**
 * 货币实体
 */
@Entity
@Table(name="currency")
public class Currency {
    private int id;
    private String code; // 货币代码，如USD, EUR, CNY
    private String name; // 货币名称
    private String symbol; // 货币符号
    private boolean isDefault; // 是否为默认货币
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    public int getId() {
        return id;
    }
    
    public void setId(int id) {
        this.id = id;
    }
    
    @Column(name="code", unique = true, nullable = false)
    public String getCode() {
        return code;
    }
    
    public void setCode(String code) {
        this.code = code;
    }
    
    @Column(name="name", nullable = false)
    public String getName() {
        return name;
    }
    
    public void setName(String name) {
        this.name = name;
    }
    
    @Column(name="symbol")
    public String getSymbol() {
        return symbol;
    }
    
    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    
    @Column(name="is_default")
    public boolean isDefault() {
        return isDefault;
    }
    
    public void setDefault(boolean isDefault) {
        this.isDefault = isDefault;
    }
}