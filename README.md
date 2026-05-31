
# 图书借阅系统 (Book Lend System)

> 图书借阅管理系统，提供完整的图书管理、借阅流程、用户管理功能

## 项目概述

图书借阅系统是一个面向企业、图书馆或教育机构的综合性图书管理平台，旨在提升图书借阅流程的数字化管理水平，提高工作效率，提供良好的用户体验。

**核心价值：**
- 系统化管理图书资源
- 自动化借阅流程
- 实时统计与报表
- 移动端友好访问

---

## 技术栈

| 分类 | 技术 | 版本 | 说明 |
| :--- | :--- | :--- | :--- |
| 前端框架 | Vue.js | 3.x | 渐进式JavaScript框架 |
| 构建工具 | Vite | 5.x | 下一代前端构建工具 |
| 图标库 | Font Awesome | 4.7.x | 开源图标库 |
| 后端框架 | java(Spring Boot) | 3.x | Java企业级开发框架 |
| 数据库 | MySQL | 8.x | 关系型数据库管理系统 |
| 语言 | Java | 21 | LTS版本 |

---

## 模块化功能特性

### 用户与权限管理
- 用户注册/登录/密码重置/注销
- 账号管理（管理员/用户）
- 细粒度权限控制（RBAC）
- 个人资料管理

### 图书资源管理
- 图书信息维护（增删查改）
- 图书分类管理（多级分类）
- 图书检索与筛选
- 图书库存管理

### 借阅全流程管理
- 图书借阅申请与审批
- 借阅期限管理
- 图书归还与逾期
- 逾期提醒与罚款

### 数据分析与报表
- 借阅统计分析
- 热门图书排行
- 用户借阅行为分析
- 库存预警报告

---

## 快速开始

### 环境要求

- **JDK**: 17+
- **MySQL**: 8.0+
- **Node.js**: 18+
- **npm**: 9+

### 后端启动

```bash
# 进入后端目录
cd backend

# 编译项目
mvn clean compile

# 运行项目
mvn spring-boot:run
```

### 前端启动

```bash
# 进入前端目录
cd frontend

# 安装依赖
npm install

# 开发模式运行
npm run dev

# 构建生产版本
npm run build
```

---

## 项目结构

```
Book_lend/
├── backend/                    # Spring Boot后端
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/example/
│   │       │       ├── config/           # 配置类
│   │       │       │   ├── CorsConfig.java
│   │       │       │   └── SecurityConfig.java
│   │       │       ├── controller/       # 控制器层
│   │       │       │   └── AuthController.java
│   │       │       ├── dto/             # 数据传输对象
│   │       │       │   ├── ApiResponse.java
│   │       │       │   ├── LoginRequest.java
│   │       │       │   ├── LoginResponse.java
│   │       │       │   ├── RegisterRequest.java
│   │       │       │   ├── VerifyUserRequest.java
│   │       │       │   └── ResetPasswordRequest.java
│   │       │       ├── entity/           # 实体类
│   │       │       │   └── User.java
│   │       │       ├── repository/        # 数据访问层
│   │       │       │   └── UserRepository.java
│   │       │       ├── service/          # 服务层
│   │       │       │   ├── AuthService.java
│   │       │       │   └── impl/
│   │       │       │       └── AuthServiceImpl.java
│   │       │       └── BookLendApplication.java
│   │       └── resources/
│   │           └── application.yml  # 应用配置
│   └── pom.xml                # Maven依赖管理
├── frontend/                  # Vue前端
│   ├── src/
│   │   ├── api/              # API接口封装
│   │   │   └── auth.js
│   │   ├── components/        # 可复用组件
│   │   │   └── Mobile-iphone12.vue  # 移动端容器组件
│   │   ├── router/           # 路由配置
│   │   │   └── index.js
│   │   ├── views/            # 页面视图
│   │   │   └── auth/         # 认证相关页面
│   │   │       ├── Login.vue
│   │   │       ├── Register.vue
│   │   │       └── ResetPwd.vue
│   │   ├── App.vue            # 根组件
│   │   ├── main.js            # 入口文件
│   │   └── style.css          # 全局样式
│   ├── index.html             # HTML模板
│   ├── package.json           # npm依赖配置
│   ├── vite.config.js         # Vite配置
│   └── package-lock.json      # 依赖锁定文件
├── db/                        # 数据库脚本
│   └── init.sql               # 初始化脚本
└── README.md                  # 项目文档
```

### 目录职责

| 目录/文件 | 职责说明 |
| :--- | :--- |
| `backend/src/main/java/com/example/config` | Spring Boot配置类（CORS、Security等） |
| `backend/src/main/java/com/example/controller` | 控制器层，处理HTTP请求 |
| `backend/src/main/java/com/example/dto` | 数据传输对象，封装请求和响应数据 |
| `backend/src/main/java/com/example/entity` | 实体类，对应数据库表结构 |
| `backend/src/main/java/com/example/repository` | 数据访问层，定义数据操作接口 |
| `backend/src/main/java/com/example/service` | 业务逻辑层，实现核心业务功能 |
| `frontend/src/api` | 前端API接口封装，统一管理后端请求 |
| `frontend/src/components` | Vue可复用组件库 |
| `frontend/src/router` | 前端路由配置 |
| `frontend/src/views` | 页面视图组件，包括认证页面（登录、注册、密码重置） |
| `frontend/src` | 前端应用源码目录 |
| `db` | 数据库初始化和迁移脚本 |

---

## API接口说明

### 认证接口

| API路径 | HTTP方法 | 功能描述 |
| :--- | :--- | :--- |
| `/api/auth/login` | POST | 用户登录 |
| `/api/auth/register` | POST | 用户注册 |
| `/api/auth/verify-user` | POST | 验证用户身份（密码重置前） |
| `/api/auth/reset-password` | POST | 重置用户密码 |

### 图书管理接口

| API路径 | HTTP方法 | 功能描述 |
| :--- | :--- | :--- |
| `/api/books` | GET | 查询图书列表 |
| `/api/books/{id}` | GET | 查询单本图书详情 |
| `/api/books` | POST | 新增图书 |
| `/api/books/{id}` | PUT | 更新图书信息 |
| `/api/books/{id}` | DELETE | 删除图书 |

### 用户管理接口

| API路径 | HTTP方法 | 功能描述 |
| :--- | :--- | :--- |
| `/api/users` | GET | 查询用户列表 |
| `/api/users/{id}` | GET | 查询用户详情 |
| `/api/users` | POST | 新增用户 |
| `/api/users/{id}` | PUT | 更新用户信息 |

### 借阅管理接口

| API路径 | HTTP方法 | 功能描述 |
| :--- | :--- | :--- |
| `/api/borrows` | GET | 查询借阅记录 |
| `/api/borrows` | POST | 创建借阅记录 |
| `/api/borrows/{id}/return` | PUT | 归还图书 |

---

## 数据库设计

### 核心数据表

#### books（图书表）

| 字段名 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY | 图书ID |
| isbn | VARCHAR(20) | NOT NULL, UNIQUE | ISBN编号 |
| title | VARCHAR(200) | NOT NULL | 书名 |
| author | VARCHAR(100) | NOT NULL | 作者 |
| publisher | VARCHAR(100) | | 出版社 |
| publish_date | DATE | | 出版日期 |
| category | VARCHAR(50) | | 分类 |
| stock | INT | DEFAULT 0 | 库存数量 |
| status | TINYINT | DEFAULT 1 | 状态(1-可用, 0-不可用) |
| created_at | DATETIME | DEFAULT CURRENT_TIMESTAMP | 创建时间 |
| updated_at | DATETIME | ON UPDATE CURRENT_TIMESTAMP | 更新时间 |

#### users（用户表）

| 字段名 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY | 用户ID |
| username | VARCHAR(50) | NOT NULL, UNIQUE | 用户名 |
| password | VARCHAR(255) | NOT NULL | 密码(加密) |
| name | VARCHAR(50) | NOT NULL | 姓名 |
| email | VARCHAR(100) | UNIQUE | 邮箱 |
| phone | VARCHAR(20) | | 手机号 |
| role | TINYINT | DEFAULT 0 | 角色(0-普通用户, 1-管理员) |
| status | TINYINT | DEFAULT 1 | 状态(1-正常, 0-禁用) |
| created_at | DATETIME | DEFAULT CURRENT_TIMESTAMP | 创建时间 |

#### borrows（借阅记录表）

| 字段名 | 类型 | 约束 | 说明 |
| :--- | :--- | :--- | :--- |
| id | BIGINT | PRIMARY KEY | 借阅ID |
| user_id | BIGINT | FOREIGN KEY | 用户ID |
| book_id | BIGINT | FOREIGN KEY | 图书ID |
| borrow_date | DATETIME | NOT NULL | 借阅日期 |
| due_date | DATETIME | NOT NULL | 应还日期 |
| return_date | DATETIME | | 实际归还日期 |
| status | TINYINT | DEFAULT 0 | 状态(0-借阅中, 1-已归还, 2-逾期) |
| created_at | DATETIME | DEFAULT CURRENT_TIMESTAMP | 创建时间 |

---

## 部署说明

### 开发环境

```bash
# 1. 启动MySQL数据库
mysql -u root -p
CREATE DATABASE book_lend CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;

# 2. 执行数据库初始化脚本
mysql -u root -p book_lend < db/init.sql

# 3. 启动后端服务
cd backend
mvn spring-boot:run

# 4. 启动前端服务
cd frontend
npm install
npm run dev
```

### 生产环境部署

#### 使用Docker（推荐）

```dockerfile
# Dockerfile示例
FROM openjdk:21-jdk-slim
VOLUME /tmp
COPY target/book-lend-0.0.1-SNAPSHOT.jar app.jar
ENTRYPOINT ["java","-jar","/app.jar"]
```

#### 环境变量配置

| 变量名 | 说明 | 默认值 |
| :--- | :--- | :--- |
| DB_HOST | 数据库主机 | localhost |
| DB_PORT | 数据库端口 | 3306 |
| DB_NAME | 数据库名称 | book_lend |
| DB_USER | 数据库用户名 | root |
| DB_PASSWORD | 数据库密码 | password |

---

## 开发指南

### 代码规范

- **Java代码**: 遵循Spring Boot官方代码风格
- **JavaScript/TypeScript**: 遵循ESLint标准规范
- **CSS**: 使用BEM命名规范
- **Git提交**: 采用Conventional Commits规范

### 提交信息格式

```
<type>(<scope>): <description>

[optional body]

[optional footer(s)]
```

**type类型**:
- `feat`: 新功能
- `fix`: 修复bug
- `docs`: 文档更新
- `style`: 代码格式
- `refactor`: 重构
- `test`: 测试
- `chore`: 构建/工具

---

## 贡献指南

欢迎贡献代码！请遵循以下步骤：

1. Fork本仓库
2. 创建特性分支 (`git checkout -b feature/AmazingFeature`)
3. 提交更改 (`git commit -m 'Add some AmazingFeature'`)
4. 推送到分支 (`git push origin feature/AmazingFeature`)
5. 创建Pull Request

### 开发流程

```
需求分析 → 设计评审 → 开发实现 → 代码审查 → 测试验证 → 合并发布
```
---
## 联系方式

如有问题或建议，欢迎通过以下方式联系：

-  邮箱: 3300971400@qq.com
-  微信: 19848521129
---

*© 2024 Book Lend System. All rights reserved.*
