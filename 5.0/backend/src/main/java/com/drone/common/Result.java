// 声明当前类所在的包名
package com.drone.common;

// 导入 Lombok @Data
import lombok.Data;

// 自动生成 getter/setter
@Data
// 统一 REST API 响应体：业务码、消息、数据
public class Result<T> {

    // HTTP/业务状态码，200 表示成功
    private int code;
    // 提示信息，成功时一般为 success
    private String message;
    // 实际载荷，泛型 T
    private T data;

    // 静态工厂：成功并携带数据
    public static <T> Result<T> ok(T data) {
        // 创建 Result 实例
        Result<T> r = new Result<>();
        // 设置成功码 200
        r.setCode(200);
        // 设置默认成功文案
        r.setMessage("success");
        // 设置业务数据
        r.setData(data);
        // 返回封装对象
        return r;
    }

    // 静态工厂：成功无数据
    public static <T> Result<T> ok() {
        // 委托 ok(null)
        return ok(null);
    }

    // 静态工厂：失败并指定码与消息
    public static <T> Result<T> fail(int code, String message) {
        Result<T> r = new Result<>();
        r.setCode(code);
        r.setMessage(message);
        // 失败时通常不设置 data
        return r;
    }

    // 静态工厂：失败默认 500 码
    public static <T> Result<T> fail(String message) {
        return fail(500, message);
    }
}
