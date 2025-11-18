package com.shopping.service;

import com.shopping.entity.ComplianceRule;
import com.shopping.entity.TariffRule;

import java.util.List;

/**
 * 关税和合规性服务接口
 */
public interface TariffAndComplianceService {
    
    /**
     * 计算关税
     * @param countryCode 国家代码
     * @param productCategory 产品类别
     * @param productPrice 产品价格
     * @return 关税金额
     */
    double calculateTariff(String countryCode, String productCategory, double productPrice);
    
    /**
     * 检查合规性
     * @param countryCode 国家代码
     * @param productCategory 产品类别
     * @return 合规性检查结果，包含是否合规及原因
     */
    ComplianceCheckResult checkCompliance(String countryCode, String productCategory);
    
    /**
     * 获取国家的所有关税规则
     * @param countryCode 国家代码
     * @return 关税规则列表
     */
    List<TariffRule> getTariffRulesByCountry(String countryCode);
    
    /**
     * 获取国家的所有合规性规则
     * @param countryCode 国家代码
     * @return 合规性规则列表
     */
    List<ComplianceRule> getComplianceRulesByCountry(String countryCode);
    
    /**
     * 合规性检查结果类
     */
    class ComplianceCheckResult {
        private boolean compliant;
        private String reason;
        private List<ComplianceRule> violatedRules;
        
        public ComplianceCheckResult(boolean compliant, String reason, List<ComplianceRule> violatedRules) {
            this.compliant = compliant;
            this.reason = reason;
            this.violatedRules = violatedRules;
        }
        
        public boolean isCompliant() {
            return compliant;
        }
        
        public void setCompliant(boolean compliant) {
            this.compliant = compliant;
        }
        
        public String getReason() {
            return reason;
        }
        
        public void setReason(String reason) {
            this.reason = reason;
        }
        
        public List<ComplianceRule> getViolatedRules() {
            return violatedRules;
        }
        
        public void setViolatedRules(List<ComplianceRule> violatedRules) {
            this.violatedRules = violatedRules;
        }
    }
}
