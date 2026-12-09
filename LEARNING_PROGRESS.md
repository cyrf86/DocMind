# DocMind 学习进度

> 最后更新：2026-12-09
> 学习目标：通过 DocMind 掌握 Java 后端开发，形成可独立维护、可在校招面试中讲清楚的项目。

## 学习约定

- 每次只推进一个小目标，先理解原理，再编写代码。
- 优先由学习者自己实现，修改前先确认项目实际代码和接口。
- 不擅自重构、删除文件、升级依赖或修改数据库结构。
- 每一步都记录测试方法、实际结果、遗留问题和下一步。
- 不在本文档中记录数据库密码、JWT 密钥等敏感信息。

## 六个月学习路线

- 第 1 月：Java、MySQL、Maven、Spring Boot。
- 第 2 月：Spring MVC、MyBatis-Plus、JWT、Spring Security。
- 第 3 月：文件上传、文件解析、Redis。
- 第 4 月：RabbitMQ、异步处理、RAG。
- 第 5 月：Docker、Linux、测试与部署。
- 第 6 月：面试准备、MySQL/Redis 复习、算法、作品集整理。

## 逐日进度

### 第一周：基础与项目启动

- [x] Day 1：开发环境、GitHub、Java。
- [x] Day 2：面向对象、集合、异常。
- [x] Day 3：MySQL 与数据库设计。
- [x] Day 4：Spring Boot 项目启动。
- [x] Day 5：MyBatis-Plus CRUD。
- [x] Day 6：接口测试与异常处理。
- [x] Day 7：复盘、整理 GitHub。

### 第二周：用户体系与权限认证

- [x] Day 1：用户表设计、知识库关联设计。
- [x] Day 2：用户注册。
- [x] Day 3：BCrypt 密码加密与校验。
- [x] Day 4：登录与 JWT。
- [x] Day 5：Spring Security（功能完成，理解程度需继续巩固）。
- [x] Day 6：用户与知识库关联、数据隔离。
- [ ] Day 7：综合测试、整理 GitHub 和 README（进行中）。

## 当前项目状态

### 已完成并提交

- 知识库基础 CRUD。
- 用户表与用户注册接口。
- Jakarta Validation 参数校验。
- 全局异常处理和统一 `ApiResponse` 返回结构。
- BCrypt 密码哈希与登录密码校验。
- JWT 登录：登录成功后签发包含用户 ID 的 Token。
- Spring Security 验证 JWT，并将用户 ID 保存到认证上下文。
- 知识库创建、查询、修改和删除均按当前登录用户隔离。
- 知识库接口已统一使用 `ApiResponse` JSON 返回结构。
- 最近的已提交学习节点：`b9d0f60 feat: add JWT authentication and knowledge base data isolation`。

### 仓库静态确认

- Java 版本：21。
- Spring Boot 版本：4.0.9。
- MyBatis-Plus 版本：3.5.18。
- JJWT 版本：0.12.6。
- 主包名：`com.docmind.backend`。
- 已包含 Spring 上下文加载测试和知识库 Controller 自动化测试。
- 自动化测试已覆盖无 Token、无效 Token、有效 Token、JWT 用户 ID 传递和参数校验场景。
- `JwtUtil` 已提供 Token 生成、验证和用户 ID 解析能力。

## 已完成学习任务：第二周 Day 5

### 整体目标

理解 Spring Security 的过滤链、认证和授权，并让它与现有 JWT 登录功能配合，为 Day 6 的知识库数据隔离提供可信的用户身份。

### Day 5 任务拆分

1. 引入 Spring Security starter，观察默认安全行为。
2. 配置公开接口和受保护接口，理解 `SecurityFilterChain`。
3. 使用 JWT 认证过滤器解析请求 Token，并建立认证上下文。
4. 验证无 Token、无效 Token 和有效 Token 的请求结果。
5. 复盘知识点并整理测试记录。

### 完成情况

- [x] 已在 `backend/pom.xml` 添加 `spring-boot-starter-security`，版本交给 Spring Boot 父 POM 管理。
- [x] 已在 IDEA 中重新加载 Maven 项目。
- [x] 已运行 `BackendApplicationTests.contextLoads()`，结果通过。
- [x] 已配置 `SecurityFilterChain`，注册和登录接口允许匿名访问，其他接口要求认证。
- [x] 已配置无状态会话，并关闭默认表单登录和 HTTP Basic。
- [x] 已创建 `JwtAuthenticationFilter`，从请求头读取并验证 JWT。
- [x] 已将认证成功后的用户 ID 保存到 `SecurityContext`。
- [x] 已将 JWT 过滤器加入 Spring Security 过滤链。

### 验收标准

- Maven 能正确解析 Spring Security starter。
- 应用可以编译并启动。
- 现有上下文加载测试通过。
- 能观察并解释 Spring Security 接管请求后的默认行为。

## 掌握情况与复习标记

> ⚠️ **当前难点：Spring Security 与 JWT 的结合掌握得还不牢，需要后续反复复习。**

重点复习内容：

- `SecurityFilterChain` 如何决定接口是否公开，以及为什么规则顺序有意义。
- `JwtAuthenticationFilter` 在一次请求中负责什么。
- `JwtUtil` 只负责 JWT 的生成、解析和验证，为什么不会自动完成 Spring Security 认证。
- `UsernamePasswordAuthenticationToken` 在这里为什么代表“已经认证的身份”。
- `SecurityContextHolder` 如何保存当前请求的用户身份。
- `addFilterBefore` 为什么要明确 JWT 过滤器在过滤链中的位置。
- `STATELESS` 与传统 Session 登录的区别。

学习状态说明：功能已经运行成功，可以继续推进项目；理解程度标记为“需巩固”，将在 Day 7 复盘和后续数据隔离开发中再次练习。

> ⚠️ **当前难点：Controller 自动化测试中的 Spring 测试配置暂时看不懂。**

现阶段只要求掌握测试目的，不要求理解或记忆 `FilterRegistrationBean`、`@TestConfiguration`、Mapper Mock 等配置细节。当前应能说明：`MockMvc` 模拟 HTTP 请求，`@WebMvcTest` 测试 Web 层，`@MockitoBean` 使用假的依赖隔离数据库。

## 测试记录

以下结果由学习者在 2026-11-27 手动验证，导师未重复执行：

- `BackendApplicationTests.contextLoads()`：通过。
- `/api/hello` 不携带 Token：返回 HTTP 401，符合预期。
- `/api/hello` 携带错误 Token：返回 HTTP 401，符合预期。
- `/api/hello` 携带有效 Token：返回 HTTP 200，符合预期。
- 登录接口仍可匿名访问并签发 JWT。

## 遗留问题

- Spring Security 过滤链、认证上下文和 JWT 过滤器的原理掌握程度需要继续巩固。
- Controller 自动化测试的 Spring 配置细节暂未掌握，后续学习测试专题时再深入。
- README 目前只有项目名称和一句英文简介，尚未说明功能、技术栈、启动方法和接口。

## 已完成学习任务：第二周 Day 6

### 完成情况

- [x] `KnowledgeBase` 已增加 `ownerId` 与 `owner_id` 映射。
- [x] JWT 中的用户 ID 可通过 `@AuthenticationPrincipal` 传入 Controller。
- [x] 创建知识库时由服务端设置 `ownerId`，不接受客户端指定所属用户。
- [x] 知识库列表和详情查询同时使用当前用户 ID 作为条件。
- [x] 修改和删除同时检查知识库 ID 与当前用户 ID。
- [x] 访问不存在或不属于当前用户的知识库时返回 HTTP 404。
- [x] 知识库接口已统一为 `ApiResponse` JSON 返回格式。

### 测试记录

以下结果由学习者在 2026-11-28 手动验证，导师未重复执行：

- 知识库创建接口成功，`owner_id` 来自当前 JWT 用户身份。
- 知识库 CRUD 接口返回统一 JSON。
- 两个用户之间的知识库数据隔离测试通过。
- 无 Token、错误 Token 和有效 Token 的安全行为符合预期。
- 修改完成后已提交并推送 Git，提交为 `b9d0f60`。

## 第二周 Day 7：综合测试与项目整理

### 已完成

- [x] 新增 `KnowledgeBaseControllerTest`。
- [x] 验证未携带 Token 访问知识库接口返回 HTTP 401。
- [x] 验证无效 Token 返回 HTTP 401，且不会调用业务层。
- [x] 验证有效 Token 返回 HTTP 200，并将 JWT 中的用户 ID 传给业务层。
- [x] 验证知识库名称为空时返回统一 JSON 和 HTTP 400。
- [x] 修复测试环境缺少 JWT 配置、Mapper Bean 和过滤器重复执行的问题。
- [x] 清理 `pom.xml` 中重复的 Validation 依赖。

### 自动化测试结果

以下结果由导师于 2026-12-09 在 Java 21 环境实际执行验证：

- `BackendApplicationTests.contextLoads()`：通过。
- `KnowledgeBaseControllerTest`：4 个测试全部通过。
- Maven 全量测试：共 5 个测试，0 失败，0 错误，构建成功。

### 掌握情况

- 能理解自动化测试用于重复验证接口行为，但测试配置代码目前属于难点。
- 当前不要求深入掌握复杂测试配置，后续测试专题再复习。
- Day 7 尚未全部完成，README 和本周总结仍待整理。

## 下一步

继续第二周 Day 7：根据实际功能完善 README，检查 GitHub 仓库内容并完成本周复盘。
