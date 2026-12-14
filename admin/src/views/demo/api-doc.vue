<!-- 接口文档 -->
<template>
  <div class="app-container">
    <div class="api-doc-guide">
      <h2 class="guide-title">接口文档</h2>
      <p class="guide-desc">
        完整的接口说明已内置在项目的「项目文档」页面中，包含各模块的接口路径、请求参数与示例。
      </p>
      <el-button type="primary" @click="goDocs">前往项目文档</el-button>
    </div>
  </div>
</template>

<script setup lang="ts">
import { useRouter } from "vue-router";

const router = useRouter();

function goDocs() {
  router.push("/docs");
}
</script>

<style lang="scss" scoped>
.app-container {
  display: flex;
  align-items: center;
  justify-content: center;
  min-height: 60vh;
}

.api-doc-guide {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 16px;
  max-width: 480px;
  padding: 48px 40px;
  text-align: center;
  background: var(--el-bg-color, #fff);
  border-radius: 20px;
  box-shadow: 0 6px 32px rgba(15, 42, 67, 0.08);
}

.guide-title {
  margin: 0;
  font-size: 22px;
  font-weight: 600;
  color: var(--el-text-color-primary);
}

.guide-desc {
  margin: 0;
  font-size: 14px;
  line-height: 1.7;
  color: var(--el-text-color-secondary);
}
</style>
