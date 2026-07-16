package com.example.dataccessor;

import com.example.bean.MeatDo;
import com.example.bean.SeaFoodDo;
import com.example.entity.Food;
import com.example.repository.FoodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

/**
 * 食物数据访问层 (Data Access Layer / Repository - JPA 版)
 * 
 * 用途: 与数据库互动，执行数据查询操作
 *       使用 Spring Data JPA 访问 Food 实体
 *       无需直接操作 JdbcTemplate，使用 ORM 方式查询
 * 
 * 主要职责:
 *   1. 注入 FoodRepository 执行数据库操作
 *   2. 将 Food JPA 实体转换为 DataAccessor DO（SeaFoodDo/MeatDo）
 *   3. 提供业务层需要的数据访问接口
 * 
 * 改进说明 (相比 JDBC 版本):
 *   1. 使用 ORM 而不是原生 SQL
 *   2. 自动处理类型转换和映射
 *   3. 更加面向对象的代码风格
 *   4. 代码更简洁，维护性更好
 */
@Repository
public class FoodDataAccessor {

    /** 海鲜民提物: 魚 */
    private static final String FISH = "魚";
    
    /** 肉类民提物: 牛肉 */
    private static final String BEEF = "牛肉";
    
    /** 海鲜价格: 50元 */
    private static final int FISH_PRICE = 50;
    
    /** 肉类价格: 100元 */
    private static final int BEEF_PRICE = 100;

    /** 注入 FoodRepository 执行 JPA 数据库操作 */
    @Autowired
    private FoodRepository foodRepository;

    /**
     * 获取海鲜数据
     * 
     * 执行流程:
     *   1. 调用 FoodRepository.findFirstByFoodType("seaFood") 查询数据库
     *   2. 将返回的 Food 实体转换为 SeaFoodDo 对象
     *   3. 如果查询结果为空，使用默认值创建 SeaFoodDo
     * 
     * @param foodType 食物类型（应为 "seaFood"）
     * @return SeaFoodDo 对象，包含价格和名称
     * 
     * 优化说明:
     *   使用 Optional 的 map() 方法，优雅地处理查询结果
     *   如果查询到数据，转换为 SeaFoodDo
     *   如果没有查询到，则使用 orElse() 返回默认值
     * 
     * 示例:
     *   输入: getSeaFood("seaFood")
     *   输出: SeaFoodDo(price=50, name="魚")
     */
    public SeaFoodDo getSeaFood(String foodType) {
        return foodRepository.findFirstByFoodType(foodType)
                .map(food -> new SeaFoodDo(food.getPrice(), food.getName()))
                .orElse(new SeaFoodDo(FISH_PRICE, FISH));
    }

    /**
     * 获取肉类数据
     * 
     * 执行流程:
     *   1. 调用 FoodRepository.findFirstByFoodType("meat") 查询数据库
     *   2. 将返回的 Food 实体转换为 MeatDo 对象
     *   3. 如果查询结果为空，使用默认值创建 MeatDo
     * 
     * @param foodType 食物类型（应为 "meat"）
     * @return MeatDo 对象，包含价格和名称
     * 
     * 优化说明:
     *   同 getSeaFood() 方法，使用函数式 API 进行查询和转换
     *   代码更简洁，逻辑更清晰
     * 
     * 示例:
     *   输入: getMeat("meat")
     *   输出: MeatDo(price=100, name="牛肉")
     */
    public MeatDo getMeat(String foodType) {
        return foodRepository.findFirstByFoodType(foodType)
                .map(food -> new MeatDo(food.getPrice(), food.getName()))
                .orElse(new MeatDo(BEEF_PRICE, BEEF));
    }
}

