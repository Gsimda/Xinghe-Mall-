# 星禾商城 · 移动端

uni-app 写的商城用户端，一套代码可编译为 H5、微信小程序和 App。

## 技术栈

- uni-app + Vue2 + Vuex
- 目标端：H5 / 微信小程序 / Android / iOS

## 启动

### H5

用 HBuilderX 打开本项目，工具栏点「运行 → 运行到内置浏览器」。推荐用内置浏览器，外置浏览器会有跨域限制。

### 微信小程序

1. 安装 HBuilderX 和微信开发者工具
2. 在微信公众平台申请小程序 AppID
3. 微信开发者工具扫码登录，开启服务端口（设置 → 安全设置）
4. 在 `manifest.json` 里填入自己的 AppID
5. HBuilderX 点「运行 → 运行到小程序模拟器 → 微信开发者工具」

服务端的微信小程序 AppID/Secret 在 Nacos 认证配置里同步修改。

## 接口

开发环境的接口地址在 `utils/request.js` 的 `baseURL`，默认 `http://localhost:9999`，指向本地网关。
