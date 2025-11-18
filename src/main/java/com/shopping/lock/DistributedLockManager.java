package com.shopping.lock;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;

/**
 * 分布式锁管理器
 */
@Component
public class DistributedLockManager {
    
    @Autowired(required = false)
    private RedisTemplate<String, Object> redisTemplate;
    
    @Value("${distributed.lock.type:redis}")
    private String lockType;
    
    @Value("${zookeeper.connection.string:localhost:2181}")
    private String zkConnectionString;
    
    private DistributedLock lock;
    
    /**
     * 获取分布式锁实例
     * @return 分布式锁实例
     */
    public DistributedLock getLock() {
        if (lock == null) {
            synchronized (this) {
                if (lock == null) {
                    if ("redis".equalsIgnoreCase(lockType)) {
                        if (redisTemplate == null) {
                            throw new RuntimeException("RedisTemplate is not configured for Redis distributed lock");
                        }
                        lock = new RedisDistributedLock(redisTemplate);
                    } else if ("zookeeper".equalsIgnoreCase(lockType)) {
                        lock = new ZooKeeperDistributedLock(zkConnectionString);
                    } else {
                        throw new IllegalArgumentException("Unsupported distributed lock type: " + lockType);
                    }
                }
            }
        }
        return lock;
    }
    
    /**
     * 设置锁类型
     * @param lockType 锁类型
     */
    public void setLockType(String lockType) {
        this.lockType = lockType;
        // 重置锁实例
        this.lock = null;
    }
}