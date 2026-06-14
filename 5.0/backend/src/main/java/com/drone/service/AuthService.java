// 声明当前接口所在的包名
package com.drone.service;

// 导入登录请求 DTO
import com.drone.dto.LoginDTO;

// 导入 Map，用于返回登录后的令牌等信息
import java.util.Map;

// 认证相关业务接口：登录、登出
public interface AuthService {

    // 使用用户名密码登录，成功返回包含 token 等信息的 Map
    Map<String, Object> login(LoginDTO loginDTO);

    // 注销当前会话，清除 Shiro 登录状态
    void logout();
}
