package com.example.controller;

import com.example.bean.FoodDto;
import com.example.bean.FoodInputBo;
import com.example.bean.FoodRelayDto;
import com.example.service.FoodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/**
 * 食物控制器 (REST API Controller)
 * 
 * 用途: 接收来自客户端的 HTTP 请求，处理输入数据，
 *       调用 Service 处理业务逻辑，改回 HTTP 响应
 * 
 * 路由前缀: /api/food
 * 
 * 主要责任:
 *   1. 接收客户端 HTTP POST/GET 请求
 *   2. 验证输入数据格式
 *   3. 调用 Service 处理业务
 *   4. 处理异常、改回正确的 HTTP 响应
 * 
 * @RestController 注解: 标记此类是 REST 控制器
 *                   会自动将输出转为 JSON 格式
 */
@RestController
@RequestMapping("/api/food")
public class FoodController {

    /** 注入 FoodService 帮助处理业务逻辑 */
    @Autowired
    private FoodService foodService;

    /**
     * 选择食物正帮路由（使用 POST 请求体）
     * 
     * HTTP 方法: POST
     * 路由: /api/food/choose
     * 请求体 Content-Type: application/json
     * 
     * 执行流程:
     *   1. 接收 JSON 输入，反序列化为 FoodDto
     *   2. 调用 FoodService.getFood() 处理
     *   3. 将输出值转换为 FoodRelayDto 改回给客户端
     *   4. 如遇异常，改回一个 400 错误
     * 
     * @param inputDto 食物数据传输对象，上诺请求体中加入
     * @return ResponseEntity 包装 FoodRelayDto
     * 
     * 请求示例:
     *   POST /api/food/choose
     *   Content-Type: application/json
     *   {"foodType": "seaFood"}
     * 
     * 响应示例 (成功):
     *   HTTP/1.1 200 OK
     *   Content-Type: application/json
     *   {"price": 50, "name": "魚"}
     * 
     * 响应示例 (失败):
     *   HTTP/1.1 400 Bad Request
     *   (empty body)
     */
    @PostMapping("/choose")
    public ResponseEntity<FoodRelayDto> chooseFood(@RequestBody FoodDto inputDto) {
        try {
            // 步骤 1: 输入批量所浦 FoodDto 转换为 FoodInputBo
            FoodInputBo inputBo = new FoodInputBo(inputDto.getFoodType());
            
            // 步骤 2: 调用 Service 处理业务
            var output = foodService.getFood(inputBo);
            
            // 步骤 3: 输出值转换为 FoodRelayDto
            FoodRelayDto result = new FoodRelayDto(output.getPrice(), output.getName());
            
            // 步骤 4: 改回 200 OK 响应
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            // 异常处理: 改回 400 Bad Request
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            // 其他异常: 改回 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 选择食物正帮路由（使用 GET 查询参数）
     * 
     * HTTP 方法: GET
     * 路由: /api/food/choose
     * 查询参数: foodType
     * 
     * 执行流程:
     *   1. 从 URL 查询参数中接收 foodType 值
     *   2. 调用 FoodService.getFood() 处理
     *   3. 将输出值转换为 FoodRelayDto 改回给客户端
     *   4. 如遇异常，改回一个 400 错误
     * 
     * @param foodType 食物类型，从 URL 查询参数接收
     * @return ResponseEntity 包装 FoodRelayDto
     * 
     * 请求示例:
     *   GET /api/food/choose?foodType=seaFood
     *   GET /api/food/choose?foodType=meat
     * 
     * 响应示例 (成功):
     *   HTTP/1.1 200 OK
     *   Content-Type: application/json
     *   {"price": 50, "name": "魚"}
     */
    @GetMapping("/choose")
    public ResponseEntity<FoodRelayDto> chooseFoodByParam(@RequestParam String foodType) {
        try {
            // 步骤 1: 会批量所浦查询参数转换为 FoodInputBo
            FoodInputBo inputBo = new FoodInputBo(foodType);
            
            // 步骤 2: 调用 Service 处理业务
            var output = foodService.getFood(inputBo);
            
            // 步骤 3: 输出值转换为 FoodRelayDto
            FoodRelayDto result = new FoodRelayDto(output.getPrice(), output.getName());
            
            // 步骤 4: 改回 200 OK 响应
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            // 异常处理: 改回 400 Bad Request
            return ResponseEntity.badRequest().build();
        } catch (Exception e) {
            // 其他异常: 改回 500 Internal Server Error
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    /**
     * 正常检查端点
     * 
     * HTTP 方法: GET
     * 路由: /api/food/health
     * 
     * 执行流程:
     *   1. 接收 GET 请求
     *   2. 改回一个成功信息
     * 
     * @return ResponseEntity 改回一个成功信息字符串
     * 
     * 请求示例:
     *   GET /api/food/health
     * 
     * 响应示例:
     *   HTTP/1.1 200 OK
     *   Content-Type: text/plain
     *   食物选择服务正常运行
     */
    @GetMapping("/health")
    public ResponseEntity<String> health() {
        return ResponseEntity.ok("食物选择服务正常运行");
    }
}
