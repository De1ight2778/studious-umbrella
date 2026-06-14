// 声明当前类所在的包名
package com.drone.dto;

// 导入 Lombok @Data
import lombok.Data;

// 导入校验注解
import javax.validation.constraints.NotBlank;

// 自动生成 getter/setter
@Data
// 登录接口请求体：用户名与密码
public class LoginDTO {

    // 用户名不能为空
    @NotBlank(message = "用户名不能为空")
    // 登录用户名
    private String username;

    // 密码不能为空
    @NotBlank(message = "密码不能为空")
    // 登录明文密码（传输层应使用 HTTPS）
    private String password;
}
