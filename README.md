# Food Choose Service - Spring Boot REST API

## 项目概述

这是一个基于 Spring Boot 的 REST API 项目，实现了食物选择服务。该项目采用 MVC 架构，使用 JdbcTemplate 和嵌入式 SQL，支持 Oracle 数据库连接。

## 技术栈

- **框架**: Spring Boot 3.1.5
- **构建工具**: Maven
- **数据库**: Oracle (可配置) / H2 (默认)
- **JDBC**: Spring JdbcTemplate
- **测试**: JUnit 5, Spring Test
- **日志**: SLF4J/Logback

## 项目结构

```
example/
├── src/
│   ├── main/
│   │   ├── java/com/example/
│   │   │   ├── FoodChooseApplication.java          # 应用启动类
│   │   │   ├── bean/                               # 数据模型层
│   │   │   │   ├── FoodDto.java
│   │   │   │   ├── FoodInputBo.java
│   │   │   │   ├── FoodOutputBo.java
│   │   │   │   ├── FoodRelayDto.java
│   │   │   │   ├── SeaFoodDo.java
│   │   │   │   └── MeatDo.java
│   │   │   ├── controller/                         # 控制器层 (REST API)
│   │   │   │   └── FoodController.java
│   │   │   ├── service/                            # 业务逻辑层
│   │   │   │   └── FoodService.java
│   │   │   ├── dataccessor/                        # 数据访问层
│   │   │   │   └── FoodDataAccessor.java
│   │   │   └── config/                             # 配置类
│   │   │       └── DatabaseConfig.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── application-h2.properties           # H2 数据库配置
│   │       └── application-oracle.properties       # Oracle 数据库配置
│   └── test/
│       └── java/com/example/
│           ├── controller/
│           │   └── FoodControllerTest.java
│           └── service/
│               └── FoodServiceTest.java
└── pom.xml
```

## 功能介绍

### Controller - REST API 端点

#### 1. POST /api/food/choose - 选择食物 (JSON 请求体)

**请求**:
```json
{
  "foodType": "seaFood"
}
```

**响应** (成功):
```json
{
  "price": 50,
  "name": "魚"
}
```

**支持的食物类型**:
- `seaFood`: 返回 name="魚", price=50
- `meat`: 返回 name="牛肉", price=100

#### 2. GET /api/food/choose - 选择食物 (查询参数)

**请求**:
```
GET /api/food/choose?foodType=meat
```

**响应**:
```json
{
  "price": 100,
  "name": "牛肉"
}
```

#### 3. GET /api/food/health - 健康检查

**请求**:
```
GET /api/food/health
```

**响应**:
```
Food Service is running
```

## 安装和运行

### 前置要求

- Java 17+
- Maven 3.8+
- (可选) Oracle 数据库

### 步骤 1: 构建项目

```bash
cd example
mvn clean install
```

### 步骤 2: 运行应用

**使用 H2 数据库 (默认)**:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=h2"
```

或者直接运行：
```bash
mvn spring-boot:run
```

**使用 Oracle 数据库**:

首先，修改 `src/main/resources/application-oracle.properties` 中的数据库连接信息：

```properties
spring.datasource.url=jdbc:oracle:thin:@your_oracle_host:1521:your_sid
spring.datasource.username=your_username
spring.datasource.password=your_password
```

然后运行：
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=oracle"
```

### 步骤 3: 访问应用

应用启动后，访问 `http://localhost:8080`

## API 测试

### 使用 Postman 测试

#### 测试 1: 选择海鲜 (POST)

1. 打开 Postman
2. 选择 **POST** 方法
3. 输入 URL: `http://localhost:8080/api/food/choose`
4. 设置 Headers: `Content-Type: application/json`
5. 设置 Body (raw, JSON):
   ```json
   {
     "foodType": "seaFood"
   }
   ```
6. 点击 **Send**，期望结果:
   ```json
   {
     "price": 50,
     "name": "魚"
   }
   ```

#### 测试 2: 选择肉类 (POST)

1. 选择 **POST** 方法
2. 输入 URL: `http://localhost:8080/api/food/choose`
3. 设置 Headers: `Content-Type: application/json`
4. 设置 Body (raw, JSON):
   ```json
   {
     "foodType": "meat"
   }
   ```
5. 点击 **Send**，期望结果:
   ```json
   {
     "price": 100,
     "name": "牛肉"
   }
   ```

#### 测试 3: 选择海鲜 (GET)

1. 选择 **GET** 方法
2. 输入 URL: `http://localhost:8080/api/food/choose?foodType=seaFood`
3. 点击 **Send**，期望结果:
   ```json
   {
     "price": 50,
     "name": "魚"
   }
   ```

## 运行 JUnit 测试

### 运行所有测试

```bash
mvn test
```

### 运行特定测试类

```bash
mvn test -Dtest=FoodControllerTest
mvn test -Dtest=FoodServiceTest
```

### 运行特定测试方法

```bash
mvn test -Dtest=FoodControllerTest#testChooseFoodSeaFood
mvn test -Dtest=FoodServiceTest#testGetFoodMeat
```

## 架构设计

### 分层架构

```
┌─────────────────────┐
│   FoodController    │  REST API 层
│   (annotation)      │
└──────────┬──────────┘
           │
┌──────────▼──────────┐
│   FoodService       │  业务逻辑层
│   (annotation)      │
└──────────┬──────────┘
           │
┌──────────▼──────────┐
│FoodDataAccessor     │  数据访问层
│(JdbcTemplate+SQL)   │
└──────────┬──────────┘
           │
┌──────────▼──────────┐
│   DataSource        │  数据源
│  (Oracle/H2)        │
└─────────────────────┘
```

### 依赖注入

- **Controller** 通过 @Autowired 注入 Service
- **Service** 通过 @Autowired 注入 DataAccessor
- **DataAccessor** 通过 @Autowired 注入 JdbcTemplate

## 数据库配置

### Oracle 数据库配置

编辑 `application-oracle.properties`:

```properties
spring.datasource.url=jdbc:oracle:thin:@localhost:1521:xe
spring.datasource.driverClassName=oracle.jdbc.OracleDriver
spring.datasource.username=scott
spring.datasource.password=tiger
```

### H2 数据库配置 (开发环境)

H2 是内存数据库，无需额外配置，自动启动。

**访问 H2 Console**: `http://localhost:8080/h2-console`

## 项目特性

✅ 全注解配置 (无 XML)  
✅ 使用 JdbcTemplate + 嵌入式 SQL  
✅ Spring Boot 自动配置  
✅ REST API 设计  
✅ MVC 分层架构  
✅ 完整的 JUnit 测试  
✅ 支持 Oracle 和 H2 数据库  
✅ Lombok 简化代码  
✅ 异常处理  

## 故障排除

### 问题 1: Oracle 驱动加载失败

**解决方案**: 确保 Oracle JDBC 驱动已正确添加到 pom.xml

```xml
<dependency>
    <groupId>com.oracle.database.jdbc</groupId>
    <artifactId>ojdbc11</artifactId>
    <version>21.11.0.0</version>
</dependency>
```

### 问题 2: 连接超时

**解决方案**: 检查 Oracle 连接信息是否正确，确保数据库服务运行中

### 问题 3: 测试失败

**解决方案**: 确保测试配置使用 H2 数据库 (@ActiveProfiles("h2"))

## 下一步改进建议

1. 添加数据库初始化脚本
2. 实现 CRUD 操作
3. 添加日志记录
4. 实现身份认证和授权
5. 添加 API 文档 (Swagger/SpringDoc)
6. 实现缓存机制
7. 添加性能监控

## 许可证

该项目仅供学习和参考使用。
