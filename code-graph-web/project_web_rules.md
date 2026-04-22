# 前端项目规则文档

## 1. 项目概述

code-graph-web 是 code-graph 项目的前端模块，基于 vue-pure-admin 精简版构建，提供代码分析工具的用户界面。

### 前端技术栈

- **框架**：Vue 3.5+ (Composition API)
- **构建工具**：Vite 7.x
- **UI 库**：Element Plus 2.x
- **状态管理**：Pinia 3.x
- **路由**：Vue Router 4.x
- **样式**：Tailwind CSS 4.x + SCSS
- **类型系统**：TypeScript 5.x
- **HTTP 客户端**：Axios
- **包管理器**：pnpm 9.x
- **其他工具**：ESLint、Prettier、Stylelint

## 2. 目录结构规范

### 标准目录结构

```
code-graph-web/
├── src/                     # 源代码
│   ├── api/                # API 接口
│   ├── assets/             # 静态资源
│   │   ├── iconfont/       # 图标字体
│   │   ├── login/          # 登录相关资源
│   │   ├── status/         # 状态相关资源
│   │   ├── svg/            # SVG 图标
│   │   └── table-bar/      # 表格工具栏资源
│   ├── components/         # 公共组件
│   │   ├── ReAuth/         # 权限验证组件
│   │   ├── ReCol/          # 列组件
│   │   ├── ReDialog/        # 对话框组件
│   │   ├── ReIcon/          # 图标组件
│   │   ├── RePerms/         # 权限组件
│   │   ├── RePureTableBar/  # 表格工具栏组件
│   │   ├── ReSegmented/     # 分段组件
│   │   └── ReText/          # 文本组件
│   ├── config/             # 配置文件
│   ├── directives/         # 指令
│   ├── layout/             # 布局组件
│   │   ├── components/     # 布局子组件
│   │   ├── hooks/          # 布局相关 hooks
│   │   ├── frame.vue       # 框架组件
│   │   ├── index.vue       # 主布局组件
│   │   ├── redirect.vue    # 重定向组件
│   │   └── types.ts        # 类型定义
│   ├── plugins/            # 插件配置
│   ├── router/             # 路由配置
│   │   ├── modules/        # 路由模块
│   │   ├── index.ts        # 路由主文件
│   │   └── utils.ts        # 路由工具
│   ├── store/              # 状态管理
│   │   ├── modules/        # 状态模块
│   │   ├── index.ts        # 状态主文件
│   │   ├── types.ts        # 类型定义
│   │   └── utils.ts        # 状态工具
│   ├── style/              # 样式文件
│   ├── utils/              # 工具函数
│   │   ├── http/           # HTTP 工具
│   │   ├── localforage/    # 本地存储工具
│   │   ├── progress/       # 进度条工具
│   │   └── ...             # 其他工具
│   ├── views/               # 页面视图
│   │   ├── error/          # 错误页面
│   │   ├── login/          # 登录页面
│   │   ├── permission/     # 权限管理页面
│   │   └── welcome/        # 欢迎页面
│   ├── App.vue             # 根组件
│   └── main.ts             # 入口文件
├── public/                  # 静态资源
├── build/                   # 构建配置
├── mock/                    # Mock 数据
├── types/                   # 类型声明
├── README.md               # 前端文档
├── project_web_rules.md     # 前端项目规则文档
└── package.json             # 项目配置
```

## 3. 命名规范

### 组件命名

- **公共组件**：使用 `Re` 前缀 + 功能名称，如 `ReDialog`、`ReIcon`
- **业务组件**：使用 PascalCase，如 `UserList`、`OrderDetail`
- **页面组件**：使用 PascalCase，与路由路径对应

### 目录命名

- **组件目录**：PascalCase，如 `UserList/`
- **工具目录**：camelCase，如 `utils/`
- **视图目录**：PascalCase，如 `UserManagement/`
- **样式目录**：kebab-case，如 `element-plus/`

### 文件命名

- **Vue 组件**：PascalCase，如 `Login.vue`、`UserDetail.vue`
- **TypeScript 文件**：camelCase，如 `api.ts`、`utils.ts`
- **样式文件**：kebab-case，如 `index.scss`、`theme.css`

### 变量命名

- **变量**：camelCase，如 `userName`、`isLoading`
- **常量**：全大写，单词间用下划线分隔，如 `API_BASE_URL`
- **函数**：camelCase，动词开头，如 `getUserList`、`handleSubmit`
- **类**：PascalCase，如 `AuthService`、`ApiClient`

## 4. 代码风格规范

### 缩进和空格

- 使用 2 个空格进行缩进
- 大括号使用 K&R 风格（左大括号与语句同行）
- 方法参数、运算符两侧添加空格

### 导入语句

- 按以下顺序组织：
  1. 外部依赖导入
  2. 项目内部导入
  3. 样式文件导入
- 每个分组内按字母顺序排序
- 避免使用通配符导入

### 样式优先级

1. 使用 Tailwind CSS 工具类（推荐）
2. 使用全局 SCSS 变量和混入
3. 使用 Element Plus 主题变量
4. 避免使用行内样式

### TypeScript 规范

- 使用 `const` 和 `let`，避免使用 `var`
- 为所有变量和函数添加类型注解
- 使用接口定义对象类型
- 优先使用 `interface` 而非 `type` 定义对象类型
- 使用 `satisfies` 关键字进行类型约束

## 5. 注释规范

- 使用 TypeScript/JSDoc 格式
- 为复杂逻辑添加行注释
- 注释应简洁明了，解释"为什么"而非"是什么"
- 为公共组件和工具函数添加完整的 JSDoc 注释

## 6. 依赖管理规范

- 使用 pnpm 9.x 管理依赖
- 依赖版本在 `package.json` 中统一管理
- 避免随意添加不必要的依赖
- 定期更新依赖版本，确保安全性和稳定性

## 7. 构建规范

- **开发模式**：`pnpm dev`
- **构建命令**：`pnpm build`
- **预览命令**：`pnpm preview`
- **类型检查**：`pnpm typecheck`
- **代码检查**：`pnpm lint`

## 8. 代码质量规范

- **ESLint**：使用 `pnpm lint:eslint` 检查 JavaScript/TypeScript 代码
- **Prettier**：使用 `pnpm lint:prettier` 格式化代码
- **Stylelint**：使用 `pnpm lint:stylelint` 检查样式代码
- **提交前检查**：使用 husky 钩子在提交前进行代码检查

## 9. 路由规范

- 使用 `satisfies RouteConfigsTable` 约束路由类型
- 路由配置按模块拆分，放在 `router/modules/` 目录下
- 路由路径使用 kebab-case，如 `/user-management`
- 为路由添加合适的 meta 信息，如标题、图标等

## 10. 状态管理规范

- 使用 Pinia 3.x 进行状态管理
- 状态按模块拆分，放在 `store/modules/` 目录下
- 使用组合式 API 风格定义状态
- 为状态和操作添加类型注解

## 11. API 调用规范

- API 接口统一放在 `src/api/` 目录下，按模块拆分
- 使用 Axios 进行 HTTP 请求
- 为 API 响应添加类型定义
- 统一处理 API 错误和异常

## 12. 组件开发规范

- 使用 `<script setup lang="ts">` 语法
- 为组件 props 和 emit 添加类型定义
- 优先使用组合式 API
- 组件应具有良好的可复用性和可测试性

## 13. 测试规范

- 预留 Vitest 进行单元测试
- 预留 Playwright/Cypress 进行 E2E 测试
- 核心组件和工具函数应有对应的测试用例

## 14. 注意事项

1. **环境一致性**：使用 Node.js 20.19+ 和 pnpm 9.x
2. **依赖管理**：严格遵循 package.json 中的版本管理
3. **代码质量**：定期运行 ESLint/Prettier/Stylelint 检查
4. **命名规范**：严格遵守项目的命名规范，保持代码风格一致
5. **文档更新**：技术栈发生变动时，及时更新本文档

## 15. 上下文规则

### 15.1 技术栈管理规则
- **版本一致性**：所有前端依赖必须使用统一的技术栈版本
- **依赖管理**：新增依赖需在 package.json 中定义
- **技术选型**：选择技术栈时，优先考虑成熟稳定的版本

### 15.2 目录结构维护规则
- **结构一致性**：必须遵循标准目录结构
- **目录命名**：严格遵守目录命名规范

### 15.3 前端组件规范
- **组件结构**：使用 `<script setup lang="ts">` 语法
- **API 接口**：统一放在 `src/api/` 目录下，按模块拆分
- **路由配置**：使用 `satisfies RouteConfigsTable` 约束类型

### 15.4 文档更新规则
- **文档同步**：代码变更时，应同步更新相关文档
- **文档格式**：保持文档格式统一，使用 Markdown 格式编写

### 15.5 变更日志规则
- **强制研读**：每次项目开发完成或代码发生任意变动后，必须研读本文档，检查是否需要更新
- **变更记录**：每次代码变更后，将变更内容记录到 `changelogs/YYYY-MM-DD.md` 文件中
- **永久生效**：此条规则为永久规则，不可删除或修改
