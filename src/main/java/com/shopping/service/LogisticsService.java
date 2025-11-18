package com.shopping.service;

import com.shopping.entity.LogisticsInfo;
import java.util.List;

/**
 * 物流服务接口
 */
public interface LogisticsService {
    
    /**
     * 添加物流信息
     * @param logisticsInfo 物流信息
     */
    void addLogisticsInfo(LogisticsInfo logisticsInfo);
    
    /**
     * 更新物流信息
     * @param logisticsInfo 物流信息
     * @return 是否更新成功
     */
    boolean updateLogisticsInfo(LogisticsInfo logisticsInfo);
    
    /**
     * 根据运单号获取物流信息
     * @param trackingNumber 运单号
     * @return 物流信息
     */
    LogisticsInfo getLogisticsInfoByTrackingNumber(String trackingNumber);
    
    /**
     * 根据订单号获取物流信息
     * @param orderNumber 订单号
     * @return 物流信息列表
     */
    List<LogisticsInfo> getLogisticsInfoByOrderNumber(String orderNumber);
    
    /**
     * 模拟更新物流信息（模拟实际物流API调用）
     * @param trackingNumber 运单号
     * @return 更新后的物流信息
     */
    LogisticsInfo simulateLogisticsUpdate(String trackingNumber);
}
