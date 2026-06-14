// 项目根包：com.drone
package com.drone;

// MyBatis 的 Mapper 扫描注解，自动注册 mapper 接口
import org.mybatis.spring.annotation.MapperScan;
// Spring Boot 启动类工具
import org.springframework.boot.SpringApplication;
// 组合注解，启用自动配置、组件扫描等
import org.springframework.boot.autoconfigure.SpringBootApplication;

// 文件操作类，用于创建 SQLite 数据目录
import java.io.File;

// 标识为 Spring Boot 主启动类
@SpringBootApplication
// 扫描 com.drone.mapper 包下所有 Mapper 接口并注册到 Spring
@MapperScan("com.drone.mapper")
public class DroneApplication {

    // Java 程序入口
    public static void main(String[] args) {
        // 启动前先确保 SQLite 数据库文件所在目录存在
        ensureSqliteDataDir();
        // 启动 Spring Boot 应用
        SpringApplication.run(DroneApplication.class, args);
    }

    // 私有静态方法：创建 data 目录（存放 drone.db）
    private static void ensureSqliteDataDir() {
        // 相对路径 data 目录（相对于运行目录 backend）
        File dir = new File("data");
        // 若目录不存在则创建（含父目录）
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }
}
