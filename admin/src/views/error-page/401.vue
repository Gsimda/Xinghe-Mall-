<script lang="ts">
export default {
  name: "Page401",
};
</script>

<script setup lang="ts">
import { useRouter } from "vue-router";

const router = useRouter();

function goHome() {
  router.push("/dashboard");
}
</script>

<template>
  <div class="error-page">
    <div class="error-card">
      <div class="error-code">401</div>
      <div class="error-title">暂无访问权限</div>
      <div class="error-desc">
        抱歉，您没有权限访问该页面，如有疑问请联系系统管理员。
      </div>
      <el-button type="primary" size="large" round @click="goHome">
        返回首页
      </el-button>
    </div>
  </div>
</template>

<style lang="scss" scoped>
.error-page {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 100%;
  padding: 40px 24px;
  background: var(--el-bg-color-page, #f5f7fa);
}

.error-card {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 16px;
  padding: 64px 48px;
  text-align: center;
  background: var(--el-bg-color, #fff);
  border-radius: 20px;
  box-shadow: 0 6px 32px rgba(15, 42, 67, 0.08);
}

.error-code {
  font-size: 96px;
  font-weight: 800;
  line-height: 1;
  letter-spacing: 2px;
  background: linear-gradient(135deg, #0f2a43 0%, #d4a017 100%);
  -webkit-background-clip: text;
  background-clip: text;
  color: transparent;
}

.error-title {
  font-size: 22px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.error-desc {
  max-width: 360px;
  font-size: 14px;
  line-height: 1.7;
  color: var(--el-text-color-secondary);
}
</style>
