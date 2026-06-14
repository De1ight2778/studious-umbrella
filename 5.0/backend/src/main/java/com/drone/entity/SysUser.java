// 声明当前类所在的包名
package com.drone.entity;

// 导入 Lombok @Data
import lombok.Data;

// 导入日期类型
import java.util.Date;

// 自动生成访问器
@Data
// 系统用户表实体，对应 sys_user 表
public class SysUser {

    // 主键 ID
    private Long id;
    // 登录用户名，唯一
    private String username;
    // 存储的密码哈希（十六进制），非明文
    private String password;
    // 密码加盐用的随机盐字符串
    private String salt;
    // 显示昵称
    private String nickname;
    // 账号状态：1 正常，0 禁用
    private Integer status;
    // 记录创建时间
    private Date createTime;
}
