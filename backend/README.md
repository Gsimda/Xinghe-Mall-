# 星禾商城 · 后端

基于 Spring Boot 3 和 Spring Cloud Alibaba 的电商微服务后端。

## 技术栈

- Java 17 / Spring Boot 3 / Spring Cloud Alibaba
- Spring Cloud Gateway：统一网关，路由转发与令牌中继
- Spring Authorization Server + JWT：认证授权
- Nacos：注册中心和配置中心
- MySQL 8 / Redis：存储与缓存
- MyBatis-Plus：数据访问
- Knife4j：接口文档

## 模块

```
backend/
├── xinghe-common/    公共模块（结果封装、安全、Redis、短信等）
├── xinghe-gateway/   网关，端口 9999
├── xinghe-auth/      认证授权中心
├── xinghe-system/    系统服务：用户、角色、菜单、字典、部门、文件
├── mall-ums/         会员服务
├── mall-pms/         商品服务
├── mall-oms/         订单服务
└── mall-sms/         营销服务
```

## 构建与启动

JDK 17，Maven 3.9.x。全量构建：

```bash
mvn clean install -DskipTests -T 1C
```

启动前先在 Nacos 导入 `docs/nacos/nacos_config.zip`，并初始化 `docs/sql/` 下的数据库脚本。启动命令加 `-Dfile.encoding=UTF-8` 避免中文配置乱码：

```bash
java -Dfile.encoding=UTF-8 -jar xinghe-gateway/target/xinghe-gateway.jar
java -Dfile.encoding=UTF-8 -jar xinghe-auth/target/xinghe-auth.jar
java -Dfile.encoding=UTF-8 -jar xinghe-system/system-boot/target/system-boot.jar
```

业务服务（ums/pms/oms/sms）按需启动。接口文档：`http://localhost:9999/doc.html`

## 接口前缀

- `/xinghe-auth/**` 认证相关
- `/xinghe-system/**` 系统管理相关

网关把请求按前缀转发到对应服务，并去掉前缀。

更多细节见项目根目录 `docs/开发文档.md`。
