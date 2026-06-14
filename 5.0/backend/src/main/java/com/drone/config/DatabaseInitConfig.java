// 声明当前类所在的包名
package com.drone.config;

// 导入 @Value，用于从配置文件注入属性值
import org.springframework.beans.factory.annotation.Value;
// 导入 @Bean，用于向容器注册 Bean
import org.springframework.context.annotation.Bean;
// 导入 @Configuration，标记为配置类
import org.springframework.context.annotation.Configuration;
// 导入类路径资源，用于加载 classpath 下的 SQL 脚本
import org.springframework.core.io.ClassPathResource;
// 导入数据源初始化器，在启动时执行建表等脚本
import org.springframework.jdbc.datasource.init.DataSourceInitializer;
// 导入数据库脚本执行器
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;

// 导入 JDBC 数据源接口
import javax.sql.DataSource;
// 导入文件类，用于处理 SQLite 文件路径
import java.io.File;

// 标记为 Spring 配置类
@Configuration
// 数据库启动初始化配置：执行 schema 脚本并确保 SQLite 目录存在
public class DatabaseInitConfig {

    // 从配置 spring.datasource.url 注入 JDBC URL，缺省为空字符串
    @Value("${spring.datasource.url:}")
    // 保存数据源连接 URL 的实例字段
    private String jdbcUrl;

    // 注册数据源初始化 Bean，在应用启动时自动运行 SQL 脚本
    @Bean
    // 方法参数由 Spring 注入当前应用的数据源
    public DataSourceInitializer dataSourceInitializer(DataSource dataSource) {
        // 若为 SQLite，先创建数据库文件所在目录
        ensureSqliteDirectory();
        // 创建 Spring 提供的数据源初始化器对象
        DataSourceInitializer initializer = new DataSourceInitializer();
        // 指定要执行脚本的数据源
        initializer.setDataSource(dataSource);
        // 创建脚本填充器，用于添加并执行 SQL 文件
        ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
        // 根据 URL 是否包含 mysql 选择 MySQL 或默认 SQLite 建表脚本
        String script = jdbcUrl != null && jdbcUrl.contains("mysql")
                ? "schema-mysql-tables.sql" : "schema.sql";
        // 将 classpath 下的脚本加入执行队列
        populator.addScript(new ClassPathResource(script));
        // 某条语句失败时继续执行后续语句（例如表已存在）
        populator.setContinueOnError(true);
        // 将脚本执行器绑定到初始化器
        initializer.setDatabasePopulator(populator);
        // 返回 Bean，Spring 会在启动阶段调用其初始化逻辑
        return initializer;
    }

    // 私有方法：确保 SQLite 数据库文件的父目录已创建
    private void ensureSqliteDirectory() {
        // 仅当 URL 为 SQLite 格式时处理
        if (jdbcUrl != null && jdbcUrl.startsWith("jdbc:sqlite:")) {
            // 去掉前缀得到数据库文件路径
            String path = jdbcUrl.substring("jdbc:sqlite:".length());
            // 用路径构造 File 对象
            File dbFile = new File(path);
            // 获取数据库文件所在父目录
            File parent = dbFile.getParentFile();
            // 父目录存在且尚未创建时递归创建
            if (parent != null && !parent.exists()) {
                parent.mkdirs();
            }
        }
    }
}
