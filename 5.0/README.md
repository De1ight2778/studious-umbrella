# 无人机信息管理系统

前后端完全分离的无人机信息管理平台。后端基于 **Spring Boot 2.2** + **MyBatis** + **Shiro** + **Druid**；前端基于 **Vue 3** + **Bootstrap 4** + **Vite**。

## 技术栈

| 层级 | 技术 |
|------|------|
| 后端 | Java 8、Spring Boot 2.2.13、Spring Framework 5.2、Apache Shiro 1.7、MyBatis 3.5、Hibernate Validation、Druid |
| 前端 | Vue 3、Vue Router 4、Bootstrap 4、Axios、Vite 5 |
| 数据库 | SQLite（默认）、MySQL（可切换） |

## 项目结构

```
5.0/
├── backend/                 # Spring Boot 后端
│   └── src/main/java/com/drone/
│       ├── config/          # 配置（Shiro、CORS、数据源初始化）
│       ├── controller/      # REST API
│       ├── dao/ + dao/impl/ # 数据访问接口与实现
│       ├── service/ + service/impl/  # 业务接口与实现
│       ├── mapper/          # MyBatis Mapper
│       ├── interceptor/     # 请求日志拦截器
│       ├── shiro/           # 认证 Realm
│       └── entity/ dto/ common/
└── frontend/                # Vue 3 前端
    └── src/
        ├── api/             # 接口封装
        ├── views/           # 页面
        └── router/
```

## 功能说明

- 无人机信息：**录入、查询、修改、删除**（分页、关键字、状态筛选）
- **AI 自动生成属性**：根据名称与用途描述生成型号、厂商、续航、航程等字段（可扩展外部 AI API）
- **Apache Shiro** 登录认证（Session + Cookie，前后端分离 `withCredentials`）
- **请求拦截器** 打印请求/响应日志
- **SQLite / MySQL** 通过 Spring Profile 切换

## 快速开始

### 环境要求

- JDK 1.8+
- Maven 3.6+
- Node.js 18+（前端）

### 启动后端

```bash
cd backend
mvn spring-boot:run
```

默认使用 SQLite，数据库文件：`%USERPROFILE%/drone-management/drone.db`

API 根地址：`http://localhost:8080/api`

### 启动前端

```bash
cd frontend
npm install
npm run dev
```

访问：http://localhost:5173

### 默认账号

| 用户名 | 密码 |
|--------|------|
| admin  | admin123 |

## 切换 MySQL

1. 创建数据库并执行 `backend/src/main/resources/schema-mysql.sql`（仅需表结构部分时可只执行 `drone_info`、`sys_user` 建表语句）
2. 修改 `application-mysql.yml` 中的连接信息
3. 启动时指定 profile：

```bash
mvn spring-boot:run -Dspring-boot.run.profiles=mysql
```

或在 `application.yml` 中将 `spring.profiles.active` 改为 `mysql`。

## 主要 API

| 方法 | 路径 | 说明 |
|------|------|------|
| POST | /api/auth/login | 登录 |
| POST | /api/auth/logout | 退出 |
| GET  | /api/drones | 分页查询 |
| GET  | /api/drones/{id} | 详情 |
| POST | /api/drones | 新增 |
| PUT  | /api/drones/{id} | 修改 |
| DELETE | /api/drones/{id} | 删除 |
| POST | /api/drones/ai-generate | AI 生成属性（不落库） |
| GET  | /api/health | 健康检查 |

## 补充说明（相对需求的增强项）

1. **全局异常处理**、参数校验（Hibernate Validation）
2. **CORS** 配置，支持 Vue 开发服务器跨域带 Cookie
3. **Druid** 连接池与多环境数据源配置
4. **数据库自动初始化**（SQLite 自动建目录与建表）
5. **AI 服务可配置**：`drone.ai.api-url` / `drone.ai.api-key` 预留外部大模型接口
6. 前端 **路由守卫**、统一 Axios 响应处理

## 配置 AI 外部接口（可选）

`backend/src/main/resources/application.yml`：

```yaml
drone:
  ai:
    enabled: true
    api-url: https://your-ai-api/v1/chat
    api-key: your-key
```

未配置时使用内置规则引擎模拟生成，便于开发与演示。
