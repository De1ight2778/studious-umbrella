// 声明当前类所在的包名
package com.drone.service.impl;

// 导入分页结果类
import com.drone.common.PageResult;
// 导入无人机 DAO
import com.drone.dao.DroneDao;
// 导入 AI 生成请求 DTO
import com.drone.dto.AiGenerateRequest;
// 导入分页查询 DTO
import com.drone.dto.DroneQueryDTO;
// 导入无人机实体
import com.drone.entity.DroneInfo;
// 导入 AI 属性服务接口
import com.drone.service.AiAttributeService;
// 导入无人机业务接口
import com.drone.service.DroneService;
// 导入 @Service
import org.springframework.stereotype.Service;
// 导入声明式事务注解
import org.springframework.transaction.annotation.Transactional;
// 导入字符串工具类
import org.springframework.util.StringUtils;

// 导入 @Resource
import javax.annotation.Resource;
// 导入日期类
import java.util.Date;
// 导入列表接口
import java.util.List;

// 注册为服务实现 Bean
@Service
// 实现 DroneService 接口
public class DroneServiceImpl implements DroneService {

    // 注入无人机 DAO
    @Resource
    // 数据访问层依赖
    private DroneDao droneDao;

    // 注入 AI 属性生成服务
    @Resource
    // 用于 generateAttributes 委托调用
    private AiAttributeService aiAttributeService;

    // 按 ID 查询单条
    @Override
    // 不存在时抛出 IllegalArgumentException
    public DroneInfo getById(Long id) {
        // 从数据库查询
        DroneInfo drone = droneDao.findById(id);
        // 判空
        if (drone == null) {
            throw new IllegalArgumentException("无人机不存在: " + id);
        }
        // 返回实体
        return drone;
    }

    // 分页查询
    @Override
    // 处理默认页码、页大小及关键字模糊匹配
    public PageResult<DroneInfo> page(DroneQueryDTO query) {
        // 将关键字转为 SQL LIKE 模式 %keyword%
        String keyword = wrapLike(query.getKeyword());
        // 页码缺省或小于 1 时使用第 1 页
        int pageNum = query.getPageNum() == null || query.getPageNum() < 1 ? 1 : query.getPageNum();
        // 每页条数缺省或小于 1 时使用 10 条
        int pageSize = query.getPageSize() == null || query.getPageSize() < 1 ? 10 : query.getPageSize();
        // 计算 SQL offset
        int offset = (pageNum - 1) * pageSize;
        // 查询符合条件的总记录数
        long total = droneDao.count(keyword, query.getStatus());
        // 查询当前页数据列表
        List<DroneInfo> list = droneDao.findPage(keyword, query.getStatus(), offset, pageSize);
        // 封装为 PageResult 返回
        return new PageResult<>(total, list);
    }

    // 新增无人机
    @Override
    // 开启事务，任意异常回滚
    @Transactional(rollbackFor = Exception.class)
    // 校验序列号唯一并设置默认值后插入
    public DroneInfo create(DroneInfo drone) {
        // 序列号已存在则拒绝创建
        if (droneDao.findBySerialNumber(drone.getSerialNumber()) != null) {
            throw new IllegalArgumentException("序列号已存在: " + drone.getSerialNumber());
        }
        // 当前时间用于创建/更新字段
        Date now = new Date();
        drone.setCreateTime(now);
        drone.setUpdateTime(now);
        // 未指定状态时默认为在用 ACTIVE
        if (!StringUtils.hasText(drone.getStatus())) {
            drone.setStatus("ACTIVE");
        }
        // 未指定 AI 标记时默认为 0（非 AI 生成）
        if (drone.getAiGenerated() == null) {
            drone.setAiGenerated(0);
        }
        // 执行插入（主键由数据库或 MyBatis 回填）
        droneDao.insert(drone);
        // 返回带 ID 的实体对象
        return drone;
    }

    // 更新无人机
    @Override
    // 事务保护更新过程
    @Transactional(rollbackFor = Exception.class)
    // 校验存在性与序列号冲突后更新
    public DroneInfo update(DroneInfo drone) {
        // 确保记录存在并获取原创建时间
        DroneInfo existing = getById(drone.getId());
        // 按序列号查找是否与其它记录冲突
        DroneInfo duplicate = droneDao.findBySerialNumber(drone.getSerialNumber());
        if (duplicate != null && !duplicate.getId().equals(drone.getId())) {
            throw new IllegalArgumentException("序列号已被其他记录使用");
        }
        // 保留原创建时间不被客户端覆盖
        drone.setCreateTime(existing.getCreateTime());
        // 更新时间为当前时刻
        drone.setUpdateTime(new Date());
        // 执行更新
        droneDao.update(drone);
        // 重新查询最新数据返回
        return droneDao.findById(drone.getId());
    }

    // 删除无人机
    @Override
    // 事务保护删除
    @Transactional(rollbackFor = Exception.class)
    // 先校验存在再删除
    public void delete(Long id) {
        // 不存在会抛异常
        getById(id);
        // 按主键删除
        droneDao.deleteById(id);
    }

    // AI 生成属性（不落库，由控制器决定是否 create）
    @Override
    // 委托给 AiAttributeService
    public DroneInfo generateAttributes(AiGenerateRequest request) {
        return aiAttributeService.generate(request);
    }

    // 私有方法：将查询关键字包装为 LIKE 通配符格式
    private String wrapLike(String keyword) {
        // 空或纯空白则不做关键字过滤
        if (!StringUtils.hasText(keyword)) {
            return null;
        }
        // 前后加 % 供 SQL LIKE 使用
        return "%" + keyword.trim() + "%";
    }
}
