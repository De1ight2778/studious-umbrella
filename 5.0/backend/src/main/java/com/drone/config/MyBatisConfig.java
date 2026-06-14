// 声明当前类所在的包名，对应目录 com/drone/config
package com.drone.config;

// 导入 MyBatis 数据库厂商标识提供者接口
import org.apache.ibatis.mapping.DatabaseIdProvider;
// 导入 MyBatis 默认的厂商到 databaseId 映射实现类
import org.apache.ibatis.mapping.VendorDatabaseIdProvider;
// 导入 Spring 的 @Bean 注解，用于注册 Bean
import org.springframework.context.annotation.Bean;
// 导入 Spring 的 @Configuration 注解，标记配置类
import org.springframework.context.annotation.Configuration;

// 导入 Java 属性表类，用于配置厂商映射
import java.util.Properties;

// 标记本类为 Spring 配置类，启动时会被扫描并加载
@Configuration
// 定义 MyBatis 相关配置类
public class MyBatisConfig {

    // 声明一个 Spring Bean：根据 JDBC 驱动识别 sqlite/mysql 等 databaseId
    @Bean
    // 方法返回类型为 DatabaseIdProvider，供 MyBatis XML 中 databaseId 分支使用
    public DatabaseIdProvider databaseIdProvider() {
        // 创建基于 JDBC 产品名的厂商标识提供者实例
        VendorDatabaseIdProvider provider = new VendorDatabaseIdProvider();
        // 创建属性对象，存放数据库产品名到 databaseId 的映射
        Properties props = new Properties();
        // 将 SQLite 产品名映射为 XML 中使用的 databaseId "sqlite"
        props.setProperty("SQLite", "sqlite");
        // 将 MySQL 产品名映射为 XML 中使用的 databaseId "mysql"
        props.setProperty("MySQL", "mysql");
        // 把映射属性设置到提供者上
        provider.setProperties(props);
        // 将配置好的提供者注册为 Spring Bean 并返回
        return provider;
    }
}
