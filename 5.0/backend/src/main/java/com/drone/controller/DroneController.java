// 控制器包：接收 HTTP 请求并返回 JSON
package com.drone.controller;

// 分页结果封装类
import com.drone.common.PageResult;
// 统一 API 响应封装类
import com.drone.common.Result;
// AI 生成属性请求 DTO
import com.drone.dto.AiGenerateRequest;
// 无人机查询条件 DTO
import com.drone.dto.DroneQueryDTO;
// 无人机实体
import com.drone.entity.DroneInfo;
// 无人机业务服务接口
import com.drone.service.DroneService;
// 开启方法级别校验（如 @Valid）
import org.springframework.validation.annotation.Validated;
// Spring Web 注解：REST 映射、路径变量、请求体等
import org.springframework.web.bind.annotation.*;

// 依赖注入
import javax.annotation.Resource;
// JSR-303 校验注解，校验请求体字段
import javax.validation.Valid;

// @RestController = @Controller + @ResponseBody，返回值自动转 JSON
@RestController
// 该类下所有接口路径前缀为 /drones（完整路径还需加 context-path /api）
@RequestMapping("/drones")
// 启用校验支持
@Validated
public class DroneController {

    // 注入无人机业务服务
    @Resource
    private DroneService droneService;

    // GET /api/drones — 分页查询列表
    @GetMapping
    public Result<PageResult<DroneInfo>> page(DroneQueryDTO query) {
        // 调用服务层分页查询，并用 Result.ok 包装成功响应
        return Result.ok(droneService.page(query));
    }

    // GET /api/drones/{id} — 根据 ID 查询详情
    @GetMapping("/{id}")
    public Result<DroneInfo> get(@PathVariable Long id) {
        // 从 URL 路径中取出 id 并查询
        return Result.ok(droneService.getById(id));
    }

    // POST /api/drones — 新增无人机
    @PostMapping
    public Result<DroneInfo> create(@Valid @RequestBody DroneInfo drone) {
        // @RequestBody 将 JSON 转为 DroneInfo；@Valid 触发字段校验
        return Result.ok(droneService.create(drone));
    }

    // PUT /api/drones/{id} — 更新无人机
    @PutMapping("/{id}")
    public Result<DroneInfo> update(@PathVariable Long id, @Valid @RequestBody DroneInfo drone) {
        // 将路径中的 id 设置到实体，确保更新正确记录
        drone.setId(id);
        return Result.ok(droneService.update(drone));
    }

    // DELETE /api/drones/{id} — 删除无人机
    @DeleteMapping("/{id}")
    public Result<Void> delete(@PathVariable Long id) {
        // 执行删除（无返回数据）
        droneService.delete(id);
        return Result.ok();
    }

    // POST /api/drones/ai-generate — AI 生成属性（不保存，仅返回生成结果）
    @PostMapping("/ai-generate")
    public Result<DroneInfo> aiGenerate(@Valid @RequestBody AiGenerateRequest request) {
        return Result.ok(droneService.generateAttributes(request));
    }
}
