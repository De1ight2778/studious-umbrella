// 声明当前类所在的包名
package com.drone.controller;

// 导入统一响应结果类
import com.drone.common.Result;
// 导入 @Value 配置注入
import org.springframework.beans.factory.annotation.Value;
// 导入 GET 请求映射注解
import org.springframework.web.bind.annotation.GetMapping;
// 导入 REST 控制器注解（等价于 @Controller + @ResponseBody）
import org.springframework.web.bind.annotation.RestController;

// 导入 HashMap 实现类
import java.util.HashMap;
// 导入 Map 接口
import java.util.Map;

// 标记为 REST 控制器，返回值直接序列化为 JSON
@RestController
// 健康检查与运行环境信息接口
public class HealthController {

    // 注入当前激活的 Spring Profile（如 dev、prod），未配置则为空
    @Value("${spring.profiles.active:}")
    // 保存 profile 名称的字段
    private String activeProfile;

    // 映射 GET /health 路径
    @GetMapping("/health")
    // 返回服务状态与 profile 信息
    public Result<Map<String, Object>> health() {
        // 构造响应数据 Map
        Map<String, Object> data = new HashMap<>();
        // 设置运行状态为 UP（表示服务可用）
        data.put("status", "UP");
        // 写入当前激活的配置环境名
        data.put("profile", activeProfile);
        // 使用 Result.ok 包装为成功响应
        return Result.ok(data);
    }
}
