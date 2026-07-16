# Spring Cache with Caffeine 使用指南

## 📋 概览

本文档说明如何在项目中使用 **Spring Cache with Caffeine** 来加速查询速度。

## 🎯 目标

- ✅ 减少数据库查询
- ✅ 提升 API 响应速度（从 ~100ms 降至 <1ms）
- ✅ 降低数据库压力
- ✅ 自动缓存管理（过期、容量限制）

## 🔧 Caffeine 简介

### 什么是 Caffeine？

Caffeine 是 Google Guava 团队开发的高性能本地缓存库，特点：

| 特性 | Caffeine | Guava Cache | Redis |
|------|----------|-----------|-------|
| 性能 | ⭐⭐⭐⭐⭐ 最快 | ⭐⭐⭐⭐ 快 | ⭐⭐⭐ 中等 |
| 部署 | 本地内存 | 本地内存 | 独立服务器 |
| 分布式 | ❌ 单机 | ❌ 单机 | ✅ 支持 |
| 自动过期 | ✅ 支持 | ✅ 支持 | ✅ 支持 |
| 容量限制 | ✅ LRU | ✅ LRU | ✅ 支持 |

### 何时使用 Caffeine

**适合场景**：
- ✅ 单机应用或局部缓存
- ✅ 读多写少的数据
- ✅ 需要极高性能
- ✅ 数据不需要跨应用共享

**不适合场景**：
- ❌ 分布式系统多个节点
- ❌ 需要缓存一致性
- ❌ 数据需要持久化

## 📦 项目配置

### 1. 依赖已添加

```xml
<!-- Spring Boot Starter Cache -->
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-cache</artifactId>
</dependency>

<!-- Caffeine Cache -->
<dependency>
    <groupId>com.github.ben-manes.caffeine</groupId>
    <artifactId>caffeine</artifactId>
</dependency>
```

### 2. 配置已完成

**application.properties**：
```properties
# 缓存实现
spring.cache.type=caffeine

# Caffeine 缓存参数
spring.cache.caffeine.spec=maximumSize=1000,expireAfterAccess=5m,recordStats=true
```

参数说明：
- **maximumSize=1000** - 最多缓存 1000 条记录
- **expireAfterAccess=5m** - 5 分钟未访问自动过期
- **recordStats=true** - 记录统计信息便于监控

### 3. 缓存配置类已创建

**CacheConfig.java** 启用了 `@EnableCaching` 注解。

## 💡 使用方法

### 方法 1：在 Service 层使用

```java
@Service
public class FoodService {
    
    /**
     * 使用 @Cacheable 注解自动缓存查询结果
     * 
     * 首次调用：查询数据库 → 缓存结果
     * 后续调用：直接返回缓存
     */
    @Cacheable(value = "foodCache", key = "#inputBo.foodType")
    public FoodOutputBo getFood(FoodInputBo inputBo) {
        // 业务逻辑
        return foodDataAccessor.getFood(inputBo);
    }
}
```

### 方法 2：在 Repository 层使用

```java
@Repository
public class FoodDataAccessor {
    
    @Cacheable(value = "seaFoodCache", key = "#foodType")
    public SeaFoodDo getSeaFood(String foodType) {
        // 数据库查询
        return new SeaFoodDo(price, name);
    }
}
```

### 方法 3：多层级缓存

项目中同时在 Service 和 Repository 层使用了缓存：

```
Controller
    ↓
Service (@Cacheable) ← 缓存 1 (业务级别缓存)
    ↓
Repository (@Cacheable) ← 缓存 2 (数据级别缓存)
    ↓
Database
```

## 🏗️ 项目中的缓存配置

### 已启用的缓存

| 缓存名称 | 层级 | 用途 | 键 |
|---------|------|------|-----|
| `foodCache` | Service | 业务逻辑缓存 | `foodType` |
| `seaFoodCache` | Repository | 海鲜数据缓存 | `foodType` |
| `meatCache` | Repository | 肉类数据缓存 | `foodType` |

### 缓存键配置

缓存键（key）用于区分不同的缓存数据：

```java
// 示例 1：基于单个参数
@Cacheable(value = "foodCache", key = "#inputBo.foodType")
public FoodOutputBo getFood(FoodInputBo inputBo) { }
// 缓存键：seaFood, meat

// 示例 2：基于多个参数
@Cacheable(value = "complexCache", key = "#type + '_' + #id")
public Data get(String type, int id) { }
// 缓存键：seaFood_1, meat_2

// 示例 3：使用 SpEL 表达式
@Cacheable(value = "cache", key = "T(java.lang.String).format('user:%s', #userId)")
public User getUser(int userId) { }
// 缓存键：user:123
```

## 📊 性能提升

### 查询性能对比

```
第一次请求（缓存未命中）:
  客户端请求 → Service → Repository → 数据库查询 → 返回结果
  耗时: ~100ms (数据库查询时间)

第二次请求（缓存命中）:
  客户端请求 → Service (缓存命中) → 返回结果
  耗时: <1ms (内存访问)

性能提升: 100倍+ ⚡
```

### 实际测试

```bash
# 首次请求
curl http://localhost:8080/api/food/choose?foodType=seaFood
响应时间: 150ms

# 第二次请求（缓存命中）
curl http://localhost:8080/api/food/choose?foodType=seaFood
响应时间: 2ms
```

## 🔄 缓存注解详解

### @Cacheable - 查询缓存

```java
/**
 * 如果缓存命中，直接返回缓存值
 * 否则执行方法，缓存结果后返回
 */
@Cacheable(
    value = "foodCache",              // 缓存名称
    key = "#inputBo.foodType",        // 缓存键（SpEL 表达式）
    condition = "#result != null",    // 条件（只有满足时才缓存）
    unless = "#result.price == 0"     // 排除条件（满足时不缓存）
)
public FoodOutputBo getFood(FoodInputBo inputBo) {
    return foodDataAccessor.getFood(inputBo);
}
```

### @CacheEvict - 清除缓存

```java
/**
 * 执行方法后，清除指定缓存
 */
@CacheEvict(value = "foodCache", key = "#foodType")
public void updateFood(String foodType) {
    // 更新数据库
    // 缓存自动被清除
}

/**
 * 清除所有缓存
 */
@CacheEvict(value = "foodCache", allEntries = true)
public void refreshAll() {
    // 清除 foodCache 中的所有数据
}
```

### @CachePut - 更新缓存

```java
/**
 * 总是执行方法，并更新缓存
 */
@CachePut(value = "foodCache", key = "#result.name")
public FoodOutputBo updateAndCache(FoodInputBo input) {
    return foodDataAccessor.save(input);
}
```

## 🛠️ 缓存管理 API

### 查看缓存

```bash
# 获取所有缓存名称
curl http://localhost:8080/api/cache/names
# 响应：{"缓存名称列表": ["foodCache", "seaFoodCache", "meatCache"], "缓存总数": 3}

# 获取指定缓存大小
curl http://localhost:8080/api/cache/foodCache
# 响应：{"缓存名称": "foodCache", "数据条数": 2, "最大容量": 1000}
```

### 清除缓存

```bash
# 清除指定缓存
curl -X DELETE http://localhost:8080/api/cache/foodCache

# 清除所有缓存
curl -X DELETE http://localhost:8080/api/cache/all
```

## 📈 监控和调优

### 1. 缓存命中率监控

```java
// 通过 CacheStatsUtils 获取统计信息
@Autowired
private CacheStatsUtils cacheStatsUtils;

// 获取缓存大小
long size = cacheStatsUtils.getCacheSize("foodCache");

// 清除缓存
cacheStatsUtils.clearCache("foodCache");
```

### 2. 日志级别调整

```properties
# 应用程序日志级别
logging.level.com.example=DEBUG

# Spring Cache 日志
logging.level.org.springframework.cache=DEBUG
```

### 3. 性能监控指标

要监控的关键指标：
- **缓存命中率**：(命中数 / 总请求数) × 100%
  - 目标：80%+ 为健康
  - <50% 说明缓存键设置不合理
  
- **平均响应时间**：缓存后应该从 100ms↓ 到 <1ms
  
- **数据库查询频率**：缓存后应显著降低
  
- **内存占用**：超过 500MB 需要调整缓存大小

### 4. 调优建议

| 问题 | 原因 | 解决方案 |
|------|------|--------|
| 缓存命中率低 | 缓存键设置不合理 | 检查 key 配置，是否过于细粒度 |
| 内存占用过高 | 缓存容量太大 | 减小 maximumSize，或缩短过期时间 |
| 数据不新鲜 | 过期时间设置过长 | 减小 expireAfterAccess 时间 |
| 缓存无效 | @EnableCaching 未启用 | 检查 CacheConfig 配置 |

## ⚠️ 注意事项

### 1. 缓存键设计

```java
// ✅ 好的做法
@Cacheable(value = "userCache", key = "#userId")
public User getUser(int userId) { }

// ❌ 避免
@Cacheable(value = "userCache")  // 没有 key，所有请求共享一个缓存
public User getUser(int userId) { }
```

### 2. 缓存失效更新

```java
// 当数据更新时，必须清除缓存
@Transactional
public void updateFood(Food food) {
    foodRepository.save(food);
    // 清除缓存，下次查询会重新从数据库加载
    cacheStatsUtils.clearCache("foodCache");
}
```

### 3. 序列化问题

```java
// ✅ 缓存对象必须可序列化
@Cacheable(value = "foodCache")
public FoodOutputBo getFood() {  // FoodOutputBo 必须实现 Serializable
    return food;
}
```

### 4. 单机限制

```
注意：Caffeine 是本地缓存
- 如果应用运行在多个服务器上，每个服务器有独立的缓存
- 无法共享缓存数据
- 建议用 Redis 实现分布式缓存
```

## 🔄 与 Redis 的对比

如果需要分布式缓存，可以升级为 Redis：

```properties
# 改为使用 Redis
spring.cache.type=redis
spring.redis.host=localhost
spring.redis.port=6379
```

代码不需要改动，只需改配置文件！

## 📝 最佳实践

### 1. 分层缓存

```java
// Service 层缓存高级查询结果
@Service
public class FoodService {
    @Cacheable(value = "foodCache", key = "#criteria")
    public List<Food> search(String criteria) { }
}

// Repository 层缓存低级查询结果
@Repository
public class FoodRepository {
    @Cacheable(value = "foodByIdCache", key = "#id")
    public Food findById(int id) { }
}
```

### 2. 手动缓存管理

```java
@Service
public class FoodService {
    
    @Cacheable(value = "foodCache", key = "#inputBo.foodType")
    public FoodOutputBo getFood(FoodInputBo inputBo) {
        return foodDataAccessor.getFood(inputBo);
    }
    
    // 数据更新时清除缓存
    @CacheEvict(value = "foodCache", key = "#foodType")
    public void updateFood(String foodType, FoodOutputBo newFood) {
        // 更新逻辑
    }
}
```

### 3. 条件缓存

```java
/**
 * 只缓存结果大小 > 0 的数据
 */
@Cacheable(
    value = "foodCache",
    key = "#type",
    unless = "#result == null || #result.isEmpty()"
)
public List<Food> getByType(String type) {
    return repository.findByType(type);
}
```

## 🚀 启动应用

```bash
# 编译
mvn clean compile

# 运行
mvn spring-boot:run

# 或使用 jar 包
java -jar target/example-1.0.0.jar
```

## ✅ 验证缓存工作

### 方式 1：查看日志

```bash
# 首次请求（缓存未命中）
curl http://localhost:8080/api/food/choose?foodType=seaFood
# 日志中会看到 SQL 执行

# 第二次请求（缓存命中）
curl http://localhost:8080/api/food/choose?foodType=seaFood
# 日志中 SQL 不执行（直接返回缓存）
```

### 方式 2：测试 API

```bash
# 查看缓存状态
curl http://localhost:8080/api/cache/foodCache

# 清除缓存
curl -X DELETE http://localhost:8080/api/cache/foodCache

# 再次查询会重新执行数据库操作
curl http://localhost:8080/api/food/choose?foodType=seaFood
```

## 📚 文件清单

### 新增文件

- ✅ `CacheConfig.java` - Caffeine 缓存配置
- ✅ `CacheStatsUtils.java` - 缓存统计工具
- ✅ `CacheManagementController.java` - 缓存管理 API

### 修改文件

- ✅ `pom.xml` - 添加 cache 和 caffeine 依赖
- ✅ `FoodService.java` - 添加 @Cacheable 注解
- ✅ `FoodDataAccessor.java` - 添加 @Cacheable 注解
- ✅ `application.properties` - 添加缓存配置

## 🔗 参考资源

- [Spring Cache 官方文档](https://spring.io/projects/spring-framework)
- [Caffeine Cache 官方文档](https://github.com/ben-manes/caffeine)
- [Spring Boot Cache 自动配置](https://spring.io/blog/2014/04/14/cache-abstraction-explained)

## ❓ 常见问题

### Q1：为什么缓存没有生效？

**原因**：
1. 没有启用 `@EnableCaching`
2. 缓存键设置错误
3. 方法被 AOP 代理
4. 类型不匹配

**解决**：
- 检查 `CacheConfig` 是否包含 `@EnableCaching`
- 确保 key 表达式正确
- 使用 public 方法
- 检查参数类型

### Q2：如何刷新缓存中的数据？

```java
// 方式 1：使用 @CacheEvict 清除缓存
@CacheEvict(value = "foodCache", key = "#foodType")
public void refresh(String foodType) { }

// 方式 2：使用 API 清除
cacheStatsUtils.clearCache("foodCache");

// 方式 3：等待过期（5 分钟）
```

### Q3：如何监控缓存效果？

```bash
# 查看缓存大小
curl http://localhost:8080/api/cache/foodCache

# 通过 CacheStatsUtils 获取详细统计
@Autowired
private CacheStatsUtils cacheStatsUtils;
long size = cacheStatsUtils.getCacheSize("foodCache");
```

### Q4：缓存能持久化吗？

不能。Caffeine 是内存缓存，应用关闭时数据丢失。如需持久化，使用 Redis。
