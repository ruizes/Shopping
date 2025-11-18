package com.shopping;

import com.shopping.entity.Product;
import com.shopping.service.DynamicPricingService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class DynamicPricingTestMain {
    public static void main(String[] args) {
        // 加载Spring配置文件
        ApplicationContext context = new ClassPathXmlApplicationContext("classpath:spring/applicationContext.xml", "classpath:spring/spring-mvc.xml");

        // 获取DynamicPricingService实例
        DynamicPricingService dynamicPricingService = context.getBean(DynamicPricingService.class);

        // 创建测试产品
        Product product = new Product();
        product.setProductId(1L);
        product.setPrice(100.0);
        product.setInventoryQuantity(50);
        product.setMinimumPrice(50.0);
        product.setMaximumPrice(200.0);
        product.setPricingStrategyId(1L);

        // 测试基于库存的定价策略
        double newPrice = dynamicPricingService.adjustPriceBasedOnStrategy(product, "inventory");
        System.out.println("基于库存的定价策略测试结果：");
        System.out.println("原价格：100.0");
        System.out.println("库存：50");
        System.out.println("新价格：" + newPrice);
        System.out.println("预期价格：95.0");
        System.out.println("测试是否通过：" + (Math.abs(newPrice - 95.0) < 0.01) + "");
        System.out.println();

        // 测试库存较少的情况
        product.setInventoryQuantity(5);
        newPrice = dynamicPricingService.adjustPriceBasedOnStrategy(product, "inventory");
        System.out.println("基于库存的定价策略测试结果（低库存）：");
        System.out.println("原价格：100.0");
        System.out.println("库存：5");
        System.out.println("新价格：" + newPrice);
        System.out.println("预期价格：105.0");
        System.out.println("测试是否通过：" + (Math.abs(newPrice - 105.0) < 0.01) + "");
        System.out.println();

        // 关闭Spring上下文
        ((ClassPathXmlApplicationContext) context).close();
    }
}