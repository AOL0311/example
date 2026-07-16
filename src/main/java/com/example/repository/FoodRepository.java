package com.example.repository;

import com.example.entity.Food;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * 食物仓库接口 (Food Repository)
 * 
 * 用途: 使用 Spring Data JPA 进行数据库操作
 *       替代原来的 JdbcTemplate，提供更简洁的 ORM 操作
 * 
 * 继承自 JpaRepository<Food, Integer>:
 *   - 第一个泛型参数 Food: 实体类
 *   - 第二个泛型参数 Integer: 主键类型
 * 
 * 继承后自动获得的方法:
 *   - save(Food entity): 保存或更新
 *   - findById(Integer id): 根据 ID 查询
 *   - findAll(): 查询所有
 *   - delete(Food entity): 删除
 *   - count(): 计数
 *   - exists(Integer id): 检查存在
 * 
 * 自定义方法:
 *   - findByFoodType(String foodType): 按类型查询
 *   - findFirstByFoodType(String foodType): 查询第一条记录
 */
@Repository
public interface FoodRepository extends JpaRepository<Food, Integer> {
    
    /**
     * 根据食物类型查询所有食物
     * 
     * 执行流程:
     *   1. Spring Data JPA 自动生成 SQL 语句
     *   2. 执行 SELECT * FROM FOOD WHERE FOOD_TYPE = ?
     *   3. 返回匹配的食物列表
     * 
     * @param foodType 食物类型 (seaFood 或 meat)
     * @return 食物列表，如果没有匹配则返回空列表
     * 
     * 示例:
     *   List<Food> seafoods = foodRepository.findByFoodType("seaFood");
     *   // 返回所有海鲜类型的食物
     */
    List<Food> findByFoodType(String foodType);
    
    /**
     * 根据食物类型查询第一条食物记录
     * 
     * 用途: 当只需要一个食物样本时使用此方法
     *       例如获取"海鲜类"的第一个代表食物
     * 
     * 执行流程:
     *   1. 执行 SELECT * FROM FOOD WHERE FOOD_TYPE = ? LIMIT 1
     *   2. 返回 Optional<Food> 对象（可能为空）
     * 
     * @param foodType 食物类型
     * @return Optional<Food> 包含查询结果，如果没有则为空
     * 
     * 示例:
     *   Optional<Food> seaFood = foodRepository.findFirstByFoodType("seaFood");
     *   if (seaFood.isPresent()) {
     *       Food food = seaFood.get();
     *       System.out.println("食物名称: " + food.getName());
     *   }
     */
    Optional<Food> findFirstByFoodType(String foodType);
    
    /**
     * 使用 @Query 自定义 JPQL 查询食物
     * 
     * JPQL 是 JPA 查询语言，类似 SQL 但基于实体而不是表
     * 
     * 执行流程:
     *   1. 解析 @Query 注解中的 JPQL 语句
     *   2. f 是 Food 实体的别名
     *   3. :type 是参数占位符，由 @Param 提供
     *   4. 执行查询返回结果
     * 
     * @param foodType 食物类型参数
     * @return 匹配的食物列表
     * 
     * 示例:
     *   List<Food> foods = foodRepository.searchByType("meat");
     */
    @Query("SELECT f FROM Food f WHERE f.foodType = :type")
    List<Food> searchByType(@Param("type") String foodType);
}
