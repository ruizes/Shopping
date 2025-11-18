package com.shopping.controller;

import com.shopping.entity.PriceHistory;
import com.shopping.entity.Product;
import com.shopping.service.DynamicPricingService;
import com.shopping.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

/**
 * 动态定价控制器
 */
@Controller
@RequestMapping(value="/api/pricing")
public class DynamicPricingController {
    
    @Autowired
    private DynamicPricingService dynamicPricingService;
    
    @Autowired  
    private ProductService productService;
    
    /**
     * 调整商品价格
     * @param productId 商品ID
     * @return 调整结果
     */
    @RequestMapping(value="/adjust/{productId}", method=RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> adjustPrice(@PathVariable int productId) {
        Product product = productService.getProductById(productId);
        if (product == null) {
            return Map.of("success", false, "message", "商品不存在");
        }
        
        double newPrice = dynamicPricingService.adjustPrice(product);
        return Map.of("success", true, "productId", productId, "newPrice", newPrice, "message", "价格调整成功");
    }
    
    /**
     * 获取商品价格历史记录
     * @param productId 商品ID
     * @param limit 记录数量限制
     * @return 价格历史记录
     */
    @RequestMapping(value="/history/{productId}", method=RequestMethod.GET)
    @ResponseBody
    public Map<String, Object> getPriceHistory(@PathVariable int productId, @RequestParam(required = false) Integer limit) {
        if (limit == null) {
            limit = 10;
        }
        
        List<PriceHistory> history = dynamicPricingService.getPriceHistory(productId, limit);
        return Map.of("success", true, "productId", productId, "history", history);
    }
    
    /**
     * 手动调整价格
     * @param productId 商品ID
     * @param newPrice 新价格
     * @param reason 调整原因
     * @param changedBy 调整人
     * @return 调整结果
     */
    @RequestMapping(value="/manual", method=RequestMethod.POST)
    @ResponseBody
    public Map<String, Object> manualAdjustPrice(
            @RequestParam int productId,
            @RequestParam double newPrice,
            @RequestParam String reason,
            @RequestParam String changedBy) {
        
        boolean success = dynamicPricingService.manualAdjustPrice(productId, newPrice, reason, changedBy);
        if (success) {
            return Map.of("success", true, "message", "价格调整成功");
        } else {
            return Map.of("success", false, "message", "价格调整失败");
        }
    }
}
