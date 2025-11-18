package com.shopping.dao;

import com.shopping.entity.ExchangeRate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ExchangeRateDaoImplement implements ExchangeRateDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public List<ExchangeRate> getAllExchangeRates() {
        Session session = sessionFactory.getCurrentSession();
        Query<ExchangeRate> query = session.createQuery("from ExchangeRate", ExchangeRate.class);
        return query.getResultList();
    }
    
    @Override
    public ExchangeRate getExchangeRate(String fromCurrency, String toCurrency) {
        Session session = sessionFactory.getCurrentSession();
        Query<ExchangeRate> query = session.createQuery(
            "from ExchangeRate where fromCurrency=:from and toCurrency=:to", 
            ExchangeRate.class);
        query.setParameter("from", fromCurrency);
        query.setParameter("to", toCurrency);
        List<ExchangeRate> rates = query.getResultList();
        return rates.isEmpty() ? null : rates.get(0);
    }
    
    @Override
    public void addExchangeRate(ExchangeRate exchangeRate) {
        Session session = sessionFactory.getCurrentSession();
        session.save(exchangeRate);
    }
    
    @Override
    public boolean updateExchangeRate(ExchangeRate exchangeRate) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(exchangeRate);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteExchangeRate(int id) {
        Session session = sessionFactory.getCurrentSession();
        try {
            ExchangeRate rate = session.get(ExchangeRate.class, id);
            if (rate != null) {
                session.delete(rate);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
