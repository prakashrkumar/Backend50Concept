package com.backendConcept.BackendConcept.impl;

import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import com.backendConcept.BackendConcept.config.KeyGenerator;
import com.backendConcept.BackendConcept.entities.ScrollResponse;
import com.backendConcept.BackendConcept.entities.YtProductDto;
import com.backendConcept.BackendConcept.services.ProductCacheService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProductCacheServiceImpl implements ProductCacheService {

    private final RedisTemplate<String, Object> redisTemplate;
    private final KeyGenerator keyGenerator;

    private static final long CACHE_EXPIRATION_TIME = 3600000;
    private static final long CACHE_TTL_MINUTES = 10;

    private Logger logger = LoggerFactory.getLogger(ProductCacheService.class);

    @Override
    public void cacheScrollReponse(ScrollResponse<YtProductDto> response, String search, Boolean live,
            Boolean outOfStock, Double minPrice, Double maxPrice, String scrollId, Integer pageSize, String sortBy,
            String sortDirection) {
        String cacheKey = keyGenerator.generateScrollCacheKey(search, live, outOfStock, minPrice, maxPrice, scrollId,
                pageSize, sortBy, sortDirection);
        try {
            redisTemplate.opsForValue().set(
                    cacheKey,
                    response,
                    CACHE_TTL_MINUTES,
                    TimeUnit.MINUTES);
            logger.info("Cache save for key: {}", cacheKey);
        } catch (Exception e) {
            logger.error("Error while saving cache for key :{}", cacheKey);
        }
    }

    @Override
    public ScrollResponse<YtProductDto> getCacheScrollResponse(String search, Boolean live, Boolean outOfStock,
            Double minPrice, Double maxPrice, String scrollId, Integer pageSize, String sortBy, String sortDirection) {
        String cacheKey = keyGenerator.generateScrollCacheKey(search, live, outOfStock, minPrice, maxPrice, scrollId,
                pageSize, sortBy, sortDirection);
        try {
            Object cached = redisTemplate.opsForValue().get(cacheKey);
            if (cached != null) {
                logger.info("Cache found for key: {}", cacheKey);
                return (ScrollResponse<YtProductDto>) cached;
            }
            logger.info("Cache not found key :{}", cacheKey);
            return null;
        } catch (Exception e) {
            logger.error("Error while fetching cache for key :{}", cacheKey);
            return null;
        }
    }

    @Override
    public void evictAllScrollCache() {
        try {
            String pattern = keyGenerator.generateScrollCachePattern();
            Set<String> keys = redisTemplate.keys(pattern);
            if (keys != null && !keys.isEmpty()) {
                Long delete = redisTemplate.delete(keys);
                logger.info("Deleted {} keys from scroll cache ", delete);
            } else {
                logger.info("No keys found in scroll cache ");
            }
        } catch (Exception e) {
            logger.error("Error while deleteing scroll cache keys", e);
        }
    }
}
