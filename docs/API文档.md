# API 文档

> 后端接口文档。启动网关后访问在线聚合文档：http://localhost:9999/doc.html （Knife4j）。

## 一、接口概览

后端为微服务架构，所有请求统一经网关（端口 9999）转发，路由前缀为服务名。

| 服务 | 前缀 | 说明 |
|---|---|---|
| 认证授权中心 | `/xinghe-auth/**` | 登录、登出、验证码、令牌 |
| 系统服务 | `/xinghe-system/**` | 用户、角色、菜单、字典、部门 |
| 会员服务 | `/mall-ums/**` | 会员、收货地址、收藏 |
| 商品服务 | `/mall-pms/**` | 商品、分类、品牌 |
| 订单服务 | `/mall-oms/**` | 订单、售后 |
| 营销服务 | `/mall-sms/**` | 优惠券、营销 |

## 二、认证方式

- 采用 OAuth2（Spring Authorization Server）+ JWT。
- 登录获取 access_token，后续请求携带 `Authorization: Bearer <token>`。
- 白名单接口（验证码、短信码）无需认证。

## 三、核心接口示例

### 1. 认证

```
# 获取图形验证码
GET  /xinghe-auth/api/v1/auth/captcha

# 密码登录
POST /xinghe-auth/oauth2/token
Content-Type: application/x-www-form-urlencoded
grant_type=password&username=admin&password=123456

# 登出
DELETE /xinghe-auth/api/v1/auth/logout
```

### 2. 系统管理（RBAC）

```
# 用户分页
GET  /xinghe-system/api/v1/users/page?pageNum=1&pageSize=10
# 角色列表
GET  /xinghe-system/api/v1/roles
# 菜单树
GET  /xinghe-system/api/v1/menus
# 部门树
GET  /xinghe-system/api/v1/depts
```

### 3. 商城（按需启动对应服务）

```
# 商品列表
GET  /mall-pms/api/v1/goods/page
# 商品详情
GET  /mall-pms/api/v1/goods/{id}
# 购物车
GET/POST/DELETE /mall-ums/api/v1/carts
# 订单创建
POST /mall-oms/api/v1/orders
# 优惠券
GET  /mall-sms/api/v1/coupons
```

## 四、在线文档查看方式

1. 启动网关后，浏览器访问 http://localhost:9999/doc.html
2. Knife4j 网关聚合模式已开启，可切换查看各微服务接口
3. 也可直接访问各服务的 swagger 地址（如认证服务 `/swagger-ui.html`）

> 注：接口入参出参以在线文档为准，本文仅列出概要与入口。
