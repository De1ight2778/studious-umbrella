// 配置包：存放 Spring 启动相关的配置与初始化逻辑
package com.drone.config;

// 用户数据访问接口
import com.drone.dao.SysUserDao;
// 系统用户实体类
import com.drone.entity.SysUser;
// Shiro 认证域，提供密码加密方法
import com.drone.shiro.UserRealm;
// Spring Boot 启动后执行一次的命令行回调接口
import org.springframework.boot.CommandLineRunner;
// 标记为 Spring 组件，会被自动扫描并注册为 Bean
import org.springframework.stereotype.Component;

// 依赖注入注解
import javax.annotation.Resource;
// 用于生成随机盐值
import java.util.UUID;

// @Component：注册为 Spring Bean
@Component
// 实现 CommandLineRunner，在应用启动完成后自动执行 run 方法
public class AdminUserInitializer implements CommandLineRunner {

    // 注入用户 DAO，用于查询和插入用户
    @Resource
    private SysUserDao sysUserDao;

    // 应用启动完成后执行
    @Override
    public void run(String... args) {
        // 若已存在 admin 用户，则不再重复创建
        if (sysUserDao.findByUsername("admin") != null) {
            // 直接返回，结束初始化
            return;
        }
        // 生成随机盐值，去掉 UUID 中的横线
        String salt = UUID.randomUUID().toString().replace("-", "");
        // 创建新用户对象
        SysUser admin = new SysUser();
        // 设置登录用户名
        admin.setUsername("admin");
        // 设置盐值（密码加密用）
        admin.setSalt(salt);
        // 使用 Shiro 的 SHA-256 算法加密默认密码 admin123
        admin.setPassword(UserRealm.encryptPassword("admin", "admin123", salt));
        // 设置显示昵称
        admin.setNickname("管理员");
        // 状态 1 表示账号正常可用
        admin.setStatus(1);
        // 将管理员写入数据库
        sysUserDao.insert(admin);
    }
}
