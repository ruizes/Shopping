package com.shopping.dao;

import com.shopping.entity.ExchangeRate;

import java.util.List;

public interface ExchangeRateDao {
    List<ExchangeRate> getAllExchangeRates();
    ExchangeRate getExchangeRate(String fromCurrency, String toCurrency);
    void addExchangeRate(ExchangeRate exchangeRate);
    boolean updateExchangeRate(ExchangeRate exchangeRate);
    boolean deleteExchangeRate(int id);
}
