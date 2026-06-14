// 声明当前类所在的包名
package com.drone.dao.impl;

// 导入无人机 DAO 接口
import com.drone.dao.DroneDao;
// 导入无人机实体
import com.drone.entity.DroneInfo;
// 导入 MyBatis Mapper
import com.drone.mapper.DroneMapper;
// 导入 @Repository
import org.springframework.stereotype.Repository;

// 导入 @Resource
import javax.annotation.Resource;
// 导入 List
import java.util.List;

// 注册为持久层 Bean
@Repository
// 无人机 DAO 实现类
public class DroneDaoImpl implements DroneDao {

    // 注入 DroneMapper
    @Resource
    // MyBatis 映射接口
    private DroneMapper droneMapper;

    // 插入
    @Override
    // 调用 mapper.insert
    public int insert(DroneInfo drone) {
        return droneMapper.insert(drone);
    }

    // 更新
    @Override
    // 调用 mapper.updateById
    public int update(DroneInfo drone) {
        return droneMapper.updateById(drone);
    }

    // 删除
    @Override
    // 调用 mapper.deleteById
    public int deleteById(Long id) {
        return droneMapper.deleteById(id);
    }

    // 按 ID 查询
    @Override
    public DroneInfo findById(Long id) {
        return droneMapper.selectById(id);
    }

    // 按序列号查询
    @Override
    public DroneInfo findBySerialNumber(String serialNumber) {
        return droneMapper.selectBySerialNumber(serialNumber);
    }

    // 分页列表
    @Override
    public List<DroneInfo> findPage(String keyword, String status, int offset, int limit) {
        return droneMapper.selectPage(keyword, status, offset, limit);
    }

    // 计数
    @Override
    public long count(String keyword, String status) {
        return droneMapper.countPage(keyword, status);
    }
}
