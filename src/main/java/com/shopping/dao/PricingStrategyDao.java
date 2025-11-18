package com.shopping.dao;

import com.shopping.entity.PricingStrategy;
import java.util.List;

public interface PricingStrategyDao {
    void addPricingStrategy(PricingStrategy strategy);
    boolean updatePricingStrategy(PricingStrategy strategy);
    List<PricingStrategy> getActivePricingStrategies();
    PricingStrategy getPricingStrategyById(int id);
    List<PricingStrategy> getAllPricingStrategies();
}
