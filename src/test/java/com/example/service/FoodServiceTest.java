package com.example.service;

import com.example.bean.FoodInputBo;
import com.example.bean.FoodOutputBo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

/**
 * 食物服务单元测试 (FoodService Unit Test - JPA 版)
 * 
 * 用途: 使用 JUnit 5 对 FoodService 业务逻辑层进行单元测试
 *       验证业务处理逻辑是否正确
 * 
 * 测试范围:
 *   1. 选择海鲜 - 验证业务处理流程
 *   2. 选择肉类 - 验证业务处理流程
 *   3. 大小写不敏感 - 验证输入验证
 *   4. 无效类型异常 - 验证异常处理
 *   5. Null 输入处理 - 验证异常处理
 *   6. Null foodType 处理 - 验证异常处理
 * 
 * 测试框架:
 *   - JUnit 5: 现代 Java 单元测试框架
 *   - Spring Boot Test: Spring 测试支持
 *   - Mockito: Mock 对象框架
 * 
 * 数据源说明:
 *   - @SpringBootTest: 加载整个应用上下文进行集成测试
 *   - @ActiveProfiles("h2"): 使用 H2 内存数据库
 *   - 使用 JPA 进行数据访问（而不是 JDBC）
 *   - data.sql 会自动初始化测试数据
 */
@SpringBootTest
@ActiveProfiles("h2")
public class FoodServiceTest {

    @Autowired
    private FoodService foodService;

    /**
     * 测试用例 1: 获取海鲜
     * 
     * 测试目的:
     *   验证选择海鲜时，FoodService 是否返回正确的价格和名称
     * 
     * 测试步骤:
     *   1. 创建 FoodInputBo，设置 foodType="seaFood"
     *   2. 调用 foodService.getFood()
     *   3. 验证返回值为 FoodOutputBo(50, "魚")
     * 
     * 预期结果: PASS
     */
    @Test
    public void testGetFoodSeaFood() {
        FoodInputBo inputBo = new FoodInputBo("seaFood");
        FoodOutputBo output = foodService.getFood(inputBo);
        
        assertNotNull(output);
        assertEquals("魚", output.getName());
        assertEquals(50, output.getPrice());
    }

    /**
     * 测试用例 2: 获取肉类
     * 
     * 测试目的:
     *   验证选择肉类时，FoodService 是否返回正确的价格和名称
     * 
     * 测试步骤:
     *   1. 创建 FoodInputBo，设置 foodType="meat"
     *   2. 调用 foodService.getFood()
     *   3. 验证返回值为 FoodOutputBo(100, "牛肉")
     * 
     * 预期结果: PASS
     */
    @Test
    public void testGetFoodMeat() {
        FoodInputBo inputBo = new FoodInputBo("meat");
        FoodOutputBo output = foodService.getFood(inputBo);
        
        assertNotNull(output);
        assertEquals("牛肉", output.getName());
        assertEquals(100, output.getPrice());
    }

    /**
     * 测试用例 3: 大小写不敏感
     * 
     * 测试目的:
     *   验证 FoodService 是否能正确处理大写的食物类型
     *   输入 "SEAFOOD" (大写)，期望返回正确的海鲜信息
     * 
     * 测试步骤:
     *   1. 创建 FoodInputBo，设置 foodType="SEAFOOD" (全大写)
     *   2. 调用 foodService.getFood()
     *   3. 验证返回值为 FoodOutputBo(50, "魚")
     * 
     * 预期结果: PASS (大小写不敏感)
     */
    @Test
    public void testGetFoodSeaFoodCaseInsensitive() {
        FoodInputBo inputBo = new FoodInputBo("SEAFOOD");
        FoodOutputBo output = foodService.getFood(inputBo);
        
        assertNotNull(output);
        assertEquals("魚", output.getName());
        assertEquals(50, output.getPrice());
    }

    /**
     * 测试用例 4: 无效食物类型异常
     * 
     * 测试目的:
     *   验证当输入无效的食物类型时，FoodService 是否抛出异常
     *   输入 "invalid" (无效类型)，期望抛出 IllegalArgumentException
     * 
     * 测试步骤:
     *   1. 创建 FoodInputBo，设置 foodType="invalid"
     *   2. 调用 foodService.getFood()，期望抛出异常
     *   3. 验证异常类型为 IllegalArgumentException
     * 
     * 预期结果: PASS (异常被正确抛出)
     */
    @Test
    public void testGetFoodInvalidType() {
        FoodInputBo inputBo = new FoodInputBo("invalid");
        
        assertThrows(IllegalArgumentException.class, () -> {
            foodService.getFood(inputBo);
        });
    }

    /**
     * 测试用例 5: Null 输入处理
     * 
     * 测试目的:
     *   验证当输入为 null 时，FoodService 是否正确抛出异常
     * 
     * 测试步骤:
     *   1. 调用 foodService.getFood(null)，传入 null
     *   2. 期望抛出 IllegalArgumentException
     *   3. 验证异常类型为 IllegalArgumentException
     * 
     * 预期结果: PASS (异常被正确抛出)
     */
    @Test
    public void testGetFoodNullInput() {
        assertThrows(IllegalArgumentException.class, () -> {
            foodService.getFood(null);
        });
    }

    /**
     * 测试用例 6: Null foodType 处理
     * 
     * 测试目的:
     *   验证当 foodType 为 null 时，FoodService 是否正确抛出异常
     * 
     * 测试步骤:
     *   1. 创建 FoodInputBo，但不设置 foodType (默认为 null)
     *   2. 调用 foodService.getFood()
     *   3. 期望抛出 IllegalArgumentException
     *   4. 验证异常类型为 IllegalArgumentException
     * 
     * 预期结果: PASS (异常被正确抛出)
     */
    @Test
    public void testGetFoodNullFoodType() {
        FoodInputBo inputBo = new FoodInputBo(null);
        
        assertThrows(IllegalArgumentException.class, () -> {
            foodService.getFood(inputBo);
        });
    }
}
