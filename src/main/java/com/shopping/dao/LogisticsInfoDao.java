package com.shopping.dao;

import com.shopping.entity.LogisticsInfo;
import java.util.List;

public interface LogisticsInfoDao {
    void addLogisticsInfo(LogisticsInfo logisticsInfo);
    boolean updateLogisticsInfo(LogisticsInfo logisticsInfo);
    LogisticsInfo getLogisticsInfoByTrackingNumber(String trackingNumber);
    List<LogisticsInfo> getLogisticsInfoByOrderNumber(String orderNumber);
}
