<!-- 文件上传组件(单图+多图)示例 -->
<script setup lang="ts">
const singlePicUrl = ref("");
const multiPicUrls = ref<string[]>([]);
</script>
<template>
  <div class="app-container">
    <el-form>
      <el-form-item label="单图上传">
        <single-upload v-model="singlePicUrl" />
      </el-form-item>
      <el-form-item label="多图上传">
        <multi-upload v-model="multiPicUrls" />
      </el-form-item>
    </el-form>
  </div>
</template>
