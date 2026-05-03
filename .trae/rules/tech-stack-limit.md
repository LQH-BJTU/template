# 技术栈规范

## 核心技术选型

| 层级 | 技术 | 版本要求 |
|------|------|----------|
| 后端语言 | Java | JDK 17+ |
| 基础框架 | SpringBoot | 3.x |
| 微服务框架 | SpringCloud | 2023.x |
| RPC框架 | Dubbo | 3.x |
| 消息队列 | Kafka | - |
| 数据库 | MySQL | 8.0+ |
| 缓存 | Redis | - |
| 前端框架 | Vue | 3.x |

## Java后端开发规范

### 命名规范
- 变量名、方法名：**小驼峰命名法**（如 `userName`、`getUserInfo()`）
- 类名、接口名：**大驼峰命名法**（如 `UserService`、`UserController`）

### 包结构规范
- **PO/VO/DTO 分离**：严格区分 PO、VO、DTO 等 POJO 类，放在不同包下
- **Service 层**：`service` 包下包含 `impl` 子包，专门存放 `XxxServiceImpl` 实现类
- **Common 层**：`common` 包下包含：
  - `utils` 包：存放项目公共工具方法
  - `constants` 包：存放项目常量
  - `exceptions` 包：存放异常捕获与处理类

### 架构风格
- Java后端采用**微服务架构**
- 如果项目简单，只需 1 个微服务 + 1 个网关服务，无需强行拆分
