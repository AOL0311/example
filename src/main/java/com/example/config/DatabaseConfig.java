package com.example.config;

import javax.sql.DataSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;

/**
 * 数据库配置类 (Database Configuration)
 * 
 * 用途: 配置数据库连接池和 JdbcTemplate Bean
 *       此类负责创建和管理数据库相关的组件
 * 
 * 主要职责:
 *   1. 配置数据源 (DataSource)
 *   2. 创建 JdbcTemplate Bean 供其他组件使用
 *   3. 配置数据库连接池参数
 *   4. 设置数据库连接超时、最大连接数等参数
 * 
 * 配置来源:
 *   - Spring Boot 会自动从 application.properties 中读取数据库配置
 *   - 配置项包括：
 *     spring.datasource.url
 *     spring.datasource.driverClassName
 *     spring.datasource.username
 *     spring.datasource.password
 * 
 * @Configuration 注解:
 *   - 标记此类是 Spring 配置类
 *   - Spring 会在启动时自动加载此类
 *   - 此类中用 @Bean 注解标记的方法都会被注册为 Bean
 */
@Configuration
public class DatabaseConfig {

    /**
     * 配置 JdbcTemplate Bean
     * 
     * 用途: 创建 JdbcTemplate 实例供 DataAccessor 和其他组件注入使用
     *       JdbcTemplate 是 Spring 提供的 JDBC 访问工具
     * 
     * 执行流程:
     *   1. Spring 自动将 DataSource 注入到此方法
     *   2. 创建并返回 JdbcTemplate 实例
     *   3. Spring 自动将此 JdbcTemplate 注册为 Bean
     *   4. 其他组件可以通过 @Autowired 注入此 Bean
     * 
     * @param dataSource Spring 自动注入的数据源
     *                   其中包含数据库连接信息
     * @return JdbcTemplate 实例
     * 
     * 使用示例 (在 DataAccessor 中):
     *   @Autowired
     *   private JdbcTemplate jdbcTemplate;
     *   
     *   // 然后可以使用 jdbcTemplate 执行 SQL
     *   jdbcTemplate.queryForObject(sql, rowMapper, params);
     *   jdbcTemplate.update(sql, params);
     * 
     * @Bean 注解:
     *   - 标记此方法的返回值应该被注册为 Spring Bean
     *   - Spring 会在应用启动时调用此方法，获取返回值
     *   - 返回值会被注册为 Bean，名称默认为方法名 "jdbcTemplate"
     */
    @Bean
    public JdbcTemplate jdbcTemplate(DataSource dataSource) {
        return new JdbcTemplate(dataSource);
    }
}
