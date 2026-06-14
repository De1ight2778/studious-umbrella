// 声明当前类所在的包名
package com.drone.exception;

// 导入统一 API 响应封装类
import com.drone.common.Result;
// 导入 Shiro 认证异常基类
import org.apache.shiro.authc.AuthenticationException;
// 导入 SLF4J 日志接口
import org.slf4j.Logger;
// 导入 SLF4J 日志工厂
import org.slf4j.LoggerFactory;
// 导入 Spring 数据绑定异常（如表单绑定失败）
import org.springframework.validation.BindException;
// 导入 @Valid 校验失败时抛出的异常
import org.springframework.web.bind.MethodArgumentNotValidException;
// 导入按异常类型处理的全局处理器注解
import org.springframework.web.bind.annotation.ExceptionHandler;
// 导入组合注解：同时包含 @ControllerAdvice 与 @ResponseBody
import org.springframework.web.bind.annotation.RestControllerAdvice;

// 全局异常处理：将各类异常转为统一的 Result JSON 响应
@RestControllerAdvice
// 定义全局异常处理器类
public class GlobalExceptionHandler {

    // 声明本类专用的静态日志记录器
    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    // 处理 @Valid 校验失败（通常来自 @RequestBody）
    @ExceptionHandler(MethodArgumentNotValidException.class)
    // 返回 400 业务码及字段错误提示
    public Result<Void> handleValid(MethodArgumentNotValidException e) {
        // 取第一个字段错误的默认消息，若无则使用通用文案
        String msg = e.getBindingResult().getFieldError() != null
                ? e.getBindingResult().getFieldError().getDefaultMessage()
                : "参数校验失败";
        // 封装失败响应
        return Result.fail(400, msg);
    }

    // 处理普通绑定异常（如 GET 参数绑定）
    @ExceptionHandler(BindException.class)
    // 返回 400 及绑定错误信息
    public Result<Void> handleBind(BindException e) {
        // 取第一个字段错误消息
        String msg = e.getFieldError() != null ? e.getFieldError().getDefaultMessage() : "参数绑定失败";
        // 返回失败结果
        return Result.fail(400, msg);
    }

    // 处理业务中主动抛出的非法参数异常
    @ExceptionHandler(IllegalArgumentException.class)
    // 将异常消息原样返回给客户端（HTTP 体仍为 JSON）
    public Result<Void> handleIllegal(IllegalArgumentException e) {
        return Result.fail(400, e.getMessage());
    }

    // 处理 Shiro 登录认证失败
    @ExceptionHandler(AuthenticationException.class)
    // 统一返回 401，不暴露具体原因
    public Result<Void> handleAuth(AuthenticationException e) {
        return Result.fail(401, "用户名或密码错误");
    }

    // 兜底处理所有未单独声明的异常
    @ExceptionHandler(Exception.class)
    // 记录错误日志并返回友好提示
    public Result<Void> handleOther(Exception e) {
        // 打印完整堆栈便于排查
        log.error("系统异常", e);
        // 对客户端隐藏内部细节
        return Result.fail("系统繁忙，请稍后重试");
    }
}
