// 声明当前类所在的包名
package com.drone.dto;

// 导入 Lombok @Data
import lombok.Data;

// 自动生成访问器
@Data
// 无人机列表分页查询条件 DTO
public class DroneQueryDTO {

    // 关键字：匹配名称、序列号等（服务层会包装为 LIKE）
    private String keyword;
    // 状态筛选：如 ACTIVE、MAINTENANCE
    private String status;
    // 当前页码，默认第 1 页
    private Integer pageNum = 1;
    // 每页条数，默认 10 条
    private Integer pageSize = 10;
}
