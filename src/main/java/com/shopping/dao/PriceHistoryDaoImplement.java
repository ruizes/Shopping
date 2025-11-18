package com.shopping.dao;

import com.shopping.entity.PriceHistory;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class PriceHistoryDaoImplement implements PriceHistoryDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public void addPriceHistory(PriceHistory priceHistory) {
        Session session = sessionFactory.getCurrentSession();
        session.save(priceHistory);
    }
    
    @Override
    public List<PriceHistory> getPriceHistoryByProductId(int productId) {
        Session session = sessionFactory.getCurrentSession();
        Query<PriceHistory> query = session.createQuery(
            "from PriceHistory where productId=:productId order by changeTime desc", 
            PriceHistory.class);
        query.setParameter("productId", productId);
        return query.getResultList();
    }
    
    @Override
    public List<PriceHistory> getPriceHistoryByProductId(int productId, int limit) {
        Session session = sessionFactory.getCurrentSession();
        Query<PriceHistory> query = session.createQuery(
            "from PriceHistory where productId=:productId order by changeTime desc", 
            PriceHistory.class);
        query.setParameter("productId", productId);
        query.setMaxResults(limit);
        return query.getResultList();
    }
    
    @Override
    public PriceHistory getLatestPriceHistory(int productId) {
        Session session = sessionFactory.getCurrentSession();
        Query<PriceHistory> query = session.createQuery(
            "from PriceHistory where productId=:productId order by changeTime desc", 
            PriceHistory.class);
        query.setParameter("productId", productId);
        query.setMaxResults(1);
        List<PriceHistory> list = query.getResultList();
        return list.isEmpty() ? null : list.get(0);
    }
}
