package com.shopping.dao;

import com.shopping.entity.TariffRule;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class TariffRuleDaoImplement implements TariffRuleDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public List<TariffRule> getAllTariffRules() {
        Session session = sessionFactory.getCurrentSession();
        Query<TariffRule> query = session.createQuery("from TariffRule", TariffRule.class);
        return query.getResultList();
    }
    
    @Override
    public List<TariffRule> getTariffRulesByCountry(String countryCode) {
        Session session = sessionFactory.getCurrentSession();
        Query<TariffRule> query = session.createQuery(
            "from TariffRule where countryCode=:countryCode and isActive=true", 
            TariffRule.class);
        query.setParameter("countryCode", countryCode);
        return query.getResultList();
    }
    
    @Override
    public TariffRule getTariffRule(String countryCode, String productCategory) {
        Session session = sessionFactory.getCurrentSession();
        Query<TariffRule> query = session.createQuery(
            "from TariffRule where countryCode=:countryCode and productCategory=:category and isActive=true", 
            TariffRule.class);
        query.setParameter("countryCode", countryCode);
        query.setParameter("category", productCategory);
        List<TariffRule> list = query.getResultList();
        return list.isEmpty() ? null : list.get(0);
    }
    
    @Override
    public void addTariffRule(TariffRule tariffRule) {
        Session session = sessionFactory.getCurrentSession();
        session.save(tariffRule);
    }
    
    @Override
    public boolean updateTariffRule(TariffRule tariffRule) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(tariffRule);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
