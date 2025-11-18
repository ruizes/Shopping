package com.shopping.service;

import com.shopping.entity.PriceHistory;
import com.shopping.entity.PricingStrategy;
import com.shopping.entity.Product;

import java.util.List;

/**
 * 动态定价服务接口
 */
public interface DynamicPricingService {
    
    /**
     * 根据策略调整商品价格
     * @param product 商品对象
     * @return 调整后的价格
     */
    double adjustPrice(Product product);
    
    /**
     * 获取商品的价格历史记录
     * @param productId 商品ID
     * @param limit 记录数量限制
     * @return 价格历史记录列表
     */
    List<PriceHistory> getPriceHistory(int productId, int limit);
    
    /**
     * 添加价格策略
     * @param strategy 价格策略
     */
    void addPricingStrategy(PricingStrategy strategy);
    
    /**
     * 更新价格策略
     * @param strategy 价格策略
     * @return 是否更新成功
     */
    boolean updatePricingStrategy(PricingStrategy strategy);
    
    /**
     * 获取所有有效的价格策略
     * @return 价格策略列表
     */
    List<PricingStrategy> getActivePricingStrategies();
    
    /**
     * 手动调整价格
     * @param productId 商品ID
     * @param newPrice 新价格
     * @param reason 调整原因
     * @param changedBy 调整人
     * @return 是否调整成功
     */
    boolean manualAdjustPrice(int productId, double newPrice, String reason, String changedBy);
}
