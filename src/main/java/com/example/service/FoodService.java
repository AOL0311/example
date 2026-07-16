package com.example.service;

import com.example.bean.FoodInputBo;
import com.example.bean.FoodOutputBo;
import com.example.dataccessor.FoodDataAccessor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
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
 * 特点: 验证输入、批量业务规则检验、业务事务管理
 * 
 * 缓存策略:
 *   - 使用 Caffeine 本地缓存加速查询
 *   - @Cacheable 注解自动缓存查询结果
 *   - 缓存键基于 foodType 参数
 *   - 缓存失效时间：5 分钟
 *   - 最大缓存容量：1000 条记录
 */
@Service
public class FoodService {

    /** 注入 DataAccessor 帮助查询数据库 */
    @Autowired
    private FoodDataAccessor foodDataAccessor;

    /**
     * 处理食物选择业务（支持 Caffeine 缓存）
     * 
     * 执行流程:
     *   1. 检查 Caffeine 缓存中是否存在该 foodType 的结果
     *      - 缓存命中：直接返回缓存结果（极速响应）
     *      - 缓存未命中：执行以下步骤
     *   2. 验证输入是否为 Null
     *   3. 验证 foodType 是否有效
     *   4. 根据 foodType 的值调用相关的 DataAccessor 方法
     *   5. 将查询结果转换为 FoodOutputBo 返回
     *   6. 自动缓存返回结果（下次查询会直接使用缓存）
     * 
     * @param inputBo 输入业务对象，包含食物类型
     * @return FoodOutputBo 输出业务对象，包含价格和名称
     * @throws IllegalArgumentException 如果输入或 foodType 无效
     * 
     * 示例 1 (第一次查询 - 缓存未命中):
     *   输入: FoodInputBo(foodType="seaFood")
     *   执行流程：1. 查询数据库 2. 返回结果 3. 缓存结果
     *   输出: FoodOutputBo(price=50, name="魚")
     *   耗时: ~100ms (取决于数据库连接速度)
     * 
     * 示例 2 (第二次查询 - 缓存命中):
     *   输入: FoodInputBo(foodType="seaFood")
     *   执行流程：直接返回缓存结果（无需查询数据库）
     *   输出: FoodOutputBo(price=50, name="魚")
     *   耗时: <1ms (从内存中读取)
     * 
     * 示例 3 (异常情形):
     *   输入: FoodInputBo(foodType="invalid")
     *   结果: IllegalArgumentException("Unknown food type: invalid")
     * 
     * @Cacheable 注解说明:
     *   - value="foodCache" - 缓存名称为 "foodCache"
     *   - key="#inputBo.foodType" - 缓存键使用 inputBo.foodType 字段值
     *   - 例：foodType="seaFood" 时，缓存键为 "seaFood"
     */
    @Cacheable(value = "foodCache", key = "#inputBo.foodType")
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
