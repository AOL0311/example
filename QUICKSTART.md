# 快速启动指南

## 1. 项目编译和启动

### 使用 H2 数据库（推荐用于开发测试）

```bash
# 进入项目目录
cd d:\WORK\example

# 编译项目
mvn clean compile

# 运行应用
mvn spring-boot:run

# 应用启动后访问
http://localhost:8080/api/food/health
```

### 使用 Oracle 数据库

1. **修改数据库连接配置**:
   - 编辑文件: `src/main/resources/application-oracle.properties`
   - 修改以下配置为您的 Oracle 数据库信息:
     ```properties
     spring.datasource.url=jdbc:oracle:thin:@your_host:1521:your_sid
     spring.datasource.username=your_username
     spring.datasource.password=your_password
     ```

2. **运行应用**:
   ```bash
   mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=oracle"
   ```

## 2. 测试 API

### 方法 1: 使用 Postman

1. 导入 `postman_collection.json` 文件到 Postman
2. 选择要测试的请求
3. 点击 **Send** 发送请求

### 方法 2: 使用 cURL

```bash
# 测试 1: 选择海鲜
curl -X POST http://localhost:8080/api/food/choose \
  -H "Content-Type: application/json" \
  -d '{"foodType":"seaFood"}'

# 测试 2: 选择肉类
curl -X POST http://localhost:8080/api/food/choose \
  -H "Content-Type: application/json" \
  -d '{"foodType":"meat"}'

# 测试 3: 使用 GET 请求
curl "http://localhost:8080/api/food/choose?foodType=seaFood"

# 测试 4: 健康检查
curl http://localhost:8080/api/food/health
```

### 方法 3: 使用 Maven 运行 JUnit 测试

```bash
# 运行所有测试
mvn test

# 运行特定测试类
mvn test -Dtest=FoodControllerTest

# 运行特定测试方法
mvn test -Dtest=FoodControllerTest#testChooseFoodSeaFood
```

## 3. 预期测试结果

### 测试用例 1: 选择海鲜 (POST)

**请求**:
```
POST /api/food/choose
Content-Type: application/json

{"foodType":"seaFood"}
```

**预期响应**:
```
HTTP 200 OK
{
  "price": 50,
  "name": "魚"
}
```

### 测试用例 2: 选择肉类 (POST)

**请求**:
```
POST /api/food/choose
Content-Type: application/json

{"foodType":"meat"}
```

**预期响应**:
```
HTTP 200 OK
{
  "price": 100,
  "name": "牛肉"
}
```

## 4. 项目目录结构

```
d:\WORK\example\
├── pom.xml                                    # Maven 配置文件
├── README.md                                  # 详细文档
├── QUICKSTART.md                              # 本文件
├── postman_collection.json                    # Postman 测试集合
└── src/
    ├── main/
    │   ├── java/com/example/
    │   │   ├── FoodChooseApplication.java
    │   │   ├── bean/
    │   │   │   ├── FoodDto.java
    │   │   │   ├── FoodInputBo.java
    │   │   │   ├── FoodOutputBo.java
    │   │   │   ├── FoodRelayDto.java
    │   │   │   ├── SeaFoodDo.java
    │   │   │   └── MeatDo.java
    │   │   ├── controller/
    │   │   │   └── FoodController.java
    │   │   ├── service/
    │   │   │   └── FoodService.java
    │   │   ├── dataccessor/
    │   │   │   └── FoodDataAccessor.java
    │   │   └── config/
    │   │       └── DatabaseConfig.java
    │   └── resources/
    │       ├── application.properties
    │       ├── application-h2.properties
    │       └── application-oracle.properties
    └── test/
        └── java/com/example/
            ├── controller/
            │   └── FoodControllerTest.java
            └── service/
                └── FoodServiceTest.java
```

## 5. 常见问题

### Q1: 如何切换数据库？

**A**: 修改 `application.properties` 中的 `spring.profiles.active` 属性：
- H2: `spring.profiles.active=h2`
- Oracle: `spring.profiles.active=oracle`

### Q2: H2 Web Console 在哪里？

**A**: 应用运行时访问 `http://localhost:8080/h2-console`

### Q3: 如何修改应用端口？

**A**: 在 `application.properties` 中修改：
```properties
server.port=8081
```

### Q4: 如何查看详细日志？

**A**: 在 `application.properties` 中设置：
```properties
logging.level.com.example=DEBUG
```

## 6. 下一步

1. ✅ 项目已支持 POST 和 GET 请求
2. ✅ 已包含完整的 JUnit 测试
3. ✅ 支持 Oracle 和 H2 数据库
4. ✅ 使用 JdbcTemplate + 嵌入式 SQL
5. ⭕ 可选：添加数据库初始化脚本
6. ⭕ 可选：实现更多 CRUD 操作
7. ⭕ 可选：添加 Swagger 文档

## 7. 联系和支持

如有问题，请检查 README.md 获取更多详情。
