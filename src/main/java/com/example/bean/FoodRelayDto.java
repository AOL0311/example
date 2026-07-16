package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 食物中继数据传输对象 (Relay DTO)
 * 
 * 用途: 作为 REST API 最终的响应对象返回给客户端
 *       对应 HTTP 响应体中的 JSON 数据
 * 
 * 属性说明:
 *   - price: 食物价格
 *   - name: 食物名称
 * 
 * 示例响应:
 *   {"price": 50, "name": "魚"}
 *   {"price": 100, "name": "牛肉"}
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodRelayDto {
    /** 食物价格，单位：元 */
    private int price;
    
    /** 食物名称 */
    private String name;
}
