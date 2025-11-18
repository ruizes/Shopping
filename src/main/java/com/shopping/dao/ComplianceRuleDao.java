package com.shopping.dao;

import com.shopping.entity.ComplianceRule;
import java.util.List;

public interface ComplianceRuleDao {
    List<ComplianceRule> getAllComplianceRules();
    List<ComplianceRule> getComplianceRulesByCountry(String countryCode);
    List<ComplianceRule> getComplianceRulesByProductCategory(String productCategory);
    List<ComplianceRule> getComplianceRules(String countryCode, String productCategory);
    void addComplianceRule(ComplianceRule complianceRule);
    boolean updateComplianceRule(ComplianceRule complianceRule);
}
