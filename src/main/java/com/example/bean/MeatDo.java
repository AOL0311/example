package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 肉类域对象 (Domain Object)
 * 
 * 用途: 代表数据库中的肉类食物实体
 *       在 DataAccessor 层与 Service 层之间传递
 * 
 * 属性说明:
 *   - price: 肉类价格 (默认: 100元)
 *   - name: 肉类名称 (默认: 牛肉)
 * 
 * 职责: 映射数据库查询结果，保存肉类相关数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MeatDo {
    /** 肉类价格，单位：元。默认值: 100 */
    private int price;
    
    /** 肉类名称。默认值: 牛肉 */
    private String name;
}
