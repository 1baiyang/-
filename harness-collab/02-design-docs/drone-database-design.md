# 无人机信息管理数据库设计文档

**关联需求**：`../01-product-specs/drone-management-spec.md`  
**文档状态**：已确认  
**创建时间**：2026-04-27  
**最后更新**：2026-04-27  
**负责人**：@ls

---

## 概述

本设计用于支撑无人机信息管理的核心 CRUD 和 AI 属性生成结果落库。数据库需同时支持 SQLite 与 MySQL，通过应用配置切换。表结构保持一致，差异仅体现在方言与自增语法。

---

## 数据模型

### 核心表：`drone_info`

| 字段名 | 业务含义 | Java 类型 | SQLite 类型 | MySQL 类型 | 约束 |
|--------|----------|-----------|-------------|------------|------|
| id | 主键 | Long | INTEGER | BIGINT | PK，自增 |
| sn | 设备序列号 | String | TEXT | VARCHAR(64) | NOT NULL，唯一 |
| name | 无人机名称 | String | TEXT | VARCHAR(128) | NOT NULL |
| model | 机型 | String | TEXT | VARCHAR(128) | NOT NULL |
| manufacturer | 厂商 | String | TEXT | VARCHAR(128) | NOT NULL |
| max_takeoff_weight | 最大起飞重量(kg) | BigDecimal | NUMERIC(10,2) | DECIMAL(10,2) | NULL |
| max_payload | 最大载荷(kg) | BigDecimal | NUMERIC(10,2) | DECIMAL(10,2) | NULL |
| max_flight_time | 最大续航(min) | Integer | INTEGER | INT | NULL |
| max_range | 最大航程(km) | BigDecimal | NUMERIC(10,2) | DECIMAL(10,2) | NULL |
| max_speed | 最大速度(km/h) | BigDecimal | NUMERIC(10,2) | DECIMAL(10,2) | NULL |
| battery_health | 电池健康度(%) | Integer | INTEGER | INT | NULL，0-100 |
| status | 状态 | String | TEXT | VARCHAR(32) | NOT NULL，默认 `IDLE` |
| ai_generated_spec | AI 生成属性(JSON) | String | TEXT | JSON/TEXT | NULL |
| ai_prompt | 生成提示词快照 | String | TEXT | TEXT | NULL |
| ai_model | AI 模型标识 | String | TEXT | VARCHAR(64) | NULL |
| ai_generated_at | 生成时间 | LocalDateTime | TEXT | DATETIME | NULL |
| created_at | 创建时间 | LocalDateTime | TEXT | DATETIME | NOT NULL |
| updated_at | 更新时间 | LocalDateTime | TEXT | DATETIME | NOT NULL |
| deleted | 逻辑删除标记 | Integer | INTEGER | TINYINT(1) | NOT NULL，默认 0 |

### 状态枚举建议

- `IDLE`：闲置
- `IN_MISSION`：任务中
- `MAINTENANCE`：维护中
- `RETIRED`：停用

---

## DDL 设计

### SQLite DDL

```sql
CREATE TABLE IF NOT EXISTS drone_info (
    id INTEGER PRIMARY KEY AUTOINCREMENT,
    sn TEXT NOT NULL UNIQUE,
    name TEXT NOT NULL,
    model TEXT NOT NULL,
    manufacturer TEXT NOT NULL,
    max_takeoff_weight NUMERIC(10,2),
    max_payload NUMERIC(10,2),
    max_flight_time INTEGER,
    max_range NUMERIC(10,2),
    max_speed NUMERIC(10,2),
    battery_health INTEGER,
    status TEXT NOT NULL DEFAULT 'IDLE',
    ai_generated_spec TEXT,
    ai_prompt TEXT,
    ai_model TEXT,
    ai_generated_at TEXT,
    created_at TEXT NOT NULL,
    updated_at TEXT NOT NULL,
    deleted INTEGER NOT NULL DEFAULT 0
);

CREATE INDEX IF NOT EXISTS idx_drone_info_name ON drone_info(name);
CREATE INDEX IF NOT EXISTS idx_drone_info_model ON drone_info(model);
CREATE INDEX IF NOT EXISTS idx_drone_info_status ON drone_info(status);
```

### MySQL DDL

```sql
CREATE TABLE IF NOT EXISTS drone_info (
    id BIGINT NOT NULL AUTO_INCREMENT COMMENT '主键',
    sn VARCHAR(64) NOT NULL COMMENT '设备序列号',
    name VARCHAR(128) NOT NULL COMMENT '无人机名称',
    model VARCHAR(128) NOT NULL COMMENT '机型',
    manufacturer VARCHAR(128) NOT NULL COMMENT '厂商',
    max_takeoff_weight DECIMAL(10,2) DEFAULT NULL COMMENT '最大起飞重量kg',
    max_payload DECIMAL(10,2) DEFAULT NULL COMMENT '最大载荷kg',
    max_flight_time INT DEFAULT NULL COMMENT '最大续航min',
    max_range DECIMAL(10,2) DEFAULT NULL COMMENT '最大航程km',
    max_speed DECIMAL(10,2) DEFAULT NULL COMMENT '最大速度kmh',
    battery_health INT DEFAULT NULL COMMENT '电池健康度%',
    status VARCHAR(32) NOT NULL DEFAULT 'IDLE' COMMENT '状态',
    ai_generated_spec JSON DEFAULT NULL COMMENT 'AI生成属性',
    ai_prompt TEXT COMMENT 'AI提示词快照',
    ai_model VARCHAR(64) DEFAULT NULL COMMENT 'AI模型标识',
    ai_generated_at DATETIME DEFAULT NULL COMMENT 'AI生成时间',
    created_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP COMMENT '创建时间',
    updated_at DATETIME NOT NULL DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP COMMENT '更新时间',
    deleted TINYINT(1) NOT NULL DEFAULT 0 COMMENT '逻辑删除',
    PRIMARY KEY (id),
    UNIQUE KEY uk_drone_sn (sn),
    KEY idx_drone_name (name),
    KEY idx_drone_model (model),
    KEY idx_drone_status (status)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COMMENT='无人机信息表';
```

---

## 数据库切换策略

### Profile 规划

- `application-sqlite.yml`：默认开发环境，`spring.profiles.active=sqlite`
- `application-mysql.yml`：联调/生产环境

### DataSource 配置建议

- 统一使用 Druid 数据源
- JDBC 驱动：
  - SQLite：`org.xerial:sqlite-jdbc`
  - MySQL：`mysql:mysql-connector-java`
- MyBatis mapper SQL 尽量避免方言特性，分页统一使用 PageHelper 或业务分页参数

---

## 数据约束与校验建议

- `sn` 全局唯一，新增与更新时校验冲突
- `battery_health` 范围限制为 0-100
- 数值字段非负校验：`max_takeoff_weight`、`max_payload`、`max_range`、`max_speed`
- 删除策略采用逻辑删除，默认查询过滤 `deleted=0`

---

## 迁移与初始化建议

- 引入 Flyway 进行版本化管理：
  - `V1__init_sqlite.sql`
  - `V1__init_mysql.sql`
- 测试数据脚本：
  - `R__seed_drone_info.sql`
- 迁移执行要求：
  - 新增字段必须可回滚
  - 双库脚本同步提交

---

## 变更记录

| 版本 | 日期 | 变更内容 | 变更人 |
|------|------|----------|--------|
| v1.0 | 2026-04-27 | 初始数据库设计，含双库 DDL 与切换策略 | @ls |
