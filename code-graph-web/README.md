# Code Graph Web

[![license](https://img.shields.io/github/license/pure-admin/vue-pure-admin.svg)](LICENSE)

## 介绍

code-graph-web 是基于 [vue-pure-admin](https://github.com/pure-admin/vue-pure-admin) 精简版构建的前端项目，专为代码图谱分析系统设计。

## 技术栈

- **框架**：Vue 3.5+ (Composition API)
- **构建工具**：Vite 7.x
- **UI 库**：Element Plus 2.x
- **状态管理**：Pinia 3.x
- **路由**：Vue Router 4.x
- **样式**：Tailwind CSS 4.x + SCSS
- **类型**：TypeScript 5.x
- **HTTP**：Axios
- **国际化**：Vue I18n (预留)
- **包管理**：pnpm 9.x

## 项目结构

```
code-graph-web/
├── build/                    # 构建配置
│   ├── cdn.ts               # CDN配置
│   ├── compress.ts           # 压缩配置
│   ├── info.ts              # 构建信息
│   ├── optimize.ts          # 依赖优化
│   ├── plugins.ts            # Vite插件配置
│   └── utils.ts             # 构建工具函数
├── mock/                     # Mock数据
│   ├── asyncRoutes.ts       # 动态路由模拟
│   ├── login.ts             # 登录接口模拟
│   └── refreshToken.ts      # Token刷新模拟
├── public/                   # 静态资源
│   ├── favicon.ico          # 网站图标
│   ├── logo.svg             # Logo
│   └── platform-config.json  # 平台配置
├── src/                      # 源代码
│   ├── api/                 # API接口
│   │   ├── routes.ts        # 路由接口
│   │   └── user.ts          # 用户接口
│   ├── assets/              # 资源文件
│   │   ├── iconfont/        # 字体图标
│   │   ├── login/           # 登录页素材
│   │   ├── status/           # 状态图片
│   │   ├── svg/              # SVG图标
│   │   └── table-bar/       # 表格工具栏图标
│   ├── components/           # 公共组件
│   │   ├── ReAuth/          # 权限组件
│   │   ├── ReCol/           # 布局组件
│   │   ├── ReDialog/        # 对话框组件
│   │   ├── ReIcon/          # 图标组件
│   │   ├── RePerms/         # 按钮权限组件
│   │   ├── RePureTableBar/  # 表格工具栏组件
│   │   ├── ReSegmented/     # 分段控制器组件
│   │   └── ReText/          # 文本组件
│   ├── config/               # 配置文件
│   ├── directives/           # 指令
│   │   ├── auth/            # 权限指令
│   │   ├── copy/            # 复制指令
│   │   ├── longpress/       # 长按指令
│   │   ├── optimize/        # 优化指令
│   │   ├── perms/           # 权限指令
│   │   └── ripple/          # 水波纹指令
│   ├── layout/              # 布局组件
│   │   ├── components/       # 布局子组件
│   │   │   ├── lay-content/ # 内容区
│   │   │   ├── lay-footer/  # 页脚
│   │   │   ├── lay-frame/   # 框架页
│   │   │   ├── lay-navbar/  # 导航栏
│   │   │   ├── lay-notice/  # 通知
│   │   │   ├── lay-panel/   # 侧边面板
│   │   │   ├── lay-search/  # 搜索
│   │   │   ├── lay-setting/ # 设置
│   │   │   ├── lay-sidebar/ # 侧边栏
│   │   │   └── lay-tag/     # 标签页
│   │   ├── hooks/           # 布局Hooks
│   │   ├── frame.vue        # 框架页
│   │   ├── index.vue        # 主布局
│   │   └── redirect.vue     # 重定向
│   ├── plugins/             # 插件配置
│   │   ├── echarts.ts       # ECharts配置
│   │   └── elementPlus.ts   # Element Plus配置
│   ├── router/              # 路由配置
│   │   ├── modules/         # 路由模块
│   │   │   ├── error.ts     # 错误路由
│   │   │   ├── home.ts      # 首页路由
│   │   │   └── remaining.ts # 基础路由
│   │   ├── index.ts         # 路由入口
│   │   └── utils.ts         # 路由工具
│   ├── store/               # 状态管理
│   │   ├── modules/         # Store模块
│   │   │   ├── app.ts       # 应用状态
│   │   │   ├── epTheme.ts   # 主题状态
│   │   │   ├── multiTags.ts # 多标签状态
│   │   │   ├── permission.ts # 权限状态
│   │   │   ├── settings.ts  # 设置状态
│   │   │   └── user.ts     # 用户状态
│   │   ├── index.ts         # Store入口
│   │   ├── types.ts         # 类型定义
│   │   └── utils.ts         # Store工具
│   ├── style/               # 样式文件
│   │   ├── dark.scss        # 暗色主题
│   │   ├── element-plus.scss # Element Plus样式覆盖
│   │   ├── index.scss       # 全局样式
│   │   ├── login.css        # 登录页样式
│   │   ├── reset.scss       # 重置样式
│   │   ├── sidebar.scss     # 侧边栏样式
│   │   ├── tailwind.css     # Tailwind入口
│   │   ├── theme.scss       # 主题变量
│   │   └── transition.scss  # 过渡动画
│   ├── utils/               # 工具函数
│   │   ├── http/            # HTTP请求封装
│   │   ├── localforage/     # 本地存储
│   │   ├── progress/         # 进度条
│   │   ├── auth.ts          # 认证工具
│   │   ├── message.ts        # 消息提示
│   │   ├── mitt.ts          # 事件总线
│   │   ├── tree.ts          # 树形结构工具
│   │   └── ...
│   ├── views/               # 页面视图
│   │   ├── error/           # 错误页面
│   │   │   ├── 403.vue      # 无权限
│   │   │   ├── 404.vue      # 未找到
│   │   │   └── 500.vue      # 服务器错误
│   │   ├── login/           # 登录页
│   │   │   ├── index.vue    # 登录主页面
│   │   │   └── utils/       # 登录页工具
│   │   ├── permission/      # 权限页面
│   │   │   ├── button/     # 按钮权限
│   │   │   └── page/       # 页面权限
│   │   └── welcome/         # 首页
│   ├── App.vue              # 根组件
│   └── main.ts              # 入口文件
├── types/                    # 类型声明
├── .env                      # 环境变量
├── .env.development          # 开发环境变量
├── .env.production           # 生产环境变量
├── .env.staging             # 预发环境变量
├── index.html               # HTML入口
├── package.json             # 项目配置
├── tsconfig.json            # TypeScript配置
├── vite.config.ts           # Vite配置
└── pnpm-lock.yaml          # 锁文件
```

## 开发规范

### 1. 组件命名规范

#### 1.1 组件文件命名
- **公共组件**：使用 `Re` 前缀 + 功能名称，如 `ReDialog`、`ReIcon`
- **业务组件**：使用 PascalCase，如 `UserList`、`OrderDetail`
- **页面组件**：使用 PascalCase，与路由路径对应

#### 1.2 组件结构
```vue
<script setup lang="ts">
// 1. 导入
import { ref, computed } from 'vue'
import { useRouter } from 'vue-router'

// 2. Props / Emits
interface Props {
  title: string
}
const props = withDefaults(defineProps<Props>(), {
  title: ''
})
const emit = defineEmits<{
  (e: 'update', value: string): void
}>()

// 3. 响应式数据
const loading = ref(false)
const count = ref(0)

// 4. 计算属性
const doubled = computed(() => count.value * 2)

// 5. 方法
function handleClick() {
  emit('update', 'new value')
}

// 6. 生命周期
import { onMounted } from 'vue'
onMounted(() => {
  // 初始化
})

// 7. 暴露给父组件（如有需要）
defineExpose({ handleClick })
</script>

<template>
  <div class="component-wrapper">
    <!-- 模板内容 -->
  </div>
</template>

<style scoped lang="scss">
/* 样式内容 */
</style>
```

### 2. API 接口规范

#### 2.1 接口文件位置
- 统一放在 `src/api/` 目录下
- 按模块拆分，如 `user.ts`、`permission.ts`、`project.ts`

#### 2.2 接口定义示例
```typescript
// src/api/user.ts
import { http } from '@/utils/http'

// 获取用户列表
export function getUserList(params: UserQueryParams) {
  return http.get('/api/users', { params })
}

// 获取用户详情
export function getUserById(id: number) {
  return http.get(`/api/users/${id}`)
}

// 创建用户
export function createUser(data: UserFormData) {
  return http.post('/api/users', data)
}

// 更新用户
export function updateUser(id: number, data: UserFormData) {
  return http.put(`/api/users/${id}`, data)
}

// 删除用户
export function deleteUser(id: number) {
  return http.delete(`/api/users/${id}`)
}
```

### 3. 路由配置规范

#### 3.1 路由文件结构
```typescript
// src/router/modules/xxx.ts
import type { RouteConfigsTable } from '@/router/utils'

const Layout = () => import('@/layout/index.vue')

export default {
  path: '/xxx',
  name: 'Xxx',
  component: Layout,
  meta: {
    title: '菜单名称',
    icon: 'ri/xxx-line',
    roles: ['admin', 'user'],
    order: 1
  },
  children: [
    {
      path: '/xxx/list',
      name: 'XxxList',
      component: () => import('@/views/xxx/index.vue'),
      meta: {
        title: '列表页',
        activeMenu: '/xxx/list'
      }
    }
  ]
} satisfies RouteConfigsTable
```

#### 3.2 路由 Meta 配置
| 属性 | 类型 | 说明 |
|------|------|------|
| title | string | 菜单标题 |
| icon | string | 菜单图标 |
| roles | string[] | 允许的角色 |
| order | number | 菜单排序 |
| activeMenu | string | 高亮的菜单路径 |
| keepAlive | boolean | 是否缓存页面 |
| showLink | boolean | 是否显示菜单 |
| showParent | boolean | 是否显示父菜单 |

### 4. 状态管理规范

#### 4.1 Store 模块划分
```typescript
// src/store/modules/xxx.ts
import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useXxxStore = defineStore('xxx', () => {
  // 状态
  const list = ref<XxxItem[]>([])
  const loading = ref(false)

  // 计算属性
  const total = computed(() => list.value.length)

  // 方法
  function setList(data: XxxItem[]) {
    list.value = data
  }

  function addItem(item: XxxItem) {
    list.value.push(item)
  }

  return {
    list,
    loading,
    total,
    setList,
    addItem
  }
})
```

### 5. 样式规范

#### 5.1 样式优先级
1. 使用 Tailwind CSS 工具类（推荐）
2. 使用全局 SCSS 变量和混入
3. 使用 Element Plus 主题变量
4. 避免使用行内样式

#### 5.2 响应式断点
```scss
// 移动端
@media screen and (max-width: 768px) { }

// 平板
@media screen and (min-width: 769px) and (max-width: 1024px) { }

// 桌面
@media screen and (min-width: 1025px) { }
```

### 6. 目录命名规范

- **组件目录**：PascalCase，如 `UserList/`
- **工具目录**：camelCase，如 `utils/`
- **视图目录**：PascalCase，如 `UserManagement/`
- **样式目录**：kebab-case，如 `element-plus/`

## 快速开始

### 环境要求
- Node.js >= 20.19.0
- pnpm >= 9.0.0

### 安装依赖
```bash
pnpm install
```

### 开发模式
```bash
pnpm dev
```

### 构建生产版本
```bash
pnpm build
```

### 预览生产版本
```bash
pnpm preview
```

### 代码检查
```bash
# ESLint
pnpm lint:eslint

# Prettier
pnpm lint:prettier

# Stylelint
pnpm lint:stylelint

# 全部检查
pnpm lint
```

### 类型检查
```bash
pnpm typecheck
```

## 环境变量

| 变量名 | 说明 | 默认值 |
|--------|------|--------|
| VITE_PORT | 开发服务器端口 | 8848 |
| VITE_PUBLIC_PATH | 公共路径 | / |
| VITE_ROUTER_HISTORY | 路由模式 | hash |
| VITE_CDN | 是否启用CDN | false |
| VITE_HIDE_HOME | 是否隐藏首页 | false |
| VITE_COMPRESSION | 压缩类型 | none |

## 浏览器支持

- Chrome >= 90
- Firefox >= 90
- Safari >= 14
- Edge >= 90

## 许可证

[MIT](./LICENSE)
