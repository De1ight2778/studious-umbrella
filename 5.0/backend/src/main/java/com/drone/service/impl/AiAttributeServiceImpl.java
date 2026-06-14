// 声明当前类所在的包名
package com.drone.service.impl;

// 导入 AI 生成请求 DTO
import com.drone.dto.AiGenerateRequest;
// 导入无人机实体
import com.drone.entity.DroneInfo;
// 导入 AI 属性服务接口
import com.drone.service.AiAttributeService;
// 导入 @Value 配置注入
import org.springframework.beans.factory.annotation.Value;
// 导入 @Service
import org.springframework.stereotype.Service;
// 导入字符串工具
import org.springframework.util.StringUtils;

// 导入 BigDecimal 用于航程、重量
import java.math.BigDecimal;
// 导入舍入模式
import java.math.RoundingMode;
// 导入随机数生成器
import java.util.Random;
// 导入 UUID 用于生成序列号
import java.util.UUID;

// 类说明：优先调用外部 AI API；未配置 URL 时使用规则引擎模拟生成属性
/**
 * AI 属性生成服务：优先调用外部 API；未配置时使用智能规则引擎模拟生成。
 */
// 注册为 Spring 服务 Bean
@Service
// 实现 AiAttributeService 接口
public class AiAttributeServiceImpl implements AiAttributeService {

  // 候选制造商名称数组，按名称哈希选取
  private static final String[] MANUFACTURERS = {
      "大疆创新", "道通智能", "极飞科技", "纵横股份", "零度智控", "昊翔"
  };
  // 型号前缀字母，按用途档位 tier 选取
  private static final String[] MODEL_PREFIX = {"M", "X", "P", "T", "E"};
  // 相机规格描述候选列表
  private static final String[] CAMERA_SPECS = {
      "4K/60fps 1英寸 CMOS", "1080P/120fps", "8K 全景", "红外+可见光双光",
      "4800万像素航拍相机", "三轴机械增稳云台"
  };
  // 电池类型候选列表
  private static final String[] BATTERY_TYPES = {
      "智能飞行电池 LiPo 4S", "高能量密度锂聚合物", "模块化快换电池", "氢燃料电池（实验型）"
  };

  // 从配置 drone.ai.enabled 读取是否启用 AI，默认 true
  @Value("${drone.ai.enabled:true}")
  // 开关字段：false 时 generate 抛 IllegalStateException
  private boolean aiEnabled;

  // 外部 AI API 地址，空则走本地规则引擎
  @Value("${drone.ai.api-url:}")
  // 预留的外部服务 URL
  private String apiUrl;

  // 实例级随机数，用于属性扰动
  private final Random random = new Random();

  // 对外生成入口
  @Override
  // 校验开关后选择外部 API 或规则引擎
  public DroneInfo generate(AiGenerateRequest request) {
    // AI 功能被禁用时直接失败
    if (!aiEnabled) {
      throw new IllegalStateException("AI 属性生成已禁用");
    }
  // 配置了 apiUrl 时走外部调用分支（当前仍回退规则引擎）
  if (StringUtils.hasText(apiUrl)) {
      return callExternalApi(request);
    }
    // 默认使用本地规则生成
    return ruleBasedGenerate(request);
  }

  // 调用外部 AI API 的占位实现
  private DroneInfo callExternalApi(AiGenerateRequest request) {
    // 预留外部 AI API 集成点，当前回退到规则引擎
    return ruleBasedGenerate(request);
  }

  // 基于名称与用途关键词的规则引擎生成逻辑
  private DroneInfo ruleBasedGenerate(AiGenerateRequest request) {
    // 去除名称首尾空格
    String name = request.getName().trim();
    // 用途可为空，非空时 trim
    String purpose = request.getPurpose() != null ? request.getPurpose().trim() : "";

    // 新建未持久化的实体
    DroneInfo drone = new DroneInfo();
    drone.setName(name);
    // 序列号：SN- + UUID 前 8 位大写
    drone.setSerialNumber("SN-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase());
    // 制造商按名称哈希对数组长度取模
    drone.setManufacturer(MANUFACTURERS[Math.abs(name.hashCode()) % MANUFACTURERS.length]);

    // 用途含测绘/工业为高档 tier=2，含消费/娱乐为低档 0，否则中档 1
    int tier = purpose.contains("测绘") || purpose.contains("工业") ? 2
        : purpose.contains("消费") || purpose.contains("娱乐") ? 0 : 1;

    // 型号：前缀 + 100~999 数字 + 年份后缀
    String modelCode = MODEL_PREFIX[tier] + (100 + Math.abs(name.hashCode() % 900));
    drone.setModel(modelCode + "-" + (2020 + random.nextInt(6)));

    // 基础续航分钟数随 tier 递增，再加随机偏移
    int baseFlight = tier == 2 ? 45 : tier == 0 ? 25 : 35;
    drone.setMaxFlightTime(baseFlight + random.nextInt(15));
    // 最大航程（公里），保留两位小数
    drone.setMaxRangeKm(BigDecimal.valueOf(5 + tier * 5 + random.nextDouble() * 8)
        .setScale(2, RoundingMode.HALF_UP));
    // 最大飞行高度（米）
    drone.setMaxAltitudeM(120 + tier * 180 + random.nextInt(200));
    // 重量（千克），保留两位小数
    drone.setWeightKg(BigDecimal.valueOf(0.5 + tier * 1.2 + random.nextDouble() * 2)
        .setScale(2, RoundingMode.HALF_UP));
    // 相机规格按名称哈希选取
    drone.setCameraSpec(CAMERA_SPECS[(name.hashCode() & 0x7FFFFFFF) % CAMERA_SPECS.length]);
    // 电池类型随机选取
    drone.setBatteryType(BATTERY_TYPES[random.nextInt(BATTERY_TYPES.length)]);
    // 默认状态为在用
    drone.setStatus("ACTIVE");
    // 标记为 AI 生成记录
    drone.setAiGenerated(1);
    // 备注说明来源，若有用途则追加
    drone.setRemark("AI 自动生成属性"
        + (StringUtils.hasText(purpose) ? "，用途：" + purpose : ""));
    // 返回生成的实体（尚未 insert）
    return drone;
  }
}
