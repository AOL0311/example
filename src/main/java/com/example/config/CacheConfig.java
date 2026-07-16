package com.example.config;

import com.github.benmanes.caffeine.cache.Caffeine;
import org.springframework.cache.CacheManager;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.cache.caffeine.CaffeineCacheManager;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import java.util.concurrent.TimeUnit;

/**
 * Caffeine 缓存配置类 (Caffeine Cache Configuration)
 * 
 * 用途: 配置 Spring Cache 使用 Caffeine 作为缓存实现
 *       Caffeine 是高性能的本地缓存库，适合单机应用加速查询
 * 
 * 核心功能:
 *   1. 启用 @Cacheable, @CacheEvict 等注解支持
 *   2. 配置 Caffeine 缓存策略（失效时间、最大容量等）
 *   3. 自动管理缓存生命周期
 * 
 * 缓存策略说明:
 *   - 访问后失效: 5 分钟（expireAfterAccess）
 *   - 最大容量: 1000 条记录
 *   - 自动刷新: 支持
 *   - 计数统计: 支持缓存命中率统计
 * 
 * @EnableCaching: 启用 Spring 缓存注解支持
 * @Configuration: 标记为配置类
 */
@Configuration
@EnableCaching
public class CacheConfig {

    /**
     * 配置 Caffeine 缓存管理器
     * 
     * 说明:
     *   - 使用 CaffeineCacheManager 作为缓存管理器
     *   - 配置缓存失效策略和容量限制
     *   - 所有被 @Cacheable 注解的方法都会使用此配置
     * 
     * 缓存配置参数:
     *   - expireAfterAccess(5, TimeUnit.MINUTES)
     *     最后一次访问后 5 分钟自动过期
     *     适合频繁被访问的数据，节省内存
     * 
     *   - maximumSize(1000)
     *     缓存最多保存 1000 条记录
     *     超过时使用 LRU (Least Recently Used) 策略淘汰旧数据
     * 
     *   - recordStats()
     *     记录缓存统计信息（命中率、加载时间等）
     *     便于性能监控和调优
     * 
     * @return CacheManager - Spring 缓存管理器实例
     */
    @Bean
    public CacheManager cacheManager() {
        CaffeineCacheManager cacheManager = new CaffeineCacheManager();
        
        // 配置 Caffeine 缓存参数
        cacheManager.setCaffeine(Caffeine.newBuilder()
                // 访问后失效策略：最后一次访问后 5 分钟自动过期
                // 用途：适合查询场景，频繁访问的数据保持热
                //      不访问的数据自动淘汰，释放内存
                .expireAfterAccess(5, TimeUnit.MINUTES)
                
                // 最大容量限制：最多 1000 条记录
                // 用途：防止内存无限增长
                //      超过容量时，使用 LRU 策略淘汰最久未使用的记录
                .maximumSize(1000)
                
                // 记录统计信息：支持缓存命中率统计
                // 用途：便于监控和调优
                //      可以通过 CacheManager.getCache().stats() 查看统计信息
                .recordStats());
        
        return cacheManager;
    }

}
