# Spring Boot 项目编译和测试指南

## 1. 项目编译

### 前置条件

- Java 17+
- Maven 3.8+

### 编译步骤

```bash
# 进入项目目录
cd d:\WORK\example

# 清理并编译项目
mvn clean compile

# 输出应该显示
[INFO] BUILD SUCCESS
```

### 只编译不运行

```bash
mvn compile
```

### 编译并打包 JAR

```bash
mvn clean package -DskipTests
```

编译后 JAR 文件位置: `target/example-1.0.0.jar`

## 2. 项目启动

### 使用 Maven 启动

**H2 数据库 (默认)**:
```bash
mvn spring-boot:run
```

**Oracle 数据库**:
```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--spring.profiles.active=oracle"
```

### 使用 JAR 文件启动

```bash
# 先打包
mvn clean package -DskipTests

# 启动应用 (H2)
java -jar target/example-1.0.0.jar

# 启动应用 (Oracle)
java -Dspring.profiles.active=oracle -jar target/example-1.0.0.jar
```

### 指定端口启动

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--server.port=8081"
```

## 3. JUnit 测试

### 运行所有测试

```bash
mvn test
```

**预期输出**:
```
[INFO] -------------------------------------------------------
[INFO]  T E S T S
[INFO] -------------------------------------------------------
[INFO] Running com.example.controller.FoodControllerTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] Running com.example.service.FoodServiceTest
[INFO] Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
[INFO] -------------------------------------------------------
[INFO] BUILD SUCCESS
```

### 运行特定测试类

```bash
# 运行 Controller 测试
mvn test -Dtest=FoodControllerTest

# 运行 Service 测试
mvn test -Dtest=FoodServiceTest
```

### 运行特定测试方法

```bash
# 测试选择海鲜
mvn test -Dtest=FoodControllerTest#testChooseFoodSeaFood

# 测试选择肉类
mvn test -Dtest=FoodServiceTest#testGetFoodMeat
```

### 生成测试覆盖率报告

```bash
mvn clean test jacoco:report
```

覆盖率报告位置: `target/site/jacoco/index.html`

## 4. 依赖分析

### 查看项目依赖树

```bash
mvn dependency:tree
```

### 显示依赖冲突

```bash
mvn dependency:tree -Dverbose
```

### 更新所有依赖

```bash
mvn versions:display-dependency-updates
```

## 5. 日志和调试

### 启用 DEBUG 日志

修改 `application.properties`:
```properties
logging.level.root=INFO
logging.level.com.example=DEBUG
logging.level.org.springframework.web=DEBUG
```

### 查看 Spring 启动日志

```bash
mvn spring-boot:run -Dspring-boot.run.arguments="--debug"
```

## 6. 常用 Maven 命令

| 命令 | 说明 |
|------|------|
| `mvn clean` | 清理 target 目录 |
| `mvn compile` | 编译源代码 |
| `mvn test` | 编译并运行所有测试 |
| `mvn package` | 打包为 JAR 文件 |
| `mvn install` | 安装到本地仓库 |
| `mvn deploy` | 部署到远程仓库 |
| `mvn site` | 生成项目网站 |
| `mvn clean install` | 清理、编译、测试、打包、安装 |

## 7. IDE 集成

### IntelliJ IDEA

1. File → Open → 选择项目路径
2. Maven 项目会自动识别
3. 右键项目 → Maven → Reimport
4. Run → Run...（选择应用启动类）

### Visual Studio Code

1. 打开项目文件夹
2. 安装 "Extension Pack for Java"
3. 按 F5 启动调试

## 8. 故障排除

### 编译失败

**问题**: `[ERROR] COMPILATION ERROR`

**解决方案**:
```bash
# 清理并重新编译
mvn clean compile

# 检查 Java 版本
java -version

# 确保 Java 17+
```

### 测试失败

**问题**: `BUILD FAILURE - Tests run: X, Failures: X`

**解决方案**:
```bash
# 运行单个测试查看详情
mvn test -Dtest=TestClassName -X

# 查看测试报告
target/surefire-reports/
```

### 依赖下载失败

**问题**: `[ERROR] Could not find artifact`

**解决方案**:
```bash
# 清理本地仓库
rm -rf ~/.m2/repository

# 重新下载依赖
mvn clean install
```

## 9. 性能优化

### 并行编译

```bash
mvn -T 1C clean install
```

### 跳过测试加快编译

```bash
mvn clean install -DskipTests
```

### 使用本地缓存

```bash
mvn -o clean install
```

## 10. 检查清单

- [ ] Java 17+ 已安装
- [ ] Maven 3.8+ 已安装
- [ ] 项目可以编译
- [ ] 所有测试通过
- [ ] 应用可以启动
- [ ] API 可以访问
- [ ] 选择海鲜返回 name=魚, price=50
- [ ] 选择肉类返回 name=牛肉, price=100
