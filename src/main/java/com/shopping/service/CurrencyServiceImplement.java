package com.shopping.service;

import com.shopping.dao.CurrencyDao;
import com.shopping.dao.ExchangeRateDao;
import com.shopping.entity.Currency;
import com.shopping.entity.ExchangeRate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 货币服务实现
 */
@Service
public class CurrencyServiceImplement implements CurrencyService {
    
    @Autowired
    private CurrencyDao currencyDao;
    
    @Autowired  
    private ExchangeRateDao exchangeRateDao;
    
    @Override
    public List<Currency> getAllCurrencies() {
        return currencyDao.getAllCurrencies();
    }
    
    @Override
    public Currency getCurrencyByCode(String code) {
        return currencyDao.getCurrencyByCode(code);
    }
    
    @Override
    public Currency getDefaultCurrency() {
        return currencyDao.getDefaultCurrency();
    }
    
    @Override
    public void addCurrency(Currency currency) {
        currencyDao.addCurrency(currency);
    }
    
    @Override
    public boolean updateCurrency(Currency currency) {
        return currencyDao.updateCurrency(currency);
    }
    
    @Override
    public ExchangeRate getExchangeRate(String fromCurrency, String toCurrency) {
        return exchangeRateDao.getExchangeRate(fromCurrency, toCurrency);
    }
    
    @Override
    public boolean updateExchangeRate(ExchangeRate exchangeRate) {
        return exchangeRateDao.updateExchangeRate(exchangeRate);
    }
    
    @Override
    public double convertCurrency(double amount, String fromCurrency, String toCurrency) {
        if (fromCurrency.equals(toCurrency)) {
            return amount;
        }
        
        ExchangeRate exchangeRate = getExchangeRate(fromCurrency, toCurrency);
        if (exchangeRate == null) {
            throw new RuntimeException("Exchange rate not found for " + fromCurrency + " to " + toCurrency);
        }
        
        return amount * exchangeRate.getRate();
    }
}
