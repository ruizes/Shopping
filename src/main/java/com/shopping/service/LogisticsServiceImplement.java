package com.shopping.service;

import com.shopping.dao.LogisticsInfoDao;
import com.shopping.entity.LogisticsInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;
import java.util.Random;

/**
 * 物流服务实现
 */
@Service
@Transactional
public class LogisticsServiceImplement implements LogisticsService {
    
    @Autowired
    private LogisticsInfoDao logisticsInfoDao;
    
    @Override
    public void addLogisticsInfo(LogisticsInfo logisticsInfo) {
        logisticsInfo.setUpdateTime(new Date());
        logisticsInfoDao.addLogisticsInfo(logisticsInfo);
    }
    
    @Override
    public boolean updateLogisticsInfo(LogisticsInfo logisticsInfo) {
        logisticsInfo.setUpdateTime(new Date());
        return logisticsInfoDao.updateLogisticsInfo(logisticsInfo);
    }
    
    @Override
    public LogisticsInfo getLogisticsInfoByTrackingNumber(String trackingNumber) {
        return logisticsInfoDao.getLogisticsInfoByTrackingNumber(trackingNumber);
    }
    
    @Override
    public List<LogisticsInfo> getLogisticsInfoByOrderNumber(String orderNumber) {
        return logisticsInfoDao.getLogisticsInfoByOrderNumber(orderNumber);
    }
    
    @Override
    public LogisticsInfo simulateLogisticsUpdate(String trackingNumber) {
        LogisticsInfo logisticsInfo = getLogisticsInfoByTrackingNumber(trackingNumber);
        if (logisticsInfo == null) {
            return null;
        }
        
        // 模拟物流状态更新
        String[] statuses = {"已揽件", "运输中", "清关中", "已送达", "派件中", "已签收"};
        String currentStatus = logisticsInfo.getStatus();
        String newStatus = currentStatus;
        
        // 简单的状态流转逻辑
        Random random = new Random();
        int index = random.nextInt(statuses.length);
        newStatus = statuses[index];
        
        logisticsInfo.setStatus(newStatus);
        logisticsInfo.setUpdateTime(new Date());
        logisticsInfo.setDescription("物流状态更新: " + newStatus + " - " + new Date());
        
        updateLogisticsInfo(logisticsInfo);
        return logisticsInfo;
    }
}
