package com.md.basePlatform.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.ApplicationRunner;
import org.springframework.core.io.ClassPathResource;
import org.springframework.jdbc.datasource.init.ResourceDatabasePopulator;
import org.springframework.stereotype.Component;

import javax.sql.DataSource;
import java.io.IOException;

@Component
public class DatabaseInitializer implements ApplicationRunner {

    @Autowired
    private DataSource dataSource;

    @Override
    public void run(org.springframework.boot.ApplicationArguments args) throws Exception {
        try {
            // 执行初始化SQL脚本
            ResourceDatabasePopulator populator = new ResourceDatabasePopulator();
            populator.addScript(new ClassPathResource("init.sql"));
            populator.execute(dataSource);
            System.out.println("数据库初始化完成");
        } catch (Exception e) {
            System.out.println("数据库初始化失败: " + e.getMessage());
        }
    }
}
