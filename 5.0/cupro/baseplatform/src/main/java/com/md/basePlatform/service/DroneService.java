package com.md.basePlatform.service;

import com.md.basePlatform.domain.Drone;
import java.util.List;
import java.util.Map;

public interface DroneService {
    // 新增无人机信息
    int addDrone(Drone drone);

    // 更新无人机信息
    int updateDrone(Drone drone);

    // 删除无人机信息
    int deleteDrone(Long id);

    // 根据ID查询无人机信息
    Drone getDroneById(Long id);

    // 查询所有无人机信息
    List<Drone> getAllDrones();

    // 根据条件查询无人机信息
    List<Drone> getDronesByCondition(Map<String, Object> condition);

    // 生成AI属性
    String generateAiAttributes(Drone drone);
}
