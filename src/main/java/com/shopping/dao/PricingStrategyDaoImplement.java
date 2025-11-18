package com.shopping.dao;

import com.shopping.entity.PricingStrategy;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PricingStrategyDaoImplement implements PricingStrategyDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public void addPricingStrategy(PricingStrategy strategy) {
        Session session = sessionFactory.getCurrentSession();
        session.save(strategy);
    }
    
    @Override
    public boolean updatePricingStrategy(PricingStrategy strategy) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(strategy);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public List<PricingStrategy> getActivePricingStrategies() {
        Session session = sessionFactory.getCurrentSession();
        Query<PricingStrategy> query = session.createQuery(
            "from PricingStrategy where isActive=true", 
            PricingStrategy.class);
        return query.getResultList();
    }
    
    @Override
    public PricingStrategy getPricingStrategyById(int id) {
        Session session = sessionFactory.getCurrentSession();
        return session.get(PricingStrategy.class, id);
    }
    
    @Override
    public List<PricingStrategy> getAllPricingStrategies() {
        Session session = sessionFactory.getCurrentSession();
        Query<PricingStrategy> query = session.createQuery(
            "from PricingStrategy", 
            PricingStrategy.class);
        return query.getResultList();
    }
}
