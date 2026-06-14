// 声明当前类所在的包名
package com.drone.config;

// 导入无人机数据访问接口
import com.drone.dao.DroneDao;
// 导入无人机实体类
import com.drone.entity.DroneInfo;
// 导入 Spring Boot 启动后执行的命令行回调接口
import org.springframework.boot.CommandLineRunner;
// 导入 @Order，控制多个 Runner 的执行顺序
import org.springframework.core.annotation.Order;
// 导入 @Component，注册为 Spring 组件
import org.springframework.stereotype.Component;

// 导入 JSR-250 的 @Resource 依赖注入注解
import javax.annotation.Resource;
// 导入高精度小数类型，用于航程、重量等字段
import java.math.BigDecimal;
// 导入数组工具类，用于 asList 构造列表
import java.util.Arrays;
// 导入日期类型，用于创建/更新时间
import java.util.Date;
// 导入列表接口
import java.util.List;

// 类说明：应用启动时若无人机表无数据，则插入一批示例记录供演示
/**
 * 启动时若无人机表为空，则插入示例数据。
 */
// 标记为 Spring 管理的组件，会被自动扫描注册
@Component
// 执行顺序为 2（在其它 Order 更小的初始化之后）
@Order(2)
// 实现 CommandLineRunner，在应用上下文就绪后执行 run 方法
public class DroneSampleDataInitializer implements CommandLineRunner {

    // 按名称注入 DroneDao 实现类
    @Resource
    // 无人机持久化访问对象
    private DroneDao droneDao;

    // 重写接口方法：应用启动完成后自动调用
    @Override
    // args 为命令行参数，本类未使用
    public void run(String... args) {
        // 若表中已有记录则直接返回，避免重复插入
        if (droneDao.count(null, null) > 0) {
            return;
        }
        // 统一使用当前时间作为创建/更新时间
        Date now = new Date();
        // 遍历预置的示例无人机列表
        for (DroneInfo drone : sampleDrones()) {
            // 设置创建时间
            drone.setCreateTime(now);
            // 设置更新时间
            drone.setUpdateTime(now);
            // 插入数据库
            droneDao.insert(drone);
        }
    }

    // 私有方法：构造并返回示例无人机列表
    private List<DroneInfo> sampleDrones() {
        // 使用 Arrays.asList 返回固定五条示例数据
        return Arrays.asList(
                // 电力巡检场景示例
                build("电力巡检无人机-A1", "SN-EP2024001", "M300-RTK", "大疆创新",
                        55, "12.50", 500, "1.75", "4K/60fps 1英寸 CMOS", "智能飞行电池 LiPo 4S", 1,
                        "用于输电线路日常巡检"),
                // 农业植保场景示例
                build("农业植保机-B2", "SN-AG2024002", "T40", "极飞科技",
                        32, "8.20", 300, "2.10", "4800万像素航拍相机", "模块化快换电池", 1,
                        "大田作物喷洒作业"),
                // 航拍测绘场景示例
                build("航拍测绘机-C3", "SN-SV2024003", "P4-RTK", "大疆创新",
                        45, "15.00", 600, "1.50", "三轴机械增稳云台", "高能量密度锂聚合物", 1,
                        "三维建模与地形测绘"),
                // 应急救援场景示例（非 AI 生成标记为 0）
                build("应急救援机-D4", "SN-ER2024004", "E520", "纵横股份",
                        68, "20.00", 800, "2.80", "红外+可见光双光", "氢燃料电池（实验型）", 0,
                        "灾害现场侦察与物资投送"),
                // 消费娱乐场景示例
                build("消费娱乐机-E5", "SN-CF2024005", "Mini 3 Pro", "大疆创新",
                        28, "5.50", 120, "0.25", "1080P/120fps", "智能飞行电池 LiPo 4S", 0,
                        "个人航拍与旅行记录")
        );
    }

    // 私有工厂方法：根据参数组装一条 DroneInfo
    private DroneInfo build(String name, String serial, String model, String manufacturer,
                            int flightMin, String rangeKm, int altitudeM, String weightKg,
                            String camera, String battery, int aiGenerated, String remark) {
        // 创建空实体对象
        DroneInfo d = new DroneInfo();
        // 设置名称
        d.setName(name);
        // 设置序列号
        d.setSerialNumber(serial);
        // 设置型号
        d.setModel(model);
        // 设置制造商
        d.setManufacturer(manufacturer);
        // 设置最大飞行时间（分钟）
        d.setMaxFlightTime(flightMin);
        // 设置最大航程（公里），字符串转 BigDecimal
        d.setMaxRangeKm(new BigDecimal(rangeKm));
        // 设置最大飞行高度（米）
        d.setMaxAltitudeM(altitudeM);
        // 设置整机重量（千克）
        d.setWeightKg(new BigDecimal(weightKg));
        // 设置相机规格描述
        d.setCameraSpec(camera);
        // 设置电池类型
        d.setBatteryType(battery);
        // 根据备注是否同时含「维护」「报废」决定状态，否则为在用 ACTIVE
        d.setStatus(remark.contains("维护") && remark.contains("报废") ? "MAINTENANCE" : "ACTIVE");
        // 设置是否 AI 生成：1 是，0 否
        d.setAiGenerated(aiGenerated);
        // 设置备注说明
        d.setRemark(remark);
        // 返回填充好的实体
        return d;
    }
}
