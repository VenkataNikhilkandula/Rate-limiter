package com.ratelimiter.repository;

import lombok.RequiredArgsConstructor;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Repository;

import java.util.concurrent.TimeUnit;

@Repository
@RequiredArgsConstructor
public class RedisRateLimitRepository implements RateLimitRepository {

    private final StringRedisTemplate redisTemplate;

    @Override
    public Long increment(String key) {
        return redisTemplate.opsForValue().increment(key);
    }

    @Override
    public void setExpiry(String key, long ttlInSeconds) {
        redisTemplate.expire(key, ttlInSeconds, TimeUnit.SECONDS);
    }

    @Override
    public Long getCount(String key) {
        String value = redisTemplate.opsForValue().get(key);
        return value == null ? 0L : Long.parseLong(value);
    }

    @Override
    public Long getTtl(String key) {
        Long ttl = redisTemplate.getExpire(key, TimeUnit.SECONDS);
        return ttl == null ? -1 : ttl;
    }

    @Override
    public void reset(String key) {
        redisTemplate.delete(key);
    }
}