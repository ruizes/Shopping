package com.shopping.service;

import com.shopping.dao.PriceHistoryDao;
import com.shopping.dao.ProductDao;
import com.shopping.dao.PricingStrategyDao;
import com.shopping.entity.PriceHistory;
import com.shopping.entity.Product;
import com.shopping.entity.PricingStrategy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

/**
 * 动态定价服务实现
 */
@Service
@Transactional
public class DynamicPricingServiceImplement implements DynamicPricingService {
    
    @Autowired
    private ProductDao productDao;
    
    @Autowired
    private PriceHistoryDao priceHistoryDao;
    
    @Autowired
    private PricingStrategyDao pricingStrategyDao;
    
    @Override
    public double adjustPrice(Product product) {
        if (product == null) {
            return 0;
        }
        
        double currentPrice = product.getPrice();
        double newPrice = currentPrice;
        String reason = "";
        
        // 模拟供需关系调整
        int stock = product.getStock();
        // 库存低于10件时涨价10%
        if (stock < 10) {
            newPrice = currentPrice * 1.1;
            reason = "库存不足，价格上调10%";
        } 
        // 库存高于50件时降价5%
        else if (stock > 50) {
            newPrice = currentPrice * 0.95;
            reason = "库存充足，价格下调5%";
        }
        
        // 应用最低价格限制
        if (newPrice < 10) {
            newPrice = 10;
            reason += "（应用最低价格限制）";
        }
        
        // 应用最高价格限制
        if (newPrice > 1000) {
            newPrice = 1000;
            reason += "（应用最高价格限制）";
        }
        
        // 更新商品价格
        if (newPrice != currentPrice) {
            product.setPrice(newPrice);
            productDao.updateProduct(product);
            
            // 记录价格历史
            PriceHistory priceHistory = new PriceHistory();
            priceHistory.setProductId(product.getId());
            priceHistory.setOldPrice(currentPrice);
            priceHistory.setNewPrice(newPrice);
            priceHistory.setReason(reason);
            priceHistory.setChangeTime(new Date());
            priceHistory.setChangedBy("system");
            
            priceHistoryDao.addPriceHistory(priceHistory);
        }
        
        return newPrice;
    }
    
    @Override
    public List<PriceHistory> getPriceHistory(int productId, int limit) {
        if (limit <= 0) {
            limit = 10; // 默认获取10条记录
        }
        return priceHistoryDao.getPriceHistoryByProductId(productId, limit);
    }
    
    @Override
    public void addPricingStrategy(PricingStrategy strategy) {
        pricingStrategyDao.addPricingStrategy(strategy);
    }
    
    @Override
    public boolean updatePricingStrategy(PricingStrategy strategy) {
        return pricingStrategyDao.updatePricingStrategy(strategy);
    }
    
    @Override
    public List<PricingStrategy> getActivePricingStrategies() {
        return pricingStrategyDao.getActivePricingStrategies();
    }
    
    @Override
    public boolean manualAdjustPrice(int productId, double newPrice, String reason, String changedBy) {
        Product product = productDao.getProductById(productId);
        if (product == null) {
            return false;
        }
        
        double oldPrice = product.getPrice();
        if (newPrice == oldPrice) {
            return true; // 价格未变化，无需更新
        }
        
        // 更新商品价格
        product.setPrice(newPrice);
        boolean updated = productDao.updateProduct(product);
        
        if (updated) {
            // 记录价格历史
            PriceHistory priceHistory = new PriceHistory();
            priceHistory.setProductId(productId);
            priceHistory.setOldPrice(oldPrice);
            priceHistory.setNewPrice(newPrice);
            priceHistory.setReason(reason);
            priceHistory.setChangeTime(new Date());
            priceHistory.setChangedBy(changedBy);
            
            priceHistoryDao.addPriceHistory(priceHistory);
        }
        
        return updated;
    }
}
