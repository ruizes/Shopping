package com.shopping.service;

import com.shopping.dao.ComplianceRuleDao;
import com.shopping.dao.TariffRuleDao;
import com.shopping.entity.ComplianceRule;
import com.shopping.entity.TariffRule;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

/**
 * 关税和合规性服务实现
 */
@Service
@Transactional
public class TariffAndComplianceServiceImplement implements TariffAndComplianceService {
    
    @Autowired
    private TariffRuleDao tariffRuleDao;
    
    @Autowired
    private ComplianceRuleDao complianceRuleDao;
    
    @Override
    public double calculateTariff(String countryCode, String productCategory, double productPrice) {
        if (productPrice <= 0) {
            return 0;
        }
        
        TariffRule tariffRule = tariffRuleDao.getTariffRule(countryCode, productCategory);
        if (tariffRule == null) {
            return 0; // 默认无关税
        }
        
        double tariffRate = tariffRule.getTariffRate() / 100;
        double minimumThreshold = tariffRule.getMinimumThreshold();
        double maximumThreshold = tariffRule.getMaximumThreshold();
        
        // 计算基础关税
        double tariff = productPrice * tariffRate;
        
        // 应用最低阈值
        if (tariff < minimumThreshold) {
            tariff = minimumThreshold;
        }
        
        // 应用最高阈值
        if (maximumThreshold > 0 && tariff > maximumThreshold) {
            tariff = maximumThreshold;
        }
        
        return tariff;
    }
    
    @Override
    public ComplianceCheckResult checkCompliance(String countryCode, String productCategory) {
        List<ComplianceRule> rules = complianceRuleDao.getComplianceRules(countryCode, productCategory);
        List<ComplianceRule> violatedRules = new ArrayList<>();
        
        for (ComplianceRule rule : rules) {
            if (rule.isForbidden()) {
                violatedRules.add(rule);
            }
        }
        
        if (violatedRules.isEmpty()) {
            return new ComplianceCheckResult(true, "合规", null);
        } else {
            StringBuilder reason = new StringBuilder("违反以下规则: ");
            for (int i = 0; i < violatedRules.size(); i++) {
                if (i > 0) reason.append(", ");
                reason.append(violatedRules.get(i).getRuleName());
            }
            return new ComplianceCheckResult(false, reason.toString(), violatedRules);
        }
    }
    
    @Override
    public List<TariffRule> getTariffRulesByCountry(String countryCode) {
        return tariffRuleDao.getTariffRulesByCountry(countryCode);
    }
    
    @Override
    public List<ComplianceRule> getComplianceRulesByCountry(String countryCode) {
        return complianceRuleDao.getComplianceRulesByCountry(countryCode);
    }
}
