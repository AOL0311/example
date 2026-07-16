package com.example.controller;

import com.example.bean.FoodDto;
import com.example.bean.FoodRelayDto;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.is;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 食物控制器单元测试 (FoodController Unit Test - JPA 版)
 * 
 * 用途: 使用 JUnit 5 对 FoodController REST API 进行单元测试
 *       验证每个 API 端点是否正确地处理请求和返回响应
 * 
 * 测试范围:
 *   1. POST /api/food/choose - 选择海鲜和肉类
 *   2. GET /api/food/choose - 使用查询参数选择食物
 *   3. GET /api/food/health - 健康检查
 *   4. 异常处理 - 无效食物类型
 * 
 * 测试框架:
 *   - JUnit 5: 现代 Java 单元测试框架
 *   - Spring Boot Test: Spring 测试支持
 *   - MockMvc: 虚拟 HTTP 请求测试工具
 *   - Hamcrest: 测试断言库
 * 
 * 数据源说明:
 *   - @SpringBootTest: 加载整个应用上下文进行集成测试
 *   - @ActiveProfiles("h2"): 使用 H2 内存数据库
 *   - JPA 自动创建 FOOD 表
 *   - data.sql 自动插入测试数据
 *   - 每个测试方法都使用真实的数据库操作
 * 
 * @SpringBootTest: 加载整个应用上下文进行集成测试
 * @AutoConfigureMockMvc: 自动配置 MockMvc Bean
 * @ActiveProfiles("h2"): 使用 H2 内存数据库进行测试
 */
@SpringBootTest
@AutoConfigureMockMvc
@ActiveProfiles("h2")
public class FoodControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    /**
     * Test case 1: Choose sea food with POST request
     * When foodType is "seaFood", expect name="魚" and price=50
     */
    @Test
    public void testChooseFoodSeaFood() throws Exception {
        FoodDto foodDto = new FoodDto("seaFood");
        
        mockMvc.perform(post("/api/food/choose")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(foodDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("魚")))
                .andExpect(jsonPath("$.price", is(50)));
    }

    /**
     * Test case 2: Choose meat with POST request
     * When foodType is "meat", expect name="牛肉" and price=100
     */
    @Test
    public void testChooseFoodMeat() throws Exception {
        FoodDto foodDto = new FoodDto("meat");
        
        mockMvc.perform(post("/api/food/choose")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(foodDto)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("牛肉")))
                .andExpect(jsonPath("$.price", is(100)));
    }

    /**
     * Test case 3: Choose sea food with GET request (query parameter)
     */
    @Test
    public void testChooseFoodSeaFoodByParam() throws Exception {
        mockMvc.perform(get("/api/food/choose")
                .param("foodType", "seaFood")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("魚")))
                .andExpect(jsonPath("$.price", is(50)));
    }

    /**
     * Test case 4: Choose meat with GET request (query parameter)
     */
    @Test
    public void testChooseFoodMeatByParam() throws Exception {
        mockMvc.perform(get("/api/food/choose")
                .param("foodType", "meat")
                .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.name", is("牛肉")))
                .andExpect(jsonPath("$.price", is(100)));
    }

    /**
     * Test case 5: Health check
     */
    @Test
    public void testHealthCheck() throws Exception {
        mockMvc.perform(get("/api/food/health"))
                .andExpect(status().isOk());
    }

    /**
     * Test case 6: Invalid food type
     */
    @Test
    public void testChooseFoodInvalidType() throws Exception {
        FoodDto foodDto = new FoodDto("invalid");
        
        mockMvc.perform(post("/api/food/choose")
                .contentType(MediaType.APPLICATION_JSON)
                .content(objectMapper.writeValueAsString(foodDto)))
                .andExpect(status().isBadRequest());
    }
}
