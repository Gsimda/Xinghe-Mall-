# 星禾商城 · 管理后台

Vue3 + TypeScript + Element Plus 写的商城管理端，配合后端微服务使用。支持动态权限路由、按钮级权限、主题配置和常用业务页面的增删改查。

## 技术栈

| 技术 | 版本 | 说明 |
|---|---|---|
| Vue | 3.x | 组合式 API |
| TypeScript | 5.x | 类型约束 |
| Vite | 4.x | 构建工具 |
| Element Plus | 2.x | UI 组件库 |
| Pinia | 2.x | 状态管理 |
| Vue Router | 4.x | 路由，含动态路由 |
| pnpm | 8.x | 包管理 |

## 启动

```bash
pnpm install
pnpm run dev
```

开发服务器默认跑在 `http://localhost:9527`，后端接口地址在 `.env.development` 的 `VITE_APP_API_URL`（默认 `http://localhost:9999`）。

生产构建：

```bash
pnpm run build:prod
```

产物在 `dist/` 目录，部署时指到该目录即可。

## 主要目录

```
src/
├── api/            接口封装，按业务模块分目录
├── components/     通用组件
├── layout/         布局：侧边栏、顶栏、标签页、设置面板
├── router/         路由，含静态路由和动态路由
├── store/          Pinia 状态
├── styles/         全局样式与主题变量
└── views/          页面：登录、仪表盘、系统管理、商城业务等
```

## 权限

登录后会拉取用户菜单，由 `src/router` 动态挂载路由。菜单数据来自后端 `sys_menu` 表，按钮级权限通过指令控制。

默认账号：`admin / 123456`。
