# DocMind

DocMind 是一个面向个人和团队的 AI 智能文档知识库平台。

项目计划支持文档上传、内容解析、知识库管理、语义检索和基于 RAG 的智能问答。目前已完成用户认证、JWT 权限校验、知识库 CRUD 和用户数据隔离等后端基础功能。

## 项目目标

通过 DocMind 项目学习并实践完整的 Java 后端开发流程，包括：

- Spring Boot Web 应用开发
- MySQL 数据库设计
- MyBatis-Plus 数据访问
- 用户注册与登录
- BCrypt 密码加密
- JWT 身份认证
- Spring Security 权限控制
- 参数校验与统一异常处理
- 多用户数据隔离
- 自动化测试
- 后续的 Redis、RabbitMQ、RAG、Docker 和部署

## 技术栈

| 技术 | 当前版本或用途 |
| --- | --- |
| Java | 21 |
| Spring Boot | 4.0.9 |
| Spring MVC | REST API 开发 |
| Spring Security | 接口认证与访问控制 |
| MyBatis-Plus | 数据库 CRUD |
| MySQL | 业务数据存储 |
| JJWT | JWT 生成与解析 |
| BCrypt | 用户密码哈希 |
| Jakarta Validation | 请求参数校验 |
| JUnit 5 | 自动化测试 |
| Mockito | 测试依赖隔离 |
| Maven | 项目构建与依赖管理 |

## 已完成功能

### 用户体系

- 用户注册
- 用户名、邮箱和密码参数校验
- 用户名与邮箱唯一性约束
- BCrypt 密码哈希存储
- 用户登录与密码校验
- 登录成功后签发 JWT

### 认证与安全

- Spring Security 无状态认证
- 从 `Authorization` 请求头读取 JWT
- 无 Token 或无效 Token 返回 HTTP 401
- 注册和登录接口允许匿名访问
- 其他接口必须通过 JWT 认证
- 从 JWT 中获取当前用户 ID

### 知识库

- 创建知识库
- 查询当前用户的知识库列表
- 根据 ID 查询知识库
- 修改知识库
- 删除知识库
- 根据当前登录用户进行数据隔离
- 防止用户访问或修改其他用户的知识库

### 通用能力

- Controller、Service、Mapper 分层
- DTO 请求参数封装
- Jakarta Validation 参数校验
- 全局异常处理
- 统一 JSON 响应结构
- Controller 自动化测试

## 项目结构

```text
DocMind
├── backend
│   ├── pom.xml
│   └── src
│       ├── main
│       │   ├── java/com/docmind/backend
│       │   │   ├── common       # 统一响应和全局异常处理
│       │   │   ├── config       # Spring Security 等配置
│       │   │   ├── controller   # HTTP 接口层
│       │   │   ├── dto          # 请求和响应数据对象
│       │   │   ├── entity       # 数据库实体
│       │   │   ├── mapper       # MyBatis-Plus 数据访问层
│       │   │   ├── security     # JWT 认证过滤器
│       │   │   ├── service      # 业务接口
│       │   │   ├── service/impl # 业务实现
│       │   │   └── util         # JWT 等工具类
│       │   └── resources
│       │       └── application.yaml
│       └── test                 # 自动化测试
├── database
│   ├── init.sql                 # 创建数据库和知识库表
│   └── schema.sql               # 创建用户表和外键
├── LEARNING_PROGRESS.md         # 项目学习进度
└── README.md
```

## 环境要求

运行项目前需要安装：

- JDK 21
- MySQL
- Git

项目包含 Maven Wrapper，因此可以直接使用 `mvnw`，不要求全局安装 Maven。

## 数据库初始化

数据库脚本位于 `database` 目录。

请按照以下顺序执行：

1. `database/init.sql`
2. `database/schema.sql`

可以使用 DBeaver 分别打开并执行，也可以使用 MySQL 命令行：

```bash
mysql -u root -p < database/init.sql
mysql -u root -p < database/schema.sql
```

执行完成后将创建：

- `docmind` 数据库
- `sys_user` 用户表
- `knowledge_base` 知识库表
- 知识库与用户之间的外键关系

## 环境变量

项目不会在配置文件中保存真实数据库密码和 JWT 密钥。

启动项目前，需要配置以下环境变量：

| 环境变量 | 说明 |
| --- | --- |
| `DB_PASSWORD` | 本地 MySQL root 用户密码 |
| `JWT_SECRET` | Base64 编码的 JWT 签名密钥 |

在 macOS 或 Linux 中可以执行：

```bash
export DB_PASSWORD='你的本地数据库密码'
export JWT_SECRET='你的Base64编码JWT密钥'
```

可以使用下面的命令生成 JWT 密钥：

```bash
openssl rand -base64 32
```

请勿将真实密码或 JWT 密钥提交到 GitHub。

## 启动项目

进入后端目录：

```bash
cd backend
```

macOS 或 Linux：

```bash
./mvnw spring-boot:run
```

Windows：

```bash
mvnw.cmd spring-boot:run
```

项目默认运行地址：

```text
http://localhost:8080
```

## 接口说明

### 公开接口

| 方法 | 路径 | 功能 |
| --- | --- | --- |
| POST | `/api/auth/register` | 用户注册 |
| POST | `/api/auth/login` | 用户登录并获取 JWT |

### 需要 JWT 的接口

| 方法 | 路径 | 功能 |
| --- | --- | --- |
| GET | `/api/hello` | 测试受保护接口 |
| POST | `/api/knowledge-bases` | 创建知识库 |
| GET | `/api/knowledge-bases` | 查询当前用户的知识库列表 |
| GET | `/api/knowledge-bases/{id}` | 查询指定知识库 |
| PUT | `/api/knowledge-bases/{id}` | 修改指定知识库 |
| DELETE | `/api/knowledge-bases/{id}` | 删除指定知识库 |

访问受保护接口时，需要携带请求头：

```http
Authorization: Bearer <登录接口返回的Token>
```

## 请求示例

### 用户注册

```http
POST /api/auth/register
Content-Type: application/json
```

```json
{
  "username": "testuser",
  "email": "test@example.com",
  "password": "123456"
}
```

### 用户登录

```http
POST /api/auth/login
Content-Type: application/json
```

```json
{
  "username": "testuser",
  "password": "123456"
}
```

登录成功响应示例：

```json
{
  "code": 200,
  "message": "登录成功",
  "data": {
    "token": "<JWT_TOKEN>"
  }
}
```

### 创建知识库

```http
POST /api/knowledge-bases
Authorization: Bearer <JWT_TOKEN>
Content-Type: application/json
```

```json
{
  "name": "Java 学习知识库",
  "description": "记录 Java 和 Spring Boot 学习资料"
}
```

知识库的所属用户由服务端根据 JWT 自动设置，客户端不能指定 `ownerId`。

## 统一响应格式

注册、登录和知识库接口使用统一 JSON 响应结构：

```json
{
  "code": 200,
  "message": "操作成功",
  "data": null
}
```

字段说明：

| 字段 | 说明 |
| --- | --- |
| `code` | 业务状态码 |
| `message` | 响应提示信息 |
| `data` | 返回的数据，可能为 `null` |

## 参数校验

当前主要校验规则包括：

- 用户名不能为空，长度为 3～50 个字符
- 邮箱不能为空，并且必须符合邮箱格式
- 密码不能为空，长度为 6～64 个字符
- 知识库名称不能为空，最多 100 个字符
- 知识库描述最多 500 个字符

参数校验失败时，接口返回 HTTP 400 和统一 JSON 错误信息。

## 自动化测试

运行全部测试：

```bash
cd backend
./mvnw test
```

当前测试覆盖：

- Spring Boot 上下文加载
- 未携带 Token 访问知识库接口
- 携带无效 Token 访问知识库接口
- 携带有效 Token 访问知识库接口
- JWT 用户 ID 向业务层传递
- 创建知识库时的参数校验

当前测试结果：

```text
Tests run: 5
Failures: 0
Errors: 0
Skipped: 0
BUILD SUCCESS
```

## 安全设计

当前项目采用以下安全措施：

- 密码使用 BCrypt 哈希，不保存明文密码
- JWT 密钥通过环境变量配置
- Spring Security 使用无状态会话
- 服务端从 JWT 中读取当前用户 ID
- 创建知识库时不接受客户端传入所属用户
- 查询、修改和删除知识库时同时校验知识库 ID 和当前用户 ID
- 不向 Git 仓库提交数据库密码和真实 JWT 密钥

## 后续计划

以下功能尚未完成：

- 文件上传
- 文件类型和文件大小校验
- Word、PDF 等文档解析
- Redis 缓存
- RabbitMQ 异步任务
- 文档向量化
- RAG 智能问答
- Docker 容器化
- Linux 部署
- 更完整的单元测试与集成测试

## 学习记录

详细开发进度、测试结果、难点和下一步计划记录在：

```text
LEARNING_PROGRESS.md
```