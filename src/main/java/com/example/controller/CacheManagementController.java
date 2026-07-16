package com.example.controller;

import com.example.util.CacheStatsUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

/**
 * 缓存管理控制器 (Cache Management Controller)
 * 
 * 用途: 提供 REST API 接口用于查看和管理 Caffeine 缓存
 * 
 * API 端点:
 *   GET    /api/cache/names          - 获取所有缓存名称
 *   GET    /api/cache/{cacheName}    - 获取缓存大小
 *   DELETE /api/cache/{cacheName}    - 清空指定缓存
 *   DELETE /api/cache/all            - 清空所有缓存
 * 
 * 使用场景:
 *   1. 监控缓存使用情况
 *   2. 手动清理缓存（测试或维护）
 *   3. 验证缓存是否工作
 *   4. 性能调试
 * 
 * @RestController 标记为 REST 控制器
 * @RequestMapping("/api/cache") 所有方法的基础路径前缀
 */
@RestController
@RequestMapping("/api/cache")
public class CacheManagementController {

    /** 注入缓存统计工具类 */
    @Autowired
    private CacheStatsUtils cacheStatsUtils;

    /**
     * 获取所有缓存的名称
     * 
     * 用途: 查看应用程序中配置的所有缓存
     * 
     * HTTP 请求:
     *   GET /api/cache/names
     * 
     * 响应示例 (200 OK):
     * {
     *   "缓存名称列表": ["foodCache", "seaFoodCache", "meatCache"],
     *   "缓存总数": 3
     * }
     * 
     * @return ResponseEntity 包含缓存名称和数量的响应
     */
    @GetMapping("/names")
    public ResponseEntity<Map<String, Object>> getCacheNames() {
        Collection<String> names = cacheStatsUtils.getCacheNames();
        Map<String, Object> response = new HashMap<>();
        response.put("缓存名称列表", names);
        response.put("缓存总数", names.size());
        return ResponseEntity.ok(response);
    }

    /**
     * 获取指定缓存的大小
     * 
     * 用途: 查看指定缓存中当前存储的数据条数
     * 
     * HTTP 请求:
     *   GET /api/cache/foodCache
     * 
     * 路径参数:
     *   cacheName - 缓存名称（例如 "foodCache", "seaFoodCache"）
     * 
     * 响应示例 (200 OK):
     * {
     *   "缓存名称": "foodCache",
     *   "数据条数": 2,
     *   "最大容量": 1000
     * }
     * 
     * @param cacheName 缓存名称
     * @return ResponseEntity 包含缓存大小的响应
     */
    @GetMapping("/{cacheName}")
    public ResponseEntity<Map<String, Object>> getCacheSize(@PathVariable String cacheName) {
        long size = cacheStatsUtils.getCacheSize(cacheName);
        Map<String, Object> response = new HashMap<>();
        response.put("缓存名称", cacheName);
        response.put("数据条数", size);
        response.put("最大容量", 1000);
        return ResponseEntity.ok(response);
    }

    /**
     * 清空指定缓存
     * 
     * 用途: 手动清除指定缓存中的所有数据
     *      用于测试、更新数据或维护
     * 
     * HTTP 请求:
     *   DELETE /api/cache/foodCache
     * 
     * 路径参数:
     *   cacheName - 缓存名称
     * 
     * 成功响应 (200 OK):
     * {
     *   "操作": "清空缓存",
     *   "缓存名称": "foodCache",
     *   "状态": "成功",
     *   "消息": "缓存已被清空"
     * }
     * 
     * 失败响应 (404 Not Found):
     * {
     *   "操作": "清空缓存",
     *   "缓存名称": "unknownCache",
     *   "状态": "失败",
     *   "消息": "指定的缓存不存在"
     * }
     * 
     * @param cacheName 缓存名称
     * @return ResponseEntity 操作结果
     */
    @DeleteMapping("/{cacheName}")
    public ResponseEntity<Map<String, Object>> clearCache(@PathVariable String cacheName) {
        Map<String, Object> response = new HashMap<>();
        response.put("操作", "清空缓存");
        response.put("缓存名称", cacheName);
        
        boolean success = cacheStatsUtils.clearCache(cacheName);
        if (success) {
            response.put("状态", "成功");
            response.put("消息", "缓存已被清空");
            return ResponseEntity.ok(response);
        } else {
            response.put("状态", "失败");
            response.put("消息", "指定的缓存不存在");
            return ResponseEntity.status(404).body(response);
        }
    }

    /**
     * 清空所有缓存
     * 
     * 用途: 手动清除应用程序中所有启用的缓存
     *      用于全量刷新或重新初始化
     * 
     * HTTP 请求:
     *   DELETE /api/cache/all
     * 
     * 成功响应 (200 OK):
     * {
     *   "操作": "清空所有缓存",
     *   "状态": "成功",
     *   "清空的缓存数": 3,
     *   "消息": "所有缓存已被清空"
     * }
     * 
     * @return ResponseEntity 操作结果
     */
    @DeleteMapping("/all")
    public ResponseEntity<Map<String, Object>> clearAllCaches() {
        Map<String, Object> response = new HashMap<>();
        response.put("操作", "清空所有缓存");
        
        int count = cacheStatsUtils.clearAllCaches();
        response.put("状态", "成功");
        response.put("清空的缓存数", count);
        response.put("消息", "所有缓存已被清空");
        
        return ResponseEntity.ok(response);
    }

}
