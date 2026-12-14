# 星禾商城

前后端分离的商城系统，用于接单演示和二次开发。后端是 Spring Boot 3 + Spring Cloud Alibaba 微服务，管理端是 Vue3 + TypeScript + Element Plus，移动端用 uni-app 一套代码编译 H5 和小程序。

## 目录

```
demo-project/
├── backend/     Spring Boot 微服务后端（认证、网关、系统、会员、商品、订单、营销）
├── admin/       Vue3 管理后台，含动态权限路由和按钮级权限
├── frontend/    uni-app 移动端，H5 / 微信小程序
├── docs/        开发文档、部署文档、操作手册、API 文档
└── README.md
```

三个端的接口通过网关 `xinghe-gateway` 转发，认证走 OAuth2 + JWT，配置放在 Nacos。

## 环境

| 软件 | 版本 | 用途 |
|---|---|---|
| JDK | 17 | 后端编译运行 |
| Maven | 3.9.x | 后端构建 |
| MySQL | 8.0 | 业务数据存储 |
| Redis | 5.x / 7.x | 缓存、令牌 |
| Nacos | 2.2.x | 注册中心、配置中心 |
| Node.js | ≥18 | 前端构建 |
| pnpm | 8.x | 管理端依赖管理 |

中间件可以用 `backend/docs/docker/docker-compose.yml` 一键起，也可以按 `docs/部署文档.md` 用绿色版跑。

## 本地启动

**1. 起中间件**

```bash
cd backend/docs/docker
docker compose -f docker-compose.yml -p xinghe-mall up -d
```

如果是绿色版，直接启动 MySQL、Redis、Nacos 即可。

**2. 初始化数据库**

先执行 `backend/docs/sql/mysql8/database.sql` 建库，再导入同目录下的 `xinghe_system.sql`、`oauth2_server.sql`、`mall_*.sql`。MySQL 5.x 用 `backend/docs/sql/mysql5/` 下的脚本。

**3. 导入 Nacos 配置**

打开 `http://localhost:8848/nacos`（默认 nacos/nacos），在「配置管理 → 配置列表」导入 `backend/docs/nacos/nacos_config.zip`。配置里的 MySQL、Redis 连接默认指向本机，按需修改。

**4. 起后端服务**

按依赖顺序启动，IDEA 直接跑启动类，或用打包好的 jar：

```bash
java -Dfile.encoding=UTF-8 -jar xinghe-gateway/target/xinghe-gateway.jar
java -Dfile.encoding=UTF-8 -jar xinghe-auth/target/xinghe-auth.jar
java -Dfile.encoding=UTF-8 -jar xinghe-system/system-boot/target/system-boot.jar
```

其余业务服务按需启动。接口文档：`http://localhost:9999/doc.html`

**5. 起管理端**

```bash
cd admin
pnpm install
pnpm run dev
```

访问 `http://localhost:9527`，默认账号 `admin / 123456`。

**6. 起移动端**

用 HBuilderX 打开 `frontend/`，运行到内置浏览器。接口地址在 `frontend/utils/request.js`，默认指向 `http://localhost:9999`。

## 文档

- [部署文档](docs/部署文档.md)
- [开发文档](docs/开发文档.md)
- [操作手册](docs/操作手册.md)
- [API 文档](docs/API文档.md)

## 许可

各端保留原有的开源许可声明，见 `backend/LICENSE`、`admin/LICENSE`、`frontend/LICENSE`。
