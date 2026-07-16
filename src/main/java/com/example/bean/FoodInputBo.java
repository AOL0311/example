package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 食物输入业务对象 (Business Object)
 * 
 * 用途: 在 Controller 和 Service 之间传递食物输入数据
 *       作为业务逻辑层的输入参数
 * 
 * 属性说明:
 *   - foodType: 食物类型 (用户选择的食物种类)
 * 
 * 职责: 封装用户的输入请求，传递给业务层进行处理
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class FoodInputBo {
    /** 食物类型: 用户从前端选择的食物类型 */
    private String foodType;
}
