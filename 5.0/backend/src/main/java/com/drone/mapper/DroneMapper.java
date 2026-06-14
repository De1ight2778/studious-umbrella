// 声明当前接口所在的包名
package com.drone.mapper;

// 导入无人机实体
import com.drone.entity.DroneInfo;
// 导入 @Mapper
import org.apache.ibatis.annotations.Mapper;
// 导入 @Param
import org.apache.ibatis.annotations.Param;

// 导入 List
import java.util.List;

// MyBatis Mapper：无人机表 CRUD 与分页查询
@Mapper
// 无人机 SQL 映射接口
public interface DroneMapper {

    // 插入一条无人机
    int insert(DroneInfo drone);

    // 按主键全量或选择性更新（以 XML 为准）
    int updateById(DroneInfo drone);

    // 按主键删除
    int deleteById(@Param("id") Long id);

    // 按主键查询
    DroneInfo selectById(@Param("id") Long id);

    // 按序列号查询
    DroneInfo selectBySerialNumber(@Param("serialNumber") String serialNumber);

    // 分页查询列表
    List<DroneInfo> selectPage(@Param("keyword") String keyword,
                               @Param("status") String status,
                               @Param("offset") int offset,
                               @Param("limit") int limit);

    // 分页查询总条数
    long countPage(@Param("keyword") String keyword, @Param("status") String status);
}
