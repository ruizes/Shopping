package com.shopping;

import com.shopping.entity.Product;
import com.shopping.service.DynamicPricingService;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.ContextConfiguration;
import org.springframework.test.context.junit4.SpringJUnit4ClassRunner;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;

@RunWith(SpringJUnit4ClassRunner.class)
@ContextConfiguration(locations = {"classpath:spring/applicationContext.xml", "classpath:spring/spring-mvc.xml"})
public class DynamicPricingTest {

    @Autowired
    private DynamicPricingService dynamicPricingService;

    @Test
    public void testAdjustPriceBasedOnInventory() {
        // 创建一个测试产品
        Product product = new Product();
        product.setProductId(1L);
        product.setPrice(100.0);
        product.setInventoryQuantity(50);
        product.setMinimumPrice(50.0);
        product.setMaximumPrice(200.0);
        product.setPricingStrategyId(1L);

        // 使用基于库存的定价策略调整价格
        double newPrice = dynamicPricingService.adjustPriceBasedOnStrategy(product, "inventory");

        // 验证价格调整是否正确
        assertNotNull(newPrice);
        // 库存大于10，价格应该降低
        assertEquals(95.0, newPrice, 0.01);

        // 修改库存为5
        product.setInventoryQuantity(5);
        newPrice = dynamicPricingService.adjustPriceBasedOnStrategy(product, "inventory");
        // 库存小于等于10，价格应该提高
        assertEquals(105.0, newPrice, 0.01);

        System.out.println("基于库存的定价策略测试通过");
    }
}