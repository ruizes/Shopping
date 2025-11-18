package com.shopping.lock;

/**
 * 分布式锁接口
 */
public interface DistributedLock {
    
    /**
     * 获取锁
     * @param lockKey 锁的键
     * @param timeout 超时时间（毫秒）
     * @return 是否成功获取锁
     */
    boolean acquire(String lockKey, long timeout);
    
    /**
     * 释放锁
     * @param lockKey 锁的键
     */
    void release(String lockKey);
    
    /**
     * 尝试获取锁
     * @param lockKey 锁的键
     * @param waitTime 等待时间（毫秒）
     * @param leaseTime 租约时间（毫秒）
     * @return 是否成功获取锁
     */
    boolean tryLock(String lockKey, long waitTime, long leaseTime);
}