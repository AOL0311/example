package com.example.bean;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * 海鲜域对象 (Domain Object)
 * 
 * 用途: 代表数据库中的海鲜食物实体
 *       在 DataAccessor 层与 Service 层之间传递
 * 
 * 属性说明:
 *   - price: 海鲜价格 (默认: 50元)
 *   - name: 海鲜名称 (默认: 魚)
 * 
 * 职责: 映射数据库查询结果，保存海鲜相关数据
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class SeaFoodDo {
    /** 海鲜价格，单位：元。默认值: 50 */
    private int price;
    
    /** 海鲜名称。默认值: 魚 */
    private String name;
}
