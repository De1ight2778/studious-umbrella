// 声明当前类所在的包名
package com.drone.config;

// 导入自定义的 Shiro 认证域实现
import com.drone.shiro.UserRealm;
// 导入 Shiro 哈希凭证匹配器，用于校验密码
import org.apache.shiro.authc.credential.HashedCredentialsMatcher;
// 导入 Shiro 安全管理器接口
import org.apache.shiro.mgt.SecurityManager;
// 导入 Shiro 与 Spring 集成的授权注解切面顾问
import org.apache.shiro.spring.security.interceptor.AuthorizationAttributeSourceAdvisor;
// 导入 Shiro Web 过滤器工厂 Bean
import org.apache.shiro.spring.web.ShiroFilterFactoryBean;
// 导入 Web 环境默认安全管理器实现
import org.apache.shiro.web.mgt.DefaultWebSecurityManager;
// 导入 Web 会话管理器
import org.apache.shiro.web.session.mgt.DefaultWebSessionManager;
// 导入 Spring @Bean
import org.springframework.context.annotation.Bean;
// 导入 Spring @Configuration
import org.springframework.context.annotation.Configuration;

// 导入有序 Map，保证过滤器链顺序
import java.util.LinkedHashMap;
// 导入 Map 接口
import java.util.Map;

// 标记为 Spring 配置类
@Configuration
// Apache Shiro 安全框架相关 Bean 配置
public class ShiroConfig {

    // 注册自定义 Realm，并配置密码哈希匹配规则
    @Bean
    // 创建并返回 UserRealm Bean
    public UserRealm userRealm() {
        // 实例化用户认证域
        UserRealm realm = new UserRealm();
        // 创建哈希凭证匹配器
        HashedCredentialsMatcher matcher = new HashedCredentialsMatcher();
        // 指定哈希算法为 SHA-256，与注册/存储时一致
        matcher.setHashAlgorithmName("SHA-256");
        // 哈希迭代次数 1024 次
        matcher.setHashIterations(1024);
        // 存储的哈希以十六进制字符串形式保存
        matcher.setStoredCredentialsHexEncoded(true);
        // 将匹配器设置到 Realm，登录时自动比对密码
        realm.setCredentialsMatcher(matcher);
        // 返回配置完成的 Realm
        return realm;
    }

    // 注册 Web 会话管理器 Bean
    @Bean
    // 配置全局会话超时等参数
    public DefaultWebSessionManager sessionManager() {
        // 创建默认 Web 会话管理器
        DefaultWebSessionManager sessionManager = new DefaultWebSessionManager();
        // 设置全局会话超时时间为 3600000 毫秒（1 小时）
        sessionManager.setGlobalSessionTimeout(3600000L);
        // 返回会话管理器
        return sessionManager;
    }

    // 注册 Shiro 核心安全管理器
    @Bean
    // 注入 Realm 与会话管理器组装 SecurityManager
    public SecurityManager securityManager(UserRealm userRealm, DefaultWebSessionManager sessionManager) {
        // 创建 Web 版安全管理器
        DefaultWebSecurityManager securityManager = new DefaultWebSecurityManager();
        // 设置认证/授权域
        securityManager.setRealm(userRealm);
        // 设置会话管理器
        securityManager.setSessionManager(sessionManager);
        // 返回安全管理器供过滤器使用
        return securityManager;
    }

    // 注册 Shiro 过滤器链工厂
    @Bean
    // 定义哪些 URL 匿名访问、哪些需要登录
    public ShiroFilterFactoryBean shiroFilterFactoryBean(SecurityManager securityManager) {
        // 创建过滤器工厂 Bean
        ShiroFilterFactoryBean factoryBean = new ShiroFilterFactoryBean();
        // 绑定安全管理器
        factoryBean.setSecurityManager(securityManager);
        // 未认证时重定向/处理的登录 URL（本项目中为未授权提示接口）
        factoryBean.setLoginUrl("/auth/unauthorized");

        // 使用 LinkedHashMap 保持过滤器定义顺序
        Map<String, String> filterChain = new LinkedHashMap<>();
        // 登录接口允许匿名访问
        filterChain.put("/auth/login", "anon");
        // 未授权提示接口允许匿名访问
        filterChain.put("/auth/unauthorized", "anon");
        // 健康检查接口允许匿名访问
        filterChain.put("/health", "anon");
        // 其余所有路径需要认证（已登录）
        filterChain.put("/**", "authc");

        // 将过滤器链映射设置到工厂 Bean
        factoryBean.setFilterChainDefinitionMap(filterChain);
        // 返回工厂 Bean，Spring 会注册为 Servlet 过滤器
        return factoryBean;
    }

    // 注册 Shiro 授权注解支持（如 @RequiresRoles）
    @Bean
    // 使 @RequiresPermissions 等注解在 Spring MVC 中生效
    public AuthorizationAttributeSourceAdvisor authorizationAttributeSourceAdvisor(SecurityManager securityManager) {
        // 创建授权属性源顾问
        AuthorizationAttributeSourceAdvisor advisor = new AuthorizationAttributeSourceAdvisor();
        // 绑定安全管理器
        advisor.setSecurityManager(securityManager);
        // 返回顾问 Bean
        return advisor;
    }
}
