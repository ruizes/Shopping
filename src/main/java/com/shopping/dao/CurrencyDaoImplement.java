package com.shopping.dao;

import com.shopping.entity.Currency;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class CurrencyDaoImplement implements CurrencyDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public List<Currency> getAllCurrencies() {
        Session session = sessionFactory.getCurrentSession();
        Query<Currency> query = session.createQuery("from Currency", Currency.class);
        return query.getResultList();
    }
    
    @Override
    public Currency getCurrencyByCode(String code) {
        Session session = sessionFactory.getCurrentSession();
        Query<Currency> query = session.createQuery("from Currency where code=:code", Currency.class);
        query.setParameter("code", code);
        List<Currency> currencies = query.getResultList();
        return currencies.isEmpty() ? null : currencies.get(0);
    }
    
    @Override
    public Currency getDefaultCurrency() {
        Session session = sessionFactory.getCurrentSession();
        Query<Currency> query = session.createQuery("from Currency where isDefault=true", Currency.class);
        List<Currency> currencies = query.getResultList();
        return currencies.isEmpty() ? null : currencies.get(0);
    }
    
    @Override
    public void addCurrency(Currency currency) {
        Session session = sessionFactory.getCurrentSession();
        session.save(currency);
    }
    
    @Override
    public boolean updateCurrency(Currency currency) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(currency);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public boolean deleteCurrency(int id) {
        Session session = sessionFactory.getCurrentSession();
        try {
            Currency currency = session.get(Currency.class, id);
            if (currency != null) {
                session.delete(currency);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
