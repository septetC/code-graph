# 项目规则文档

## 1. 项目概述

本项目是一个基于Spring Boot的代码分析工具，包含以下主要模块：

- **code-common**：公共模块，提供通用工具类和基础组件
  - **code-common-base**：基础公共组件库，包含工具类、异常体系、通用模型等
- **code-graph**：核心模块
  - **code-graph-admin**：管理模块，负责提供管理界面和API
  - **code-graph-scanner**：扫描模块，负责解析和分析代码结构
- **code-graph-web**：前端模块，基于 vue-pure-admin 精简版构建

### 后端技术栈

- Java 11
- Spring Boot 2.7.18
- Spring Cloud 2021.0.7
- Spring Cloud Alibaba 2021.0.5.0
- Maven 3.8.1+
- Lombok 1.18.30
- JUnit 5
- Apache Commons 3.14.0+
- Guava 32.1.2-jre
- Jackson 2.13.5
- OkHttp 4.10.0
- Hutool 5.8.25
- Log4j2 2.17.x（日志框架）
- JavaParser 3.26.2（代码解析）
- MyBatis 3.5.13（ORM框架）
- Neo4j（图数据库）

### 前端技术栈

- Vue 3.5+ (Composition API)
- Vite 7.x（构建工具）
- Element Plus 2.x（UI库）
- Pinia 3.x（状态管理）
- Vue Router 4.x（路由）
- Tailwind CSS 4.x + SCSS（样式）
- TypeScript 5.x（类型系统）
- Axios（HTTP客户端）
- pnpm 9.x（包管理器）

## 2. 目录结构规范

### 标准目录结构

```
codegraph/
├── code-common/                # 公共模块
│   ├── code-common-base/       # 基础公共组件
│   │   ├── src/main/java/com/qrx/common/  # 公共代码
│   │   │   ├── annotation/      # 通用注解（@Log、@RateLimit、@Cache等）
│   │   │   ├── aspect/          # 通用切面（日志切面、性能监控切面）
│   │   │   ├── config/          # 通用配置（异步配置、线程池配置）
│   │   │   ├── constant/        # 常量定义（系统常量、业务常量）
│   │   │   ├── exception/       # 异常体系（BaseException、BusinessException等）
│   │   │   ├── model/           # 通用模型（Response、PageQuery、PageResult）
│   │   │   └── util/            # 工具类（StringUtil、DateUtil、CryptoUtil等）
│   │   ├── src/main/resources/   # 资源文件
│   │   ├── README.md            # 模块文档
│   │   └── pom.xml              # 模块依赖
│   └── pom.xml                  # 公共模块父依赖
├── code-graph/                  # 核心模块
│   ├── code-graph-admin/        # 管理模块
│   │   ├── src/main/java/       # 主源码
│   │   ├── src/main/resources/   # 资源文件（log4j2.xml配置）
│   │   └── pom.xml              # 模块依赖
│   ├── code-graph-scanner/      # 扫描模块
│   │   ├── src/main/java/       # 主源码
│   │   ├── src/main/resources/   # 资源文件（log4j2.xml配置、pmd规则）
│   │   ├── src/test/java/       # 测试源码
│   │   └── pom.xml              # 模块依赖
│   └── pom.xml                  # 核心模块父依赖
├── code-graph-web/              # 前端模块
│   ├── src/                     # 源代码
│   │   ├── api/                # API接口
│   │   ├── assets/             # 静态资源
│   │   ├── components/         # 公共组件
│   │   ├── config/             # 配置文件
│   │   ├── directives/         # 指令
│   │   ├── layout/             # 布局组件
│   │   ├── plugins/            # 插件配置
│   │   ├── router/             # 路由配置
│   │   ├── store/              # 状态管理
│   │   ├── style/              # 样式文件
│   │   ├── utils/              # 工具函数
│   │   ├── views/               # 页面视图
│   │   ├── App.vue             # 根组件
│   │   └── main.ts             # 入口文件
│   ├── public/                  # 静态资源
│   ├── build/                   # 构建配置
│   ├── mock/                    # Mock数据
│   ├── types/                   # 类型声明
│   ├── README.md               # 前端文档
│   └── package.json             # 项目配置
├── changelogs/                  # 变更日志目录
│   └── YYYY-MM-DD.md           # 按日期存储的变更日志
└── project_rules.md             # 项目规则文档
```

### 包结构规范（后端）

- 基础包：`com.qrx`
- 模块包：`com.qrx.admin`、`com.qrx.scanner`
- 功能包：
  - 领域模型：`domain`
  - 基础设施：`infrastructure`
  - 应用服务：`application`
  - 接口层：`interface`

## 3. 命名规范

### 后端命名规范

#### 包名

- 使用小写字母，单词间用点分隔
- 遵循反向域名规则：`com.qrx.模块名.功能包`

#### 类名

- 使用驼峰命名法（PascalCase）
- 类名应具有描述性，清晰表达其职责
- 测试类名以`Test`结尾

#### 方法名

- 使用驼峰命名法（camelCase）
- 方法名应动词开头，清晰表达其功能
- 测试方法名应描述测试场景

#### 变量名

- 使用驼峰命名法（camelCase）
- 变量名应具有描述性，避免使用单个字母（循环变量除外）
- 常量名使用全大写，单词间用下划线分隔

### 前端命名规范

#### 组件命名

- **公共组件**：使用 `Re` 前缀 + 功能名称，如 `ReDialog`、`ReIcon`
- **业务组件**：使用 PascalCase，如 `UserList`、`OrderDetail`
- **页面组件**：使用 PascalCase，与路由路径对应

#### 目录命名

- **组件目录**：PascalCase，如 `UserList/`
- **工具目录**：camelCase，如 `utils/`
- **视图目录**：PascalCase，如 `UserManagement/`
- **样式目录**：kebab-case，如 `element-plus/`

## 4. 代码风格规范

### 后端缩进和空格

- 使用4个空格进行缩进
- 大括号使用K&R风格（左大括号与语句同行）
- 方法参数、运算符两侧添加空格

### 后端导入语句

- 按以下顺序组织：
  1. 静态导入
  2. 第三方库导入
  3. 项目内部导入
- 每个分组内按字母顺序排序
- 避免使用通配符导入

### 前端样式优先级

1. 使用 Tailwind CSS 工具类（推荐）
2. 使用全局 SCSS 变量和混入
3. 使用 Element Plus 主题变量
4. 避免使用行内样式

## 5. 注释规范

### 后端注释

#### 类注释

- 使用Javadoc格式
- 包含类的描述、作者、版本信息

#### 方法注释

- 使用Javadoc格式
- 包含方法描述、参数说明、返回值说明、异常说明

### 前端注释

- 使用 TypeScript/JSDoc 格式
- 为复杂逻辑添加行注释
- 注释应简洁明了，解释"为什么"而非"是什么"

## 6. 依赖管理规范

### 后端版本管理（统一在父pom.xml中管理）

```xml
<properties>
    <java.version>11</java.version>
    <project.build.sourceEncoding>UTF-8</project.build.sourceEncoding>
    <spring-boot.version>2.7.18</spring-boot.version>
    <spring-cloud-alibaba.version>2021.0.5.0</spring-cloud-alibaba.version>
    <spring-cloud.version>2021.0.7</spring-cloud.version>
    <javaparser.version>3.26.2</javaparser.version>
    <mybatis.version>3.5.13</mybatis.version>
    <mvel2.version>2.5.2.Final</mvel2.version>
    <commons-lang3.version>3.14.0</commons-lang3.version>
    <maven-model.version>3.9.9</maven-model.version>
</properties>
```

### 前端依赖管理

- 使用 pnpm 9.x 管理依赖
- 依赖版本在 `package.json` 中统一管理
- 避免随意添加不必要的依赖

## 7. 日志规范

### 后端日志框架

- 使用Log4j2作为日志框架
- 子模块需排除spring-boot-starter-logging默认依赖
- 配置文件命名为`log4j2.xml`，放在`src/main/resources`目录下

### 后端日志级别

- **ERROR**：错误信息，影响功能使用
- **WARN**：警告信息，潜在问题
- **INFO**：重要业务节点日志
- **DEBUG**：开发调试信息

### 后端日志记录规范

- **类成员**：每个类添加`private static final Logger logger`
- **方法入口**：`logger.info("方法名 starting...")`
- **方法出口**：`logger.info("方法名 completed")`
- **异常捕获**：`logger.error("异常信息", e)`

### 前端日志规范

- 使用 `console.log/warn/error` 进行日志记录
- 生产环境避免使用 `console.debug`
- 推荐使用封装的消息提示工具

## 8. 测试规范

### 后端测试

- 使用JUnit 5进行单元测试
- 使用`@SpringBootTest`进行集成测试
- 测试类与被测试类位于同一包下
- 测试类名以`Test`结尾

### 前端测试

- 使用 Vitest 进行单元测试
- 使用 Playwright/Cypress 进行 E2E 测试（预留）

## 9. 构建规范

### 后端构建

- 使用Maven进行构建
- 构建命令：`mvn clean install`
- 编译命令：`mvn clean compile`
- 源码编码：UTF-8
- 编译版本：Java 11

### 前端构建

- 使用 pnpm 作为包管理器
- 开发模式：`pnpm dev`
- 构建命令：`pnpm build`
- 预览命令：`pnpm preview`
- 类型检查：`pnpm typecheck`

## 10. 注意事项

1. **环境一致性**：后端使用Java 11和Maven 3.8.1+，前端使用Node.js 20.19+和pnpm 9.x
2. **依赖管理**：后端严格遵循父pom中的版本管理，前端遵循package.json中的版本管理
3. **代码质量**：后端定期运行PMD检查，前端运行 ESLint/Prettier 检查
4. **测试覆盖**：核心功能必须有对应的单元测试
5. **命名规范**：严格遵守项目的命名规范，保持代码风格一致
6. **文档更新**：技术栈发生变动时，及时更新本文档

## 11. 上下文规则

### 11.1 技术栈管理规则
- **版本一致性**：所有模块必须使用统一的技术栈版本
- **依赖管理**：后端新增依赖必须在父pom.xml中定义版本，前端新增依赖需在package.json中定义
- **技术选型**：选择技术栈时，优先考虑成熟稳定的版本

### 11.2 目录结构维护规则
- **结构一致性**：所有模块必须遵循标准目录结构
- **目录命名**：后端目录使用小写字母，前端目录遵循PascalCase/camelCase规范

### 11.3 异常处理规则（后端）
- **异常体系**：使用项目统一的异常体系，继承自`BaseException`
- **异常分类**：`BusinessException`、`SystemException`、`ValidationException`
- **异常处理**：使用`GlobalExceptionHandler`统一处理异常

### 11.4 通用模型使用规则（后端）
- **响应格式**：API响应必须使用`Response`统一格式
- **分页查询**：分页查询使用`PageQuery`和`PageResult`统一处理

### 11.5 前端组件规范
- **组件结构**：使用 `<script setup lang="ts">` 语法
- **API接口**：统一放在 `src/api/` 目录下，按模块拆分
- **路由配置**：使用 `satisfies RouteConfigsTable` 约束类型

### 11.6 文档更新规则
- **文档同步**：代码变更时，应同步更新相关文档
- **文档格式**：保持文档格式统一，使用Markdown格式编写

### 11.7 变更日志规则（永久规则）
- **强制研读**：每次项目开发完成或代码发生任意变动后，必须研读本文档，检查是否需要更新
- **变更记录**：每次代码变更后，将变更内容记录到 `changelogs/YYYY-MM-DD.md` 文件中
- **永久生效**：此条规则为永久规则，不可删除或修改

## 12. 模块依赖关系

### 模块层次

```
code-common (公共基础)
    └── code-common-base (基础组件库)
            │
            └── code-graph (核心业务)
                    ├── code-graph-admin (管理模块)
                    └── code-graph-scanner (扫描模块)

code-graph-web (前端模块，独立部署)
```

### 依赖规则

- **后端模块依赖**：code-graph依赖code-common-base
- **下层不依赖上层**：code-common-base不依赖任何业务模块
- **前端模块**：code-graph-web 独立于后端模块，通过API通信
