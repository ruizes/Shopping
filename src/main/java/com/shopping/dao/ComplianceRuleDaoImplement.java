package com.shopping.dao;

import com.shopping.entity.ComplianceRule;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class ComplianceRuleDaoImplement implements ComplianceRuleDao {
    
    @Autowired
    private SessionFactory sessionFactory;
    
    @Override
    public List<ComplianceRule> getAllComplianceRules() {
        Session session = sessionFactory.getCurrentSession();
        Query<ComplianceRule> query = session.createQuery("from ComplianceRule", ComplianceRule.class);
        return query.getResultList();
    }
    
    @Override
    public List<ComplianceRule> getComplianceRulesByCountry(String countryCode) {
        Session session = sessionFactory.getCurrentSession();
        Query<ComplianceRule> query = session.createQuery(
            "from ComplianceRule where countryCode=:countryCode and isActive=true", 
            ComplianceRule.class);
        query.setParameter("countryCode", countryCode);
        return query.getResultList();
    }
    
    @Override
    public List<ComplianceRule> getComplianceRulesByProductCategory(String productCategory) {
        Session session = sessionFactory.getCurrentSession();
        Query<ComplianceRule> query = session.createQuery(
            "from ComplianceRule where productCategory=:category and isActive=true", 
            ComplianceRule.class);
        query.setParameter("category", productCategory);
        return query.getResultList();
    }
    
    @Override
    public List<ComplianceRule> getComplianceRules(String countryCode, String productCategory) {
        Session session = sessionFactory.getCurrentSession();
        Query<ComplianceRule> query = session.createQuery(
            "from ComplianceRule where countryCode=:countryCode and productCategory=:category and isActive=true", 
            ComplianceRule.class);
        query.setParameter("countryCode", countryCode);
        query.setParameter("category", productCategory);
        return query.getResultList();
    }
    
    @Override
    public void addComplianceRule(ComplianceRule complianceRule) {
        Session session = sessionFactory.getCurrentSession();
        session.save(complianceRule);
    }
    
    @Override
    public boolean updateComplianceRule(ComplianceRule complianceRule) {
        Session session = sessionFactory.getCurrentSession();
        try {
            session.update(complianceRule);
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}
