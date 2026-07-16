# Spring JPA 版改造总结

## 📋 改造概览

本项目已从 **JDBC + JdbcTemplate** 版本升级为 **Spring Data JPA** 版本。

## 🔄 主要改变

### 1. 依赖变更

**移除**：
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-jdbc</artifactId>
</dependency>
```

**添加**：
```xml
<dependency>
    <groupId>org.springframework.boot</groupId>
    <artifactId>spring-boot-starter-data-jpa</artifactId>
</dependency>
```

### 2. 新增文件

#### 📄 Food.java (JPA Entity)
- **路径**: `src/main/java/com/example/entity/Food.java`
- **用途**: JPA 实体类，映射数据库 FOOD 表
- **注解**:
  - `@Entity` - 标记为 JPA 实体
  - `@Table(name = "FOOD")` - 指定表名
  - `@Column` - 配置列属性
  - `@Id` - 主键
  - `@GeneratedValue` - 自动生成策略

#### 📄 FoodRepository.java (Spring Data JPA)
- **路径**: `src/main/java/com/example/repository/FoodRepository.java`
- **用途**: 数据访问接口
- **特点**:
  - 继承 `JpaRepository<Food, Integer>`
  - 自动获得 CRUD 操作方法
  - 支持自定义查询方法（方法名推导）
  - 支持 `@Query` 自定义 JPQL 查询
- **主要方法**:
  - `findByFoodType(String foodType)` - 按类型查询
  - `findFirstByFoodType(String foodType)` - 查询第一条记录
  - `searchByType(String foodType)` - JPQL 自定义查询

### 3. 修改文件

#### 🔧 FoodDataAccessor.java
**改变**:
- 使用 `FoodRepository` 替代 `JdbcTemplate`
- 优化查询逻辑，使用 `Optional` 的函数式 API
- 无需手写 SQL，使用 ORM 自动映射

**优化前** (JDBC 方式):
```java
public SeaFoodDo getSeaFood(String foodType) {
    String sql = "SELECT ? as price, ? as name FROM dual";
    try {
        return jdbcTemplate.queryForObject(sql, 
            (rs, rowNum) -> new SeaFoodDo(FISH_PRICE, FISH),
            FISH_PRICE, FISH
        );
    } catch (Exception e) {
        return new SeaFoodDo(FISH_PRICE, FISH);
    }
}
```

**优化后** (JPA 方式):
```java
public SeaFoodDo getSeaFood(String foodType) {
    return foodRepository.findFirstByFoodType(foodType)
            .map(food -> new SeaFoodDo(food.getPrice(), food.getName()))
            .orElse(new SeaFoodDo(FISH_PRICE, FISH));
}
```

#### 🔧 DatabaseConfig.java
**改变**:
- 移除 `JdbcTemplate @Bean` 配置
- 配置由 Spring Boot 自动完成
- 代码大大简化

**简化后**:
```java
@Configuration
public class DatabaseConfig {
    // JPA 配置由 Spring Boot 自动完成
}
```

#### 🔧 application.properties
**添加 JPA 配置**:
```properties
# JPA/Hibernate 配置
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.use_sql_comments=true
```

#### 🔧 application-h2.properties
**添加**:
```properties
# SQL 初始化模式
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql

# JPA Hibernate 配置
spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.hibernate.naming.physical-strategy=...
```

#### 🔧 application-oracle.properties
**添加**:
```properties
# JPA Hibernate 配置 (Oracle 版)
spring.jpa.database-platform=org.hibernate.dialect.OracleDialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.hibernate.naming.physical-strategy=...
```

### 4. 新增初始化脚本

#### 📄 data.sql
- **路径**: `src/main/resources/data.sql`
- **用途**: 应用启动后自动初始化数据
- **执行时机**: Hibernate 创建表后自动执行
- **内容**: 插入海鲜和肉类初始数据

## 📊 架构对比

### JDBC 版本架构
```
Controller
    ↓
Service
    ↓
DataAccessor (使用 JdbcTemplate 执行 SQL)
    ↓
Database (原生 SQL: SELECT ? FROM dual)
```

### JPA 版本架构
```
Controller
    ↓
Service
    ↓
DataAccessor (使用 FoodRepository)
    ↓
Spring Data JPA (自动生成 SQL)
    ↓
Hibernate (ORM 映射)
    ↓
Database (自动生成的 SQL)
```

## ✨ JPA 的优势

### 1. 代码更简洁
- 无需编写 SQL 语句
- 自动类型转换
- 方法名自动推导查询逻辑

### 2. 面向对象
- 使用实体类而不是结果集
- 支持关联关系（一对多、多对多等）
- 类型安全

### 3. 自动 DDL 管理
- `spring.jpa.hibernate.ddl-auto` 自动创建/更新表
- 无需手写 CREATE TABLE 语句
- 支持版本控制和自动迁移

### 4. 性能优化
- 一级缓存（会话级缓存）
- 二级缓存支持
- 懒加载和渴望加载
- 自动 SQL 优化

### 5. 更好的测试性能
- Repository 接口便于 Mock
- 支持数据库独立测试
- H2 内存数据库自动创建表

## 🔍 关键类说明

### Food Entity
```java
@Entity
@Table(name = "FOOD")
public class Food {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FOOD_ID")
    private Integer id;
    
    @Column(name = "FOOD_TYPE", length = 50)
    private String foodType;
    
    @Column(name = "FOOD_NAME", length = 100)
    private String name;
    
    @Column(name = "PRICE")
    private Integer price;
}
```

### FoodRepository Interface
```java
@Repository
public interface FoodRepository extends JpaRepository<Food, Integer> {
    List<Food> findByFoodType(String foodType);
    Optional<Food> findFirstByFoodType(String foodType);
    
    @Query("SELECT f FROM Food f WHERE f.foodType = :type")
    List<Food> searchByType(@Param("type") String foodType);
}
```

## 📝 SQL 查询示例

### 方法名推导查询
```java
// 对应 SQL: SELECT * FROM FOOD WHERE FOOD_TYPE = ?
foodRepository.findByFoodType("seaFood");

// 对应 SQL: SELECT * FROM FOOD WHERE FOOD_TYPE = ? LIMIT 1
foodRepository.findFirstByFoodType("meat");
```

### @Query 自定义查询
```java
// JPQL: 基于实体而不是表
@Query("SELECT f FROM Food f WHERE f.foodType = :type")
List<Food> searchByType(@Param("type") String foodType);
```

## 🚀 运行方式

### 开发环境 (H2)
```bash
mvn spring-boot:run
# 或
java -jar target/example-1.0.0.jar --spring.profiles.active=h2
```

### 生产环境 (Oracle)
```bash
# 修改 application-oracle.properties 中的连接信息
java -jar target/example-1.0.0.jar --spring.profiles.active=oracle
```

## 📋 检查清单

- ✅ pom.xml 已更新为 spring-boot-starter-data-jpa
- ✅ Food JPA Entity 已创建
- ✅ FoodRepository Spring Data JPA 已创建
- ✅ FoodDataAccessor 已优化使用 Repository
- ✅ DatabaseConfig 已简化
- ✅ application.properties 添加 JPA 配置
- ✅ application-h2.properties 添加 JPA 和初始化配置
- ✅ application-oracle.properties 添加 JPA 配置
- ✅ data.sql 初始化脚本已创建

## 🔗 相关文件位置

```
d:\WORK\example
├── pom.xml ✅ 更新为 JPA
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── entity/
│   │   │   │   └── Food.java ✅ NEW
│   │   │   ├── repository/
│   │   │   │   └── FoodRepository.java ✅ NEW
│   │   │   ├── dataccessor/
│   │   │   │   └── FoodDataAccessor.java ✅ 优化
│   │   │   ├── config/
│   │   │   │   └── DatabaseConfig.java ✅ 简化
│   │   │   └── ...
│   │   └── resources/
│   │       ├── application.properties ✅ 更新
│   │       ├── application-h2.properties ✅ 更新
│   │       ├── application-oracle.properties ✅ 更新
│   │       └── data.sql ✅ NEW
│   └── test/
│       └── ...
└── ...
```

## 💡 最佳实践

### 1. 查询最佳实践
```java
// ✅ 推荐：使用 Optional
Optional<Food> food = foodRepository.findFirstByFoodType("seaFood");
Food result = food.map(...).orElse(defaultValue);

// ❌ 避免：直接调用 get()，可能抛出异常
Food food = foodRepository.findFirstByFoodType("seaFood").get();
```

### 2. 事务管理
```java
// Spring 自动管理事务（@Transactional）
@Service
public class FoodService {
    @Transactional
    public void updateFood(Food food) {
        foodRepository.save(food);
    }
}
```

### 3. 性能优化
```java
// 使用投影或 DTO 查询特定字段
@Query("SELECT new com.example.dto.FoodDto(f.id, f.name) FROM Food f")
List<FoodDto> findAllDtos();
```

## 🐛 故障排除

### 问题：表名不匹配
```
原因: 驼峰式 Java 命名 (foodType) 没有转换为下划线 (food_type)
解决: 配置物理命名策略
spring.jpa.hibernate.naming.physical-strategy=org.hibernate.boot.model.naming.PhysicalNamingStrategyStandardImpl
```

### 问题：SQL 语句不显示
```
原因: 日志级别设置不正确
解决: 启用调试日志
spring.jpa.show-sql=true
logging.level.org.hibernate=DEBUG
```

### 问题：初始化数据没有插入
```
原因: data.sql 没有被执行
解决: 检查配置
spring.sql.init.mode=always
spring.sql.init.data-locations=classpath:data.sql
```

## 📚 参考资源

- [Spring Data JPA 官方文档](https://spring.io/projects/spring-data-jpa)
- [Hibernate 官方文档](https://hibernate.org/)
- [Spring Boot JPA 自动配置](https://spring.io/guides/gs/accessing-data-jpa/)
