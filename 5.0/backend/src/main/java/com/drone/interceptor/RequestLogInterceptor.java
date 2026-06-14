// 拦截器包：存放各类 Web 拦截器
package com.drone.interceptor;

// SLF4J 日志接口
import org.slf4j.Logger;
// 日志工厂，用于创建 Logger 实例
import org.slf4j.LoggerFactory;
// 标记为 Spring 组件
import org.springframework.stereotype.Component;
// Spring MVC 处理器拦截器接口
import org.springframework.web.servlet.HandlerInterceptor;

// Servlet 请求对象
import javax.servlet.http.HttpServletRequest;
// Servlet 响应对象
import javax.servlet.http.HttpServletResponse;
// 枚举集合，用于遍历请求参数名
import java.util.Enumeration;

/**
 * 请求日志拦截器：在请求进入控制器前后打印日志，便于调试和监控。
 */
// 注册为 Spring Bean，供 WebMvcConfig 注入使用
@Component
// 实现 HandlerInterceptor 接口
public class RequestLogInterceptor implements HandlerInterceptor {

    // 本类的日志记录器，日志名称为类全名
    private static final Logger log = LoggerFactory.getLogger(RequestLogInterceptor.class);

    // 在控制器方法执行之前调用
    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // 用于拼接 URL 查询参数字符串
        StringBuilder params = new StringBuilder();
        // 获取所有请求参数的名称枚举
        Enumeration<String> names = request.getParameterNames();
        // 遍历每一个参数名
        while (names.hasMoreElements()) {
            // 当前参数名
            String name = names.nextElement();
            // 拼接 name=value 形式
            params.append(name).append("=").append(request.getParameter(name));
            // 若后面还有参数，用 & 连接
            if (names.hasMoreElements()) {
                params.append("&");
            }
        }
        // 打印请求日志：方法、URI、客户端 IP、参数
        log.info("[Request] {} {} | IP: {} | Params: {}",
                request.getMethod(),           // GET/POST 等
                request.getRequestURI(),       // 请求路径
                request.getRemoteAddr(),       // 客户端 IP
                params.length() > 0 ? params : "(none)"); // 无参数时显示 (none)
        // 返回 true 表示继续执行后续拦截器和控制器
        return true;
    }

    // 在整个请求处理完成后调用（包括视图渲染完毕）
    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response,
                                Object handler, Exception ex) {
        // 打印响应日志：方法、URI、HTTP 状态码
        log.info("[Response] {} {} | Status: {}",
                request.getMethod(),
                request.getRequestURI(),
                response.getStatus());
    }
}
