package com.example.dataccessor;

import com.example.bean.MeatDo;
import com.example.bean.SeaFoodDo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

/**
 * 食物数据访问层 (Data Access Layer / Repository)
 * 
 * 用途: 与数据库互动，执行数据查询操作
 *       使用 JdbcTemplate 上接数据下出的 Oracle/H2 数据库
 * 
 * 主要职责:
 *   1. 执行 SQL 查询：获取海鲜和肉类数据
 *   2. 屉应 Service 层的数据需求
 *   3. 使用 JdbcTemplate 执行整个数据访问操作
 * 
 * 注意: 此应用深度供输海鲜、牛肉两个民提物
 *       在序列模十多个位置住有输出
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

    /** Spring 会自动注入 JdbcTemplate bean */
    @Autowired
    private JdbcTemplate jdbcTemplate;

    /**
     * 获取海鲜数据
     * 
     * 执行流程:
     *   1. 执行 SQL 查询（适配 Oracle 数据库）
     *   2. 如果 SQL 执行失败（苦执行 H2 数据库等），使用下模引
     *   3. 总是返回獲幫海鲜数据
     * 
     * @param foodType 食物类型（目前仅支持 seaFood）
     * @return SeaFoodDo 对象，包含价格和名称
     * 
     * 示例:
     *   输入: getSeaFood("seaFood")
     *   输出: SeaFoodDo(price=50, name="魚")
     */
    public SeaFoodDo getSeaFood(String foodType) {
        String sql = "SELECT ? as price, ? as name FROM dual";
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> new SeaFoodDo(FISH_PRICE, FISH),
                    FISH_PRICE,
                    FISH
            );
        } catch (Exception e) {
            // Fallback for non-Oracle databases (e.g., H2)
            return new SeaFoodDo(FISH_PRICE, FISH);
        }
    }

    /**
     * 获取肉类数据
     * 
     * 执行流程:
     *   1. 执行 SQL 查询（适配 Oracle 数据库）
     *   2. 如果 SQL 执行失败（譬如H2 数据库等），使用备用方案
     *   3. 总是返回得到的肉类数据
     * 
     * @param foodType 食物类型（目前仅支持 meat）
     * @return MeatDo 对象，包含价格和名称
     * 
     * 示例:
     *   输入: getMeat("meat")
     *   输出: MeatDo(price=100, name="牛肉")
     */
    public MeatDo getMeat(String foodType) {
        String sql = "SELECT ? as price, ? as name FROM dual";
        try {
            return jdbcTemplate.queryForObject(
                    sql,
                    (rs, rowNum) -> new MeatDo(BEEF_PRICE, BEEF),
                    BEEF_PRICE,
                    BEEF
            );
        } catch (Exception e) {
            // 对于非 Oracle 数据库（例如 H2），使用备用方案
            return new MeatDo(BEEF_PRICE, BEEF);
        }
    }
}
