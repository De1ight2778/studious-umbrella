// 声明当前接口所在的包名
package com.drone.service;

// 导入 AI 生成请求 DTO
import com.drone.dto.AiGenerateRequest;
// 导入无人机实体
import com.drone.entity.DroneInfo;

// AI 根据名称/用途生成无人机属性的业务接口
public interface AiAttributeService {

    // 根据请求中的名称与用途生成一条未持久化的 DroneInfo
    DroneInfo generate(AiGenerateRequest request);
}
