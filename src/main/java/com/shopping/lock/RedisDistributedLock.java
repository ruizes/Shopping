package com.shopping.lock;

import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.StringRedisSerializer;

import java.util.concurrent.TimeUnit;

/**
 * Redis分布式锁实现
 */
public class RedisDistributedLock implements DistributedLock {
    
    private RedisTemplate<String, Object> redisTemplate;
    
    public RedisDistributedLock(RedisTemplate<String, Object> redisTemplate) {
        this.redisTemplate = redisTemplate;
        // 设置键的序列化方式
        redisTemplate.setKeySerializer(new StringRedisSerializer());
    }
    
    @Override
    public boolean acquire(String lockKey, long timeout) {
        return tryLock(lockKey, timeout, timeout);
    }
    
    @Override
    public void release(String lockKey) {
        redisTemplate.delete(lockKey);
    }
    
    @Override
    public boolean tryLock(String lockKey, long waitTime, long leaseTime) {
        try {
            // 使用Redis的setIfAbsent命令实现锁
            Boolean result = redisTemplate.opsForValue().setIfAbsent(lockKey, "locked");
            if (result != null && result) {
                // 设置锁的过期时间
                redisTemplate.expire(lockKey, leaseTime, TimeUnit.MILLISECONDS);
                return true;
            }
            return false;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}