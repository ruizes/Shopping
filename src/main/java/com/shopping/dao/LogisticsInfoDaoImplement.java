package com.shopping.dao;

import com.shopping.entity.LogisticsInfo;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class LogisticsInfoDaoImplement implements LogisticsInfoDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public void addLogisticsInfo(LogisticsInfo logisticsInfo) {
        Session session = sessionFactory.getCurrentSession();
        session.save(logisticsInfo);
    }
    
    @Override
    public boolean updateLogisticsInfo(LogisticsInfo logisticsInfo) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(logisticsInfo);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
    
    @Override
    public LogisticsInfo getLogisticsInfoByTrackingNumber(String trackingNumber) {
        Session session = sessionFactory.getCurrentSession();
        Query<LogisticsInfo> query = session.createQuery(
            "from LogisticsInfo where trackingNumber=:trackingNumber", 
            LogisticsInfo.class);
        query.setParameter("trackingNumber", trackingNumber);
        List<LogisticsInfo> list = query.getResultList();
        return list.isEmpty() ? null : list.get(0);
    }
    
    @Override
    public List<LogisticsInfo> getLogisticsInfoByOrderNumber(String orderNumber) {
        Session session = sessionFactory.getCurrentSession();
        Query<LogisticsInfo> query = session.createQuery(
            "from LogisticsInfo where orderNumber=:orderNumber", 
            LogisticsInfo.class);
        query.setParameter("orderNumber", orderNumber);
        return query.getResultList();
    }
}
