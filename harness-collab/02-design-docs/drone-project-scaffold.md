# 无人机信息管理项目脚手架设计

**关联需求**：`../01-product-specs/drone-management-spec.md`  
**文档状态**：已确认  
**创建时间**：2026-04-27  
**最后更新**：2026-04-27  
**负责人**：@ls

---

## 概述

本脚手架面向 Java EE 8 + Spring Boot 2.2.x 技术栈，采用分层架构和模块化配置，满足无人机信息管理系统的首版建设要求。重点覆盖：双数据库切换、Shiro 权限、MyBatis 持久层、Thymeleaf 页面、拦截器日志。

---

## 技术基线

| 分类 | 技术 | 版本 |
|------|------|------|
| 运行环境 | Java EE | 8 |
| Servlet | Servlet API | 3.0 |
| 构建 | Maven | 3.x |
| 核心框架 | Spring Boot | 2.2.x |
| 核心框架 | Spring Framework | 5.2.x |
| 安全 | Apache Shiro | 1.7 |
| 持久层 | MyBatis | 3.5.x |
| 校验 | Hibernate Validator | 6.0.x |
| 数据源 | Alibaba Druid | 1.2.x |
| 视图层 | Bootstrap | 3.3.7 |
| 模板引擎 | Thymeleaf | 3.0.x |

---

## 推荐目录结构

```text
src/main/java/com/example/drone
├─ controller
│  └─ DroneController.java
├─ service
│  ├─ DroneService.java
│  └─ impl
│     └─ DroneServiceImpl.java
├─ repository
│  ├─ DroneRepository.java
│  └─ impl
│     └─ DroneRepositoryImpl.java
├─ mapper
│  └─ DroneMapper.java
├─ domain
│  ├─ entity
│  │  └─ DroneInfo.java
│  ├─ dto
│  │  ├─ DroneCreateRequest.java
│  │  └─ DroneUpdateRequest.java
│  └─ vo
│     └─ DroneVO.java
├─ ai
│  ├─ DroneAttributeGenerator.java
│  └─ impl
│     └─ AiDroneAttributeGenerator.java
├─ config
│  ├─ DruidConfig.java
│  ├─ MyBatisConfig.java
│  ├─ ShiroConfig.java
│  ├─ WebMvcConfig.java
│  └─ DataSourceSwitchConfig.java
├─ interceptor
│  └─ RequestLogInterceptor.java
├─ exception
│  ├─ BizException.java
│  └─ GlobalExceptionHandler.java
└─ common
   ├─ ApiResponse.java
   ├─ ErrorCode.java
   └─ PageResult.java

src/main/resources
├─ application.yml
├─ application-sqlite.yml
├─ application-mysql.yml
├─ mapper
│  └─ DroneMapper.xml
├─ templates
│  └─ drone
│     ├─ list.html
│     ├─ form.html
│     └─ detail.html
└─ static
   ├─ css
   └─ js
```

---

## 核心分层约束

- `controller -> service`，禁止直接访问 `repository/mapper`
- `service -> repository`，封装业务规则与事务
- `repository -> mapper`，仅负责数据访问抽象
- `domain` 仅承载数据结构，不依赖 Spring 上层
- `interceptor` 独立包管理，统一注册和管理

---

## 数据库切换实现方案

### 配置示例（建议）

- `application.yml`：放公共配置和激活 profile
- `application-sqlite.yml`：SQLite JDBC URL、驱动、方言
- `application-mysql.yml`：MySQL URL、用户名密码、驱动

### 切换方式

- 启动参数：`--spring.profiles.active=sqlite`
- 切换 MySQL：`--spring.profiles.active=mysql`
- 业务层和 mapper 不因数据库切换而改动

---

## AI 属性生成模块设计

### 接口定义

- `DroneAttributeGenerator#generate(DroneCreateRequest request)`：返回标准属性对象
- `DroneAttributeGenerator#regenerate(Long droneId)`：对既有记录重新生成

### 处理流程

1. Controller 接收新增/更新请求。
2. Service 调用 AI 生成器获取属性建议。
3. 生成结果与用户输入合并，执行校验。
4. 通过 Repository 持久化。
5. AI 失败时执行兜底模板并记录日志。

---

## 拦截器与日志规范

在 `interceptor` 包中新增 `RequestLogInterceptor`，记录以下字段：

- 请求方法、URI、query 参数
- 请求处理耗时（ms）
- 客户端 IP、登录用户标识
- 响应状态码

日志规范：
- 敏感字段（token、password）必须脱敏
- 开发环境 `DEBUG`，生产环境 `INFO/WARN/ERROR`

---

## API 最小清单

- `GET /drones`：分页查询
- `GET /drones/{id}`：详情查询
- `POST /drones`：新增（含 AI 属性生成）
- `PUT /drones/{id}`：修改
- `DELETE /drones/{id}`：删除
- `POST /drones/{id}/ai-generate`：重新生成 AI 属性

---

## 测试与验收建议

- Service 层：Mockito 单元测试
- Controller 层：`@WebMvcTest` + `MockMvc`
- Mapper/Repository 层：`@MybatisTest` 或集成测试
- 必跑命令：`mvn clean verify -Pharness-new`
- 覆盖率目标：行覆盖率 >= 80%

---

## 里程碑建议

1. M1（1 周）：完成脚手架、双库切换、基础 CRUD
2. M2（1 周）：接入 AI 生成和异常兜底
3. M3（3 天）：联调、测试补齐、文档完善

---

## 变更记录

| 版本 | 日期 | 变更内容 | 变更人 |
|------|------|----------|--------|
| v1.0 | 2026-04-27 | 初始脚手架设计与实现约束 | @ls |
