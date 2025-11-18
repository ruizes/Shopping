package com.shopping.dao;

import com.shopping.entity.TariffRule;
import java.util.List;

public interface TariffRuleDao {
    List<TariffRule> getAllTariffRules();
    List<TariffRule> getTariffRulesByCountry(String countryCode);
    TariffRule getTariffRule(String countryCode, String productCategory);
    void addTariffRule(TariffRule tariffRule);
    boolean updateTariffRule(TariffRule tariffRule);
}
