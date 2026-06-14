// 声明当前类所在的包名
package com.drone.dto;

// 导入 Lombok @Data：自动生成 getter/setter/toString 等
import lombok.Data;

// 导入 @NotBlank 非空校验注解
import javax.validation.constraints.NotBlank;

// Lombok 生成访问器方法
@Data
// AI 生成无人机属性时的请求体 DTO
public class AiGenerateRequest {

    // 无人机名称，必填
    @NotBlank(message = "无人机名称不能为空")
    // 名称字段，供规则引擎或外部 AI 使用
    private String name;

    // 字段说明：可选用途描述，影响 tier 与备注
    /** 可选：用途描述，用于 AI 生成更贴合的属性 */
    // 用途描述，可为 null
    private String purpose;
}
