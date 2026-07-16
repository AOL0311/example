package com.example.service;

import com.example.bean.FoodInputBo;
import com.example.bean.FoodOutputBo;
import com.example.dataccessor.FoodDataAccessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 食物业务层 (Business Logic Layer / Service)
 * 
 * 用途: 处理所有食物的业务逻辑。可理解为业务规则的执行者
 * 
 * 主要职责:
 *   1. 接收来自 Controller 的输入数据
 *   2. 执行业务逻辑（验证、业务规则）
 *   3. 呵 DataAccessor 层查询数据
 *   4. 输出业务处理的结果给 Controller
 * 
 * 特点: 验证输入、1批量业务规则检验、2业务事务事务管理
 */
@Service
public class FoodService {

    /** 注入 DataAccessor 帮助查询数据库 */
    @Autowired
    private FoodDataAccessor foodDataAccessor;

    /**
     * 处理食物选择业务
     * 
     * 执行流程:
     *   1. 验证输入是否为Null
     *   2. 验证 foodType 是否有效
     *   3. 根据 foodType 的值调用相关的 DataAccessor 方法
     *   4. 将查询结果转换为 FoodOutputBo 改回
     * 
     * @param inputBo 输入业务对象，包含食物类型
     * @return FoodOutputBo 输出业务对象，包含价格和名称
     * @throws IllegalArgumentException 如果输入或 foodType 无效
     * 
     * 示例 1:
     *   输入: FoodInputBo(foodType="seaFood")
     *   输出: FoodOutputBo(price=50, name="魚")
     * 
     * 示例 2:
     *   输入: FoodInputBo(foodType="meat")
     *   输出: FoodOutputBo(price=100, name="牛肉")
     * 
     * 示例 3 (异常情形):
     *   输入: FoodInputBo(foodType="invalid")
     *   收同: IllegalArgumentException("Unknown food type: invalid")
     */
    public FoodOutputBo getFood(FoodInputBo inputBo) {
        // 第一步: 验证输入是否为 null
        if (inputBo == null || inputBo.getFoodType() == null) {
            throw new IllegalArgumentException("食物类型不能为空");
        }

        // 第二步: 获取食物类型
        String foodType = inputBo.getFoodType();
        
        // 第三步: 根据 foodType 选择处理
        if ("seaFood".equalsIgnoreCase(foodType)) {
            // 情况 1：选择海鲜 - 会呵 DataAccessor 查询海鲜信息
            var seaFood = foodDataAccessor.getSeaFood(foodType);
            return new FoodOutputBo(seaFood.getPrice(), seaFood.getName());
        } else if ("meat".equalsIgnoreCase(foodType)) {
            // 情况 2：选择肉类 - 会呵 DataAccessor 查询肉类信息
            var meat = foodDataAccessor.getMeat(foodType);
            return new FoodOutputBo(meat.getPrice(), meat.getName());
        } else {
            // 情况 3：未知的 foodType - 抛出异常、输告错误
            throw new IllegalArgumentException("未知的食物类型: " + foodType);
        }
    }
}
