// 认证相关控制器
package com.drone.controller;

// 统一响应封装
import com.drone.common.Result;
// 登录请求 DTO（用户名、密码）
import com.drone.dto.LoginDTO;
// 认证业务服务
import com.drone.service.AuthService;
// Web 注解
import org.springframework.web.bind.annotation.*;

// 依赖注入
import javax.annotation.Resource;
// 请求体参数校验
import javax.validation.Valid;
// Map 用于返回登录后的 token 等信息
import java.util.Map;

// REST 控制器，返回 JSON
@RestController
// 路径前缀 /auth
@RequestMapping("/auth")
public class AuthController {

    // 注入认证服务
    @Resource
    private AuthService authService;

    // POST /api/auth/login — 用户登录（Shiro 建立会话）
    @PostMapping("/login")
    public Result<Map<String, Object>> login(@Valid @RequestBody LoginDTO loginDTO) {
        // 登录成功返回用户名、sessionId 等
        return Result.ok(authService.login(loginDTO));
    }

    // POST /api/auth/logout — 退出登录，销毁会话
    @PostMapping("/logout")
    public Result<Void> logout() {
        authService.logout();
        return Result.ok();
    }

    // GET /api/auth/unauthorized — 未登录时 Shiro 可能跳转此地址
    @GetMapping("/unauthorized")
    public Result<Void> unauthorized() {
        // 返回 401 业务码和提示信息
        return Result.fail(401, "未登录或会话已过期");
    }
}
