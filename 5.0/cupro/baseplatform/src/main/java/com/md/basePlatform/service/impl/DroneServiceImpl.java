package com.md.basePlatform.service.impl;

import com.md.basePlatform.domain.Drone;
import com.md.basePlatform.repository.DroneMapper;
import com.md.basePlatform.service.DroneService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;

@Service
public class DroneServiceImpl implements DroneService {

    @Autowired
    private DroneMapper droneMapper;

    @Override
    public int addDrone(Drone drone) {
        // 生成AI属性
        String aiAttributes = generateAiAttributes(drone);
        drone.setAiAttributes(aiAttributes);
        return droneMapper.insert(drone);
    }

    @Override
    public int updateDrone(Drone drone) {
        // 重新生成AI属性
        String aiAttributes = generateAiAttributes(drone);
        drone.setAiAttributes(aiAttributes);
        return droneMapper.update(drone);
    }

    @Override
    public int deleteDrone(Long id) {
        return droneMapper.delete(id);
    }

    @Override
    public Drone getDroneById(Long id) {
        return droneMapper.selectById(id);
    }

    @Override
    public List<Drone> getAllDrones() {
        return droneMapper.selectAll();
    }

    @Override
    public List<Drone> getDronesByCondition(Map<String, Object> condition) {
        return droneMapper.selectByCondition(condition);
    }

    @Override
    public String generateAiAttributes(Drone drone) {
        // 模拟AI生成属性
        Random random = new Random();
        
        // 根据无人机参数生成合理的AI属性
        int batteryLife = drone.getFlightTime() - random.nextInt(5) + 2;
        int range = (drone.getMaxSpeed() / 10) + random.nextInt(5) + 3;
        String cameraQuality;
        String stability;

        // 根据重量和有效载荷判断相机质量
        if (drone.getWeight() > 1.0) {
            cameraQuality = "8K";
        } else if (drone.getWeight() > 0.7) {
            cameraQuality = "4K";
        } else {
            cameraQuality = "2.7K";
        }

        // 根据最大速度判断稳定性
        if (drone.getMaxSpeed() > 60) {
            stability = "优秀";
        } else if (drone.getMaxSpeed() > 40) {
            stability = "良好";
        } else {
            stability = "一般";
        }

        // 生成JSON格式的AI属性
        return String.format("{\"battery_life\": %d, \"range\": %d, \"camera_quality\": \"%s\", \"stability\": \"%s\"}",
                batteryLife, range, cameraQuality, stability);
    }
}
