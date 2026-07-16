package com.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 食物选择应用启动类 (Spring Boot Application Entry Point)
 * 
 * 用途: 此类是整个 Spring Boot 应用的入口点
 *       负责启动应用、加载配置、初始化 Spring 容器
 * 
 * 主要职责:
 *   1. 作为应用启动的主入口
 *   2. @SpringBootApplication 注解会自动开启：
 *      - 自动配置 (Auto Configuration)
 *      - 组件扫描 (Component Scanning)
 *      - 属性配置 (Configuration Properties)
 *   3. 启动内嵌的 Tomcat Web 服务器
 *   4. 初始化 Spring 容器，加载所有 Bean
 * 
 * 如何启动应用:
 *   1. 使用 Maven 启动:
 *      mvn spring-boot:run
 *   
 *   2. 使用 Java 直接启动 (编译打包后):
 *      java -jar target/example-1.0.0.jar
 *   
 *   3. 使用 IDE 运行:
 *      右键此类 → Run 'FoodChooseApplication.main()'
 * 
 * 启动成功标志:
 *   - 控制台显示 "Tomcat started on port(s): 8080"
 *   - 可以访问 http://localhost:8080/api/food/health
 * 
 * @SpringBootApplication 注解的作用:
 *   - 相当于 @Configuration + @EnableAutoConfiguration + @ComponentScan
 *   - 会自动扫描包含此类的包及其子包中的组件
 */
@SpringBootApplication
public class FoodChooseApplication {

    /**
     * 应用启动的主方法 (Main Entry Point)
     * 
     * 执行流程:
     *   1. 创建 Spring 应用上下文
     *   2. 加载应用配置文件 (application.properties)
     *   3. 启动内嵌 Tomcat 服务器
     *   4. 加载所有的 Bean (Controller, Service, Repository 等)
     *   5. 应用启动完成，等待请求
     * 
     * @param args 命令行参数 (通常为空)
     *             可以通过命令行参数覆盖配置，例如：
     *             java -jar app.jar --server.port=8081
     *             java -jar app.jar --spring.profiles.active=oracle
     */
    public static void main(String[] args) {
        // 启动 Spring Boot 应用
        // 参数 1: FoodChooseApplication.class - 标记此类是启动类
        // 参数 2: args - 命令行参数
        SpringApplication.run(FoodChooseApplication.class, args);
    }
}
