package com.shopping.lock;

import org.apache.curator.framework.CuratorFramework;
import org.apache.curator.framework.CuratorFrameworkFactory;
import org.apache.curator.framework.recipes.locks.InterProcessMutex;
import org.apache.curator.retry.ExponentialBackoffRetry;

import java.util.concurrent.TimeUnit;

/**
 * ZooKeeper分布式锁实现
 */
public class ZooKeeperDistributedLock implements DistributedLock {
    
    private CuratorFramework client;
    private InterProcessMutex mutex;
    private String rootPath = "/distributed locks";
    
    public ZooKeeperDistributedLock(String zkConnectionString) {
        // 创建Curator客户端
        client = CuratorFrameworkFactory.builder()
                .connectString(zkConnectionString)
                .retryPolicy(new ExponentialBackoffRetry(1000, 3))
                .build();
        client.start();
        
        // 确保根路径存在
        try {
            if (client.checkExists().forPath(rootPath) == null) {
                client.create().creatingParentsIfNeeded().forPath(rootPath);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean acquire(String lockKey, long timeout) {
        return tryLock(lockKey, timeout, timeout);
    }
    
    @Override
    public void release(String lockKey) {
        try {
            if (mutex != null && mutex.isAcquiredInThisProcess()) {
                mutex.release();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    @Override
    public boolean tryLock(String lockKey, long waitTime, long leaseTime) {
        try {
            String lockPath = rootPath + "/" + lockKey;
            mutex = new InterProcessMutex(client, lockPath);
            return mutex.acquire(waitTime, TimeUnit.MILLISECONDS);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}