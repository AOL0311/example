package com.example.service;

import com.example.bean.FoodDto;
import java.util.List;

/**
 * 高级食物服务接口 (Advanced Food Service Interface)
 * 
 * 用途: 定义更多高级的食物数据库操作接口
 *       为将来的 CRUD 扩展提供标准化的接口定义
 * 
 * 主要职责:
 *   1. 定义 Create (创建) 操作
 *   2. 定义 Read (读取) 操作
 *   3. 定义 Update (更新) 操作
 *   4. 定义 Delete (删除) 操作
 *   5. 定义其他查询操作
 * 
 * 实现方式:
 *   - 此接口可以由 AdvancedFoodService 类实现
 *   - 目前仅定义接口，具体实现可根据需求添加
 * 
 * @author Food Service Team
 * @version 1.0
 */
public interface IAdvancedFoodService {

    /**
     * 保存新的食物项
     * 
     * @param foodDto 食物数据传输对象
     * @return 保存的食物 ID
     */
    Integer saveFood(FoodDto foodDto);

    /**
     * 通过 ID 获取食物
     * 
     * @param foodId 食物 ID
     * @return FoodDto 对象
     */
    FoodDto getFoodById(Integer foodId);

    /**
     * 获取所有食物
     * 
     * @return FoodDto 对象列表
     */
    List<FoodDto> getAllFoods();

    /**
     * 更新食物信息
     * 
     * @param foodId 食物 ID (要更新的食物)
     * @param foodDto 更新后的食物数据
     * @return 成功返回 true，失败返回 false
     */
    boolean updateFood(Integer foodId, FoodDto foodDto);

    /**
     * 通过 ID 删除食物
     * 
     * @param foodId 食物 ID (要删除的食物)
     * @return 成功返回 true，失败返回 false
     */
    boolean deleteFood(Integer foodId);

    /**
     * 通过类型查询食物
     * 
     * @param foodType 食物类型 (seaFood=海鲜, meat=肉类)
     * @return 匹配的 FoodDto 对象列表
     */
    List<FoodDto> getFoodsByType(String foodType);
}
