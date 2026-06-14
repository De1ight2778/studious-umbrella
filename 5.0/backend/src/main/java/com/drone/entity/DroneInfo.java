// 声明当前类所在的包名
package com.drone.entity;

// 导入 Lombok @Data
import lombok.Data;

// 导入 Bean 校验注解
import javax.validation.constraints.NotBlank;
// 导入字符串长度校验
import javax.validation.constraints.Size;
// 导入高精度小数
import java.math.BigDecimal;
// 导入日期
import java.util.Date;

// 自动生成 getter/setter 等
@Data
// 无人机信息表实体，对应 drone_info 表
public class DroneInfo {

    // 主键
    private Long id;

    // 名称必填
    @NotBlank(message = "无人机名称不能为空")
    // 名称最长 128 字符
    @Size(max = 128, message = "名称长度不能超过128")
    // 无人机名称
    private String name;

    // 序列号必填
    @NotBlank(message = "序列号不能为空")
    // 序列号最长 64 字符
    @Size(max = 64, message = "序列号长度不能超过64")
    // 设备序列号，业务上唯一
    private String serialNumber;

    // 型号，如 M300-RTK
    private String model;
    // 制造商
    private String manufacturer;
    // 最大飞行时间（分钟）
    private Integer maxFlightTime;
    // 最大航程（公里）
    private BigDecimal maxRangeKm;
    // 最大飞行高度（米）
    private Integer maxAltitudeM;
    // 整机重量（千克）
    private BigDecimal weightKg;
    // 相机/云台规格描述
    private String cameraSpec;
    // 电池类型描述
    private String batteryType;
    // 业务状态：ACTIVE、MAINTENANCE 等
    private String status;
    // 是否由 AI 生成：1 是，0 否
    private Integer aiGenerated;
    // 备注说明
    private String remark;
    // 记录创建时间
    private Date createTime;
    // 记录最后更新时间
    private Date updateTime;
}
