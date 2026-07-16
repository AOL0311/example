package com.example.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 食物 JPA 实体类 (Food Entity)
 * 
 * 用途: 代表数据库中的食物表记录
 *       使用 JPA 注解进行数据库映射
 * 
 * 表名: FOOD
 * 
 * 属性说明:
 *   - id: 食物编号 (主键，自动生成)
 *   - foodType: 食物类型 (seaFood=海鲜, meat=肉类)
 *   - name: 食物名称 (例如：魚, 牛肉)
 *   - price: 食物价格 (单位：元)
 * 
 * JPA 注解说明:
 *   - @Entity: 标记此类为 JPA 实体
 *   - @Table: 指定对应的数据库表名
 *   - @Id: 标记主键字段
 *   - @GeneratedValue: 配置主键生成策略
 *   - @Column: 配置列属性
 */
@Entity
@Table(name = "FOOD")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Food {
    
    /**
     * 食物编号 (主键)
     * 
     * 配置说明:
     *   - @Id: 标记为主键
     *   - @GeneratedValue: 使用自动递增策略
     *   - strategy = GenerationType.IDENTITY: 依赖数据库自增（适合 H2/Oracle）
     */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "FOOD_ID")
    private Integer id;
    
    /**
     * 食物类型
     * 
     * 取值范围:
     *   - "seaFood": 海鲜
     *   - "meat": 肉类
     * 
     * 数据库字段: FOOD_TYPE
     * 数据类型: VARCHAR2(50)
     */
    @Column(name = "FOOD_TYPE", length = 50, nullable = false)
    private String foodType;
    
    /**
     * 食物名称
     * 
     * 示例:
     *   - 魚 (海鲜)
     *   - 牛肉 (肉类)
     * 
     * 数据库字段: FOOD_NAME
     * 数据类型: VARCHAR2(100)
     */
    @Column(name = "FOOD_NAME", length = 100, nullable = false)
    private String name;
    
    /**
     * 食物价格
     * 
     * 单位: 元
     * 精度: 10,2 (最多 10 位数字，2 位小数)
     * 
     * 示例:
     *   - 50: 海鲜价格
     *   - 100: 肉类价格
     * 
     * 数据库字段: PRICE
     * 数据类型: NUMBER(10,2)
     */
    @Column(name = "PRICE", precision = 10, scale = 2, nullable = false)
    private Integer price;
}
