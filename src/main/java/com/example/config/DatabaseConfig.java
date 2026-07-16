package com.example.config;

import org.springframework.context.annotation.Configuration;

/**
 * 数据库配置类 (Database Configuration - JPA 版)
 * 
 * 用途: JPA/Hibernate 版本中，大部分配置由 Spring Boot 自动完成
 *       此配置类作为占位符，以便将来扩展
 * 
 * 主要职责:
 *   1. Spring Boot 会自动配置 DataSource
 *   2. Spring Boot 会自动配置 EntityManagerFactory
 *   3. Spring Boot 会自动配置 TransactionManager
 *   4. JPA 配置由 application.properties 中的 spring.jpa.* 项管理
 * 
 * 改进说明 (相比 JDBC 版本):
 *   1. 不再需要手动创建 JdbcTemplate bean
 *   2. JPA 自动处理数据库映射和事务管理
 *   3. 配置更加简洁，由 Spring Boot 自动完成
 * 
 * 配置来源:
 *   - application.properties - 主配置
 *   - application-h2.properties - H2 开发配置
 *   - application-oracle.properties - Oracle 生产配置
 * 
 * @Configuration 注解:
 *   - 标记此类是 Spring 配置类
 *   - Spring 会在启动时加载此类
 */
@Configuration
public class DatabaseConfig {
    // JPA 配置由 Spring Boot 自动完成
    // 无需手动配置 JdbcTemplate，使用 Spring Data JPA 代替
}
