// 声明当前接口所在的包名
package com.drone.service;

// 导入分页结果封装类
import com.drone.common.PageResult;
// 导入 AI 生成请求 DTO
import com.drone.dto.AiGenerateRequest;
// 导入列表查询条件 DTO
import com.drone.dto.DroneQueryDTO;
// 导入无人机实体
import com.drone.entity.DroneInfo;

// 无人机 CRUD 及 AI 属性生成业务接口
public interface DroneService {

    // 按主键查询单条，不存在时由实现类抛异常
    DroneInfo getById(Long id);

    // 分页条件查询，返回总数与当前页列表
    PageResult<DroneInfo> page(DroneQueryDTO query);

    // 新增无人机记录
    DroneInfo create(DroneInfo drone);

    // 按 ID 更新无人机记录
    DroneInfo update(DroneInfo drone);

    // 按 ID 删除无人机记录
    void delete(Long id);

    // 方法说明：调用 AI 服务根据名称/用途自动生成属性（不直接写库）
    /** AI 根据名称/用途自动生成无人机属性 */
    DroneInfo generateAttributes(AiGenerateRequest request);
}
