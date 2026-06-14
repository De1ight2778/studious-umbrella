// 声明当前接口所在的包名
package com.drone.dao;

// 导入无人机实体
import com.drone.entity.DroneInfo;

// 导入列表类型
import java.util.List;

// 无人机数据访问接口
public interface DroneDao {

    // 插入一条无人机记录
    int insert(DroneInfo drone);

    // 按主键更新记录
    int update(DroneInfo drone);

    // 按主键删除记录
    int deleteById(Long id);

    // 按主键查询
    DroneInfo findById(Long id);

    // 按序列号查询（用于唯一性校验）
    DroneInfo findBySerialNumber(String serialNumber);

    // 分页查询：关键字模糊、状态精确、offset/limit
    List<DroneInfo> findPage(String keyword, String status, int offset, int limit);

    // 统计符合条件的总条数
    long count(String keyword, String status);
}
