// 声明当前类所在的包名
package com.drone.service.impl;

// 导入登录 DTO
import com.drone.dto.LoginDTO;
// 导入认证服务接口
import com.drone.service.AuthService;
// 导入 Shiro 安全工具类，获取当前 Subject
import org.apache.shiro.SecurityUtils;
// 导入用户名密码令牌
import org.apache.shiro.authc.UsernamePasswordToken;
// 导入 Shiro 主体（代表当前用户会话）
import org.apache.shiro.subject.Subject;
// 导入 @Service，注册为业务 Bean
import org.springframework.stereotype.Service;

// 导入 HashMap
import java.util.HashMap;
// 导入 Map
import java.util.Map;

// 标记为 Spring 服务层组件
@Service
// 实现 AuthService 接口
public class AuthServiceImpl implements AuthService {

    // 实现登录逻辑
    @Override
    // 使用 Shiro 完成认证并返回会话 ID 作为 token
    public Map<String, Object> login(LoginDTO loginDTO) {
        // 获取当前线程绑定的 Shiro 主体
        Subject subject = SecurityUtils.getSubject();
        // 提交用户名密码进行登录（失败会抛 AuthenticationException）
        subject.login(new UsernamePasswordToken(loginDTO.getUsername(), loginDTO.getPassword()));
        // 构造返回给前端的 Map
        Map<String, Object> data = new HashMap<>();
        // 回显用户名
        data.put("username", loginDTO.getUsername());
        // 使用 Shiro 会话 ID 字符串作为简易 token（前端可放在 Header/Cookie）
        data.put("token", subject.getSession().getId().toString());
        // 返回登录结果
        return data;
    }

    // 实现登出逻辑
    @Override
    // 清除 Subject 中的认证信息并销毁会话
    public void logout() {
        SecurityUtils.getSubject().logout();
    }
}
