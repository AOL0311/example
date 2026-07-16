package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 食物数据传输对象 (Data Transfer Object)
 * 
 * 用途: 作为 REST API 的请求/响应对象，用于在客户端和服务器之间传输食物数据
 * 
 * 属性说明:
 *   - foodType: 食物类型 (支持: seaFood=海鲜, meat=肉类)
 * 
 * 示例:
 *   输入请求: {"foodType":"seaFood"}
 *   输出响应: {"foodType":"seaFood", "price":50, "name":"魚"}
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodDto {
    /** 食物类型: seaFood(海鲜) 或 meat(肉类) */
    private String foodType;
}
