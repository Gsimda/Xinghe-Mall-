<template>
  <div class="docs-container">
    <div class="docs-card">
      <!-- ① 顶部标题区 -->
      <div class="docs-hero">
        <div class="docs-hero-text">
          <h1 class="docs-title">星禾商城 · 开发文档</h1>
          <p class="docs-subtitle">
            前后端分离的微服务电商系统。这份文档写给接手维护与二次开发的你，覆盖架构、环境、启动与常见问题。
          </p>
        </div>
        <div class="docs-hero-badges">
          <span class="docs-badge docs-badge-primary">Spring Boot 3.2</span>
          <span class="docs-badge docs-badge-accent">Vue 3</span>
          <span class="docs-badge">微服务</span>
        </div>
      </div>

      <h2>项目概览</h2>
      <p>星禾商城采用前后端分离架构，后端拆分为多个微服务，前端分管理端与用户端两个独立应用：</p>
      <div class="tech-grid">
        <div class="tech-card">
          <div class="tech-card-head">
            <span class="tech-icon tech-icon-admin">管</span>
            <span class="tech-name">管理端（admin）</span>
          </div>
          <p class="tech-desc">运营后台，供运营与管理员使用</p>
          <p class="tech-stack">Vue3 · TypeScript · Element-Plus · Vite</p>
        </div>
        <div class="tech-card">
          <div class="tech-card-head">
            <span class="tech-icon tech-icon-front">客</span>
            <span class="tech-name">用户端（frontend）</span>
          </div>
          <p class="tech-desc">面向消费者的商城，多端发布</p>
          <p class="tech-stack">uni-app</p>
        </div>
        <div class="tech-card">
          <div class="tech-card-head">
            <span class="tech-icon tech-icon-back">服</span>
            <span class="tech-name">后端（backend）</span>
          </div>
          <p class="tech-desc">微服务接口，统一网关对外</p>
          <p class="tech-stack">Java 17 · Spring Boot 3 · Spring Cloud Alibaba</p>
        </div>
      </div>
      <p>核心能力：用户与权限（RBAC）、商品、订单、会员、营销、文件上传等。</p>

      <h2>技术架构</h2>
      <div class="arch-diagram">
        <svg viewBox="0 0 680 340" xmlns="http://www.w3.org/2000/svg" role="img" aria-label="技术架构分层图">
          <rect x="40" y="20" width="600" height="56" rx="8" fill="#f5f1e6" stroke="#d4a017" stroke-width="1.4"/>
          <text x="60" y="42" font-size="12" fill="#b88914" font-weight="600">接入层</text>
          <rect x="70" y="48" width="170" height="20" rx="6" fill="#0f2a43"/>
          <text x="155" y="62" font-size="12" fill="#fff" text-anchor="middle">管理端 (Vue3)</text>
          <rect x="360" y="48" width="170" height="20" rx="6" fill="#0f2a43"/>
          <text x="445" y="62" font-size="12" fill="#fff" text-anchor="middle">用户端 (uni-app)</text>

          <line x1="155" y1="76" x2="155" y2="104" stroke="#94a3b8" stroke-width="1.2"/>
          <line x1="445" y1="76" x2="445" y2="104" stroke="#94a3b8" stroke-width="1.2"/>

          <rect x="120" y="104" width="440" height="56" rx="8" fill="#f0fdf4" stroke="#10b981" stroke-width="1.4"/>
          <text x="140" y="126" font-size="12" fill="#10b981" font-weight="600">网关层</text>
          <rect x="150" y="132" width="380" height="20" rx="6" fill="#10b981"/>
          <text x="340" y="146" font-size="12" fill="#fff" text-anchor="middle">API 网关 gateway (:9999) · 统一鉴权 · 路由 · 限流</text>

          <line x1="340" y1="160" x2="340" y2="188" stroke="#94a3b8" stroke-width="1.2"/>

          <rect x="40" y="188" width="600" height="72" rx="8" fill="#faf5ff" stroke="#8b5cf6" stroke-width="1.4"/>
          <text x="60" y="210" font-size="12" fill="#8b5cf6" font-weight="600">微服务层</text>
          <rect x="52" y="218" width="88" height="26" rx="6" fill="#8b5cf6"/>
          <text x="96" y="235" font-size="12" fill="#fff" text-anchor="middle">auth 认证</text>
          <rect x="152" y="218" width="88" height="26" rx="6" fill="#8b5cf6"/>
          <text x="196" y="235" font-size="12" fill="#fff" text-anchor="middle">system 系统</text>
          <rect x="252" y="218" width="88" height="26" rx="6" fill="#8b5cf6"/>
          <text x="296" y="235" font-size="12" fill="#fff" text-anchor="middle">ums 会员</text>
          <rect x="352" y="218" width="88" height="26" rx="6" fill="#8b5cf6"/>
          <text x="396" y="235" font-size="12" fill="#fff" text-anchor="middle">pms 商品</text>
          <rect x="452" y="218" width="88" height="26" rx="6" fill="#8b5cf6"/>
          <text x="496" y="235" font-size="12" fill="#fff" text-anchor="middle">oms 订单</text>
          <rect x="552" y="218" width="76" height="26" rx="6" fill="#8b5cf6"/>
          <text x="590" y="235" font-size="12" fill="#fff" text-anchor="middle">sms 营销</text>

          <line x1="340" y1="260" x2="340" y2="286" stroke="#94a3b8" stroke-width="1.2"/>

          <rect x="40" y="286" width="600" height="42" rx="8" fill="#f8fafc" stroke="#94a3b8" stroke-width="1.2"/>
          <text x="60" y="306" font-size="12" fill="#64748b" font-weight="600">基础设施</text>
          <rect x="150" y="292" width="150" height="28" rx="6" fill="#64748b"/>
          <text x="225" y="310" font-size="12" fill="#fff" text-anchor="middle">Nacos 注册/配置中心</text>
          <rect x="320" y="292" width="130" height="28" rx="6" fill="#64748b"/>
          <text x="385" y="310" font-size="12" fill="#fff" text-anchor="middle">MySQL 数据存储</text>
          <rect x="470" y="292" width="130" height="28" rx="6" fill="#64748b"/>
          <text x="535" y="310" font-size="12" fill="#fff" text-anchor="middle">Redis 缓存/令牌</text>
        </svg>
      </div>

      <h2>环境要求</h2>
      <table>
        <thead>
          <tr><th>组件</th><th>版本</th><th>用途</th></tr>
        </thead>
        <tbody>
          <tr><td>JDK</td><td>17</td><td>后端运行环境</td></tr>
          <tr><td>Maven</td><td>3.9+</td><td>后端构建</td></tr>
          <tr><td>Node.js</td><td>18+</td><td>前端构建</td></tr>
          <tr><td>pnpm</td><td>8+</td><td>前端依赖管理</td></tr>
          <tr><td>MySQL</td><td>8.0</td><td>数据存储</td></tr>
          <tr><td>Redis</td><td>5.0+</td><td>缓存与令牌</td></tr>
          <tr><td>Nacos</td><td>2.2+</td><td>服务注册与配置中心</td></tr>
        </tbody>
      </table>

      <h2>快速启动</h2>
      <el-tabs v-model="activeTab" class="start-tabs">
        <el-tab-pane label="后端" name="backend">
          <ol class="step-list">
            <li>启动中间件：MySQL、Redis、Nacos（免安装绿色版，位于 <code>D:\env\</code>）</li>
            <li>导入数据库：执行 <code>backend/docs/sql/mysql8/</code> 下的建库脚本</li>
            <li>导入配置：把 <code>backend/docs/nacos/nacos_config.zip</code> 导入 Nacos 控制台</li>
            <li>编译：<code>cd backend &amp;&amp; mvn clean install -DskipTests -T 1C</code></li>
            <li>启动核心服务（务必加 <code>-Dfile.encoding=UTF-8</code>）：</li>
          </ol>
          <pre class="code-block">java -Dfile.encoding=UTF-8 -jar xinghe-gateway/target/xinghe-gateway.jar      # 网关 :9999
java -Dfile.encoding=UTF-8 -jar xinghe-auth/target/xinghe-auth.jar            # 认证 :9000
java -Dfile.encoding=UTF-8 -jar xinghe-system/system-boot/target/system-boot.jar  # 系统 :8800</pre>
          <p>商城服务（ums/pms/oms/sms）按需启动，jar 均已编译好。</p>
        </el-tab-pane>

        <el-tab-pane label="管理端" name="admin">
          <ol class="step-list">
            <li>安装依赖：<code>cd admin &amp;&amp; pnpm install</code></li>
            <li>启动：<code>pnpm run dev</code></li>
            <li>访问 <code>http://localhost:9527</code>，默认账号 <code>admin / 123456</code></li>
          </ol>
        </el-tab-pane>

        <el-tab-pane label="用户端" name="frontend">
          <ol class="step-list">
            <li>用 HBuilderX 打开 <code>frontend/</code> 目录</li>
            <li>接口地址在 <code>frontend/utils/request.js</code> 的 <code>baseURL</code>，默认 <code>http://localhost:9999</code></li>
            <li>工具栏「运行 → 运行到内置浏览器 / 小程序 / App」</li>
          </ol>
        </el-tab-pane>
      </el-tabs>

      <h2>目录结构</h2>
      <div class="tree-block">
        <pre class="code-block">星禾商城（demo-project）
├── backend/      # 后端微服务（gateway/auth/system/ums/pms/oms/sms）
├── admin/        # 管理端（Vue3）
├── frontend/     # 用户端（uni-app）
├── docs/         # 项目文档
└── README.md</pre>
      </div>

      <h2>接口说明</h2>
      <div class="api-grid">
        <div class="api-card">
          <span class="api-label">网关统一入口</span>
          <code>http://localhost:9999</code>
        </div>
        <div class="api-card">
          <span class="api-label">接口文档</span>
          <code>http://localhost:9999/doc.html</code>
        </div>
        <div class="api-card">
          <span class="api-label">认证方式</span>
          <span class="api-desc">OAuth2 + JWT，登录获取令牌后经请求头 <code>Authorization: Bearer &lt;token&gt;</code> 访问</span>
        </div>
      </div>

      <h2>常见问题</h2>
      <el-collapse class="faq-collapse">
        <el-collapse-item title="后端启动报中文乱码 / 解析错误" name="1">
          <p>启动命令需加 <code>-Dfile.encoding=UTF-8</code>，否则 YAML 解析会报 <code>MalformedInputException</code>。</p>
        </el-collapse-item>
        <el-collapse-item title="Redisson 连接 Redis 报 NOAUTH / AUTH 错误" name="2">
          <p>确认 Redis 已设密码且与后端一致：<code>redis.windows.conf</code> 中 <code>requirepass 123456</code>，并确认 Nacos 的 <code>xinghe-common.yaml</code> 已配置 <code>spring.data.redis.*</code> 映射。</p>
        </el-collapse-item>
        <el-collapse-item title="前端依赖安装报 build 脚本拦截" name="3">
          <p>执行 <code>pnpm approve-builds --all</code> 放行 esbuild 等构建脚本。</p>
        </el-collapse-item>
        <el-collapse-item title="接口返回 401" name="4">
          <p>属正常鉴权行为，需先登录获取令牌，再通过请求头 <code>Authorization: Bearer &lt;token&gt;</code> 访问。</p>
        </el-collapse-item>
        <el-collapse-item title="Nacos 启动崩溃（EXCEPTION_ILLEGAL_INSTRUCTION）" name="5">
          <p>JRaft 的 RocksDB 缓存损坏所致。备份后清空 <code>nacos/data/protocol/raft</code> 目录后重启，需显式指定 <code>JAVA_HOME</code> 并以 <code>startup.cmd -m standalone</code> 单机模式启动。</p>
        </el-collapse-item>
      </el-collapse>
    </div>
  </div>
</template>

<script setup lang="ts">
import { ref } from "vue";

defineOptions({ name: "Docs" });

const activeTab = ref("backend");
</script>

<style scoped>
.docs-container {
  min-height: 100%;
  padding: 20px;
  box-sizing: border-box;
  background: var(--el-bg-color-page, #f5f7fa);
}

.docs-card {
  max-width: 980px;
  margin: 0 auto;
  background: var(--el-bg-color, #fff);
  border-radius: 12px;
  box-shadow: 0 1px 4px rgba(0, 0, 0, 0.06);
  color: var(--el-text-color-primary, #303133);
  line-height: 1.8;
  font-size: 14px;
  overflow: hidden;
}

/* ① 顶部标题区（Hero） */
.docs-hero {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
  flex-wrap: wrap;
  padding: 36px 40px 32px;
  background: linear-gradient(135deg, #081c2e 0%, #0f2a43 55%, #16375a 100%);
  color: #fff;
}

.docs-hero-text {
  flex: 1 1 320px;
}

.docs-hero .docs-title {
  margin: 0 0 8px;
  font-size: 26px;
  font-weight: 700;
  color: #fff;
}

.docs-hero .docs-subtitle {
  margin: 0;
  color: rgba(255, 255, 255, 0.9);
  font-size: 14px;
  line-height: 1.7;
}

.docs-hero-badges {
  display: flex;
  gap: 8px;
  flex-wrap: wrap;
  flex-shrink: 0;
}

.docs-badge {
  padding: 4px 12px;
  border-radius: 999px;
  font-size: 12px;
  font-weight: 500;
  background: rgba(255, 255, 255, 0.18);
  border: 1px solid rgba(255, 255, 255, 0.35);
  color: #fff;
  white-space: nowrap;
}

.docs-badge-primary {
  background: rgba(255, 255, 255, 0.92);
  color: #0f2a43;
  border-color: transparent;
  font-weight: 600;
}

.docs-badge-accent {
  background: rgba(212, 160, 23, 0.9);
  border-color: transparent;
  font-weight: 600;
}

/* 正文区（Hero 之外的区域加内边距） */
.docs-card > :not(.docs-hero) {
  margin-left: 40px;
  margin-right: 40px;
}

/* ② 技术栈卡片 */
.tech-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  margin: 16px 0;
}

.tech-card {
  padding: 18px 20px;
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  border-radius: 10px;
  background: var(--el-bg-color, #fff);
  transition: box-shadow 0.2s, transform 0.2s;
}

.tech-card:hover {
  box-shadow: 0 6px 18px rgba(212, 160, 23, 0.16);
  transform: translateY(-2px);
}

.tech-card-head {
  display: flex;
  align-items: center;
  gap: 10px;
  margin-bottom: 10px;
}

.tech-icon {
  display: inline-flex;
  align-items: center;
  justify-content: center;
  width: 36px;
  height: 36px;
  border-radius: 8px;
  font-size: 15px;
  font-weight: 600;
  color: #fff;
  flex-shrink: 0;
}

.tech-icon-admin {
  background: linear-gradient(135deg, #0f2a43, #16375a);
}

.tech-icon-front {
  background: linear-gradient(135deg, #d4a017, #e8b53a);
}

.tech-icon-back {
  background: linear-gradient(135deg, #8b5cf6, #a78bfa);
}

.tech-name {
  font-size: 15px;
  font-weight: 600;
  color: var(--el-text-color-primary, #303133);
}

.tech-desc {
  margin: 0 0 6px;
  font-size: 13px;
  color: var(--el-text-color-secondary, #909399);
}

.tech-stack {
  margin: 0;
  font-size: 12px;
  color: var(--el-text-color-regular, #606266);
  line-height: 1.6;
}

/* ③ 技术架构图 */
.arch-diagram {
  margin: 16px 0;
  padding: 16px;
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  border-radius: 10px;
  background: var(--el-bg-color, #fff);
}

.arch-diagram svg {
  display: block;
  width: 100%;
  height: auto;
}

/* ④ 快速启动 Tabs */
.start-tabs {
  margin: 12px 0;
}

.step-list {
  margin: 8px 0;
}

.step-list li {
  margin: 6px 0;
}

/* ⑤ 接口说明卡片 */
.api-grid {
  display: grid;
  grid-template-columns: repeat(3, 1fr);
  gap: 16px;
  margin: 16px 0;
}

.api-card {
  padding: 16px;
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  border-radius: 10px;
  background: var(--el-bg-color, #fff);
}

.api-label {
  display: block;
  margin-bottom: 8px;
  font-size: 13px;
  font-weight: 600;
  color: var(--el-text-color-secondary, #909399);
}

.api-desc {
  font-size: 13px;
  color: var(--el-text-color-regular, #606266);
}

/* 目录结构 */
.tree-block {
  margin: 12px 0;
}

h2 {
  margin: 28px 0 12px;
  padding-bottom: 6px;
  font-size: 18px;
  border-bottom: 1px solid var(--el-border-color-lighter, #ebeef5);
}

h3 {
  margin: 18px 0 8px;
  font-size: 15px;
}

table {
  width: 100%;
  border-collapse: collapse;
  margin: 12px 0;
}

th,
td {
  padding: 8px 12px;
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  text-align: left;
}

th {
  background: var(--el-fill-color-light, #f5f7fa);
  font-weight: 600;
}

.code-block {
  margin: 10px 0;
  padding: 14px 16px;
  background: var(--el-fill-color-light, #f5f7fa);
  border: 1px solid var(--el-border-color-lighter, #ebeef5);
  border-radius: 6px;
  overflow-x: auto;
  font-family: "Consolas", "Monaco", monospace;
  font-size: 13px;
  line-height: 1.6;
}

code {
  padding: 1px 5px;
  background: var(--el-fill-color-light, #f5f7fa);
  border-radius: 3px;
  font-family: "Consolas", "Monaco", monospace;
  font-size: 13px;
}

ul,
ol {
  padding-left: 22px;
  margin: 8px 0;
}

/* ⑥ FAQ 折叠面板 */
.faq-collapse {
  margin: 12px 0 8px;
  border-top: none;
}

.faq-collapse :deep(.el-collapse-item__header) {
  font-size: 14px;
  font-weight: 500;
  color: var(--el-text-color-primary, #303133);
}

.faq-collapse :deep(.el-collapse-item__content) {
  font-size: 13px;
  color: var(--el-text-color-regular, #606266);
}
</style>
