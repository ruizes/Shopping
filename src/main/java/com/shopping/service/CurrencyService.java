package com.shopping.service;

import com.shopping.entity.Currency;
import com.shopping.entity.ExchangeRate;

import java.util.List;

/**
 * 货币服务接口
 */
public interface CurrencyService {
    
    /**
     * 获取所有货币
     * @return 货币列表
     */
    List<Currency> getAllCurrencies();
    
    /**
     * 根据代码获取货币
     * @param code 货币代码
     * @return 货币对象
     */
    Currency getCurrencyByCode(String code);
    
    /**
     * 获取默认货币
     * @return 默认货币
     */
    Currency getDefaultCurrency();
    
    /**
     * 添加货币
     * @param currency 货币对象
     */
    void addCurrency(Currency currency);
    
    /**
     * 更新货币
     * @param currency 货币对象
     * @return 是否更新成功
     */
    boolean updateCurrency(Currency currency);
    
    /**
     * 获取汇率
     * @param fromCurrency 源货币代码
     * @param toCurrency 目标货币代码
     * @return 汇率对象
     */
    ExchangeRate getExchangeRate(String fromCurrency, String toCurrency);
    
    /**
     * 更新汇率
     * @param exchangeRate 汇率对象
     * @return 是否更新成功
     */
    boolean updateExchangeRate(ExchangeRate exchangeRate);
    
    /**
     * 转换货币
     * @param amount 金额
     * @param fromCurrency 源货币代码
     * @param toCurrency 目标货币代码
     * @return 转换后的金额
     */
    double convertCurrency(double amount, String fromCurrency, String toCurrency);
}
