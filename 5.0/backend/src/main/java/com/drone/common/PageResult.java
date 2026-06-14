// 声明当前类所在的包名
package com.drone.common;

// 导入 Lombok 全参构造
import lombok.AllArgsConstructor;
// 导入 Lombok @Data
import lombok.Data;
// 导入 Lombok 无参构造
import lombok.NoArgsConstructor;

// 导入 List
import java.util.List;

// 生成 getter/setter 等
@Data
// 生成无参构造函数
@NoArgsConstructor
// 生成全字段构造函数
@AllArgsConstructor
// 泛型分页结果封装：总条数 + 当前页数据列表
public class PageResult<T> {

    // 符合条件的记录总数
    private long total;
    // 当前页的数据列表
    private List<T> list;
}
