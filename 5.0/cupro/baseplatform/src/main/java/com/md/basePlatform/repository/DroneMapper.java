package com.md.basePlatform.repository;

import com.md.basePlatform.domain.Drone;
import org.apache.ibatis.annotations.Mapper;
import java.util.List;
import java.util.Map;

@Mapper
public interface DroneMapper {
    // 插入无人机信息
    int insert(Drone drone);

    // 更新无人机信息
    int update(Drone drone);

    // 删除无人机信息
    int delete(Long id);

    // 根据ID查询无人机信息
    Drone selectById(Long id);

    // 查询所有无人机信息
    List<Drone> selectAll();

    // 根据条件查询无人机信息
    List<Drone> selectByCondition(Map<String, Object> condition);
}
