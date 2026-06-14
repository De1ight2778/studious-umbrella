// 声明当前类所在的包名，属于配置（config）模块
package com.drone.config;

// 导入自定义的请求日志拦截器
import com.drone.interceptor.RequestLogInterceptor;
// 导入 Spring 的 @Configuration 注解，标记这是一个配置类
import org.springframework.context.annotation.Configuration;
// 导入跨域（CORS）配置相关的注册器
import org.springframework.web.servlet.config.annotation.CorsRegistry;
// 导入拦截器注册器
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
// 导入 Spring MVC 扩展配置接口
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

// 导入 JSR-250 的依赖注入注解（按名称注入 Bean）
import javax.annotation.Resource;

// @Configuration：Spring 启动时会加载此类中的 Bean 和配置
@Configuration
// 实现 WebMvcConfigurer，可自定义 Spring MVC 的拦截器、跨域等
public class WebMvcConfig implements WebMvcConfigurer {

    // @Resource：自动注入容器中名为 requestLogInterceptor 的 Bean
    @Resource
    // 请求日志拦截器实例，用于记录每次 HTTP 请求信息
    private RequestLogInterceptor requestLogInterceptor;

    // @Override：重写父接口方法，注册拦截器
    @Override
    // 向 Spring MVC 注册自定义拦截器
    public void addInterceptors(InterceptorRegistry registry) {
        // 将日志拦截器加入拦截链，/** 表示匹配所有路径
        registry.addInterceptor(requestLogInterceptor).addPathPatterns("/**");
    }

    // @Override：配置跨域访问规则（前后端分离时前端需跨域调用 API）
    @Override
    public void addCorsMappings(CorsRegistry registry) {
        // 对所有 API 路径启用 CORS
        registry.addMapping("/**")
                // 允许来自 Vue 开发服务器的前端地址
                .allowedOrigins("http://localhost:5173", "http://127.0.0.1:5173")
                // 允许的 HTTP 方法
                .allowedMethods("GET", "POST", "PUT", "DELETE", "OPTIONS")
                // 允许所有请求头（如 Content-Type、Cookie）
                .allowedHeaders("*")
                // 允许携带 Cookie（Shiro 会话依赖 Cookie）
                .allowCredentials(true)
                // 预检请求（OPTIONS）的缓存时间（秒），减少重复预检
                .maxAge(3600);
    }
}
