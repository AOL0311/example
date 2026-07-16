package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 食物输出业务对象 (Business Object)
 * 
 * 用途: 在 Service 和 Controller 之间传递食物输出数据
 *       作为业务逻辑层的输出结果
 * 
 * 属性说明:
 *   - price: 食物价格 (整数，单位：元)
 *   - name: 食物名称 (如：魚、牛肉)
 * 
 * 职责: 封装业务处理的结果，返回给 Controller 进行 HTTP 响应
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodOutputBo {
    /** 食物价格，单位：元 */
    private int price;
    
    /** 食物名称 */
    private String name;
}
