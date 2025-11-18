package com.shopping.dao;

import com.shopping.entity.Currency;

import java.util.List;

public interface CurrencyDao {
    List<Currency> getAllCurrencies();
    Currency getCurrencyByCode(String code);
    Currency getDefaultCurrency();
    void addCurrency(Currency currency);
    boolean updateCurrency(Currency currency);
    boolean deleteCurrency(int id);
}
