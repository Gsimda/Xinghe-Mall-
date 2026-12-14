<template>
  <div class="dashboard-container">
    <!-- 顶部 Hero 横幅 -->
    <div class="dashboard-hero">
      <div class="hero-left">
        <div class="hero-avatar" @click="openAvatarDialog">
          <img
            v-if="userStore.user.avatar && !avatarError"
            :src="userStore.user.avatar"
            class="avatar-img"
            @error="avatarError = true"
          />
          <div v-else class="avatar-placeholder">
            <el-icon><User /></el-icon>
          </div>
          <div class="avatar-overlay">
            <el-icon><Camera /></el-icon>
          </div>
        </div>
        <div class="hero-text">
          <h1 class="hero-greeting">{{ greetings }}</h1>
          <p class="hero-sub">欢迎回到星禾商城管理平台，这里是今天的运营概览。</p>
        </div>
      </div>
      <div class="hero-stats">
        <div class="hero-stat">
          <span class="hero-stat-value">99</span>
          <span class="hero-stat-label">消息</span>
        </div>
        <div class="hero-stat">
          <span class="hero-stat-value">50</span>
          <span class="hero-stat-label">待办</span>
        </div>
        <div class="hero-stat">
          <span class="hero-stat-value">10</span>
          <span class="hero-stat-label">项目</span>
        </div>
      </div>
    </div>

    <!-- 数据卡片 -->
    <el-row :gutter="16" class="kpi-row">
      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="kpi-card">
          <div class="kpi-head">
            <span class="kpi-label">访客数</span>
            <el-tag type="success" effect="light" round>日</el-tag>
          </div>
          <div class="kpi-value">{{ Math.round(visitCountOutput) }}</div>
          <div class="kpi-foot">
            <span>总访客数</span>
            <span class="kpi-total">{{ Math.round(visitCountOutput * 15) }}</span>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="kpi-card">
          <div class="kpi-head">
            <span class="kpi-label">IP 数</span>
            <el-tag type="success" effect="light" round>日</el-tag>
          </div>
          <div class="kpi-value">{{ Math.round(dauCountOutput) }}</div>
          <div class="kpi-foot">
            <span>总 IP 数</span>
            <span class="kpi-total">{{ Math.round(dauCountOutput) }}</span>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="kpi-card">
          <div class="kpi-head">
            <span class="kpi-label">销售额</span>
            <el-tag effect="light" round>月</el-tag>
          </div>
          <div class="kpi-value">¥{{ Math.round(amountOutput) }}</div>
          <div class="kpi-foot">
            <span>总销售额</span>
            <span class="kpi-total">¥{{ Math.round(amountOutput * 15) }}</span>
          </div>
        </el-card>
      </el-col>

      <el-col :xs="24" :sm="12" :lg="6">
        <el-card shadow="never" class="kpi-card">
          <div class="kpi-head">
            <span class="kpi-label">订单量</span>
            <el-tag type="danger" effect="light" round>季</el-tag>
          </div>
          <div class="kpi-value">{{ Math.round(orderCountOutput) }}</div>
          <div class="kpi-foot">
            <span>总订单量</span>
            <span class="kpi-total">{{ Math.round(orderCountOutput * 15) }}</span>
          </div>
        </el-card>
      </el-col>
    </el-row>

    <!-- Echarts 图表 -->
    <el-row :gutter="16" class="chart-row">
      <el-col :sm="24" :lg="8" class="chart-col">
        <BarChart id="barChart" height="380px" width="100%" />
      </el-col>
      <el-col :xs="24" :sm="12" :lg="8" class="chart-col">
        <PieChart id="pieChart" height="380px" width="100%" />
      </el-col>
      <el-col :xs="24" :sm="12" :lg="8" class="chart-col">
        <RadarChart id="radarChart" height="380px" width="100%" />
      </el-col>
    </el-row>

    <!-- 更换头像对话框 -->
    <el-dialog
      v-model="avatarDialogVisible"
      title="更换头像"
      width="420px"
      align-center
    >
      <div class="avatar-dialog-body">
        <div class="avatar-preview">
          <img
            v-if="userStore.user.avatar && !avatarError"
            :src="userStore.user.avatar"
            class="avatar-preview-img"
            @error="avatarError = true"
          />
          <div v-else class="avatar-preview-placeholder">
            <el-icon :size="40"><User /></el-icon>
          </div>
        </div>

        <el-upload
          class="avatar-uploader"
          :show-file-list="false"
          :before-upload="handleBeforeAvatarUpload"
          :http-request="handleAvatarUpload"
          accept="image/*"
        >
          <el-button type="primary" :loading="uploading">
            选择本地图片
          </el-button>
        </el-upload>
        <p class="upload-tip">支持 JPG / PNG，大小不超过 2MB</p>
      </div>
    </el-dialog>
  </div>
</template>

<script setup lang="ts">
defineOptions({
  name: "Dashboard",
  inheritAttrs: false,
});

import { useUserStore } from "@/store/modules/user";
import { useTransition, TransitionPresets } from "@vueuse/core";
import { User, Camera } from "@element-plus/icons-vue";
import { UploadRawFile, UploadRequestOptions } from "element-plus";
import { uploadCurrentUserAvatar } from "@/api/system/user";

const userStore = useUserStore();
const date: Date = new Date();

const greetings = computed(() => {
  const hours = date.getHours();
  if (hours >= 6 && hours < 12) {
    return "上午好，" + useUserStore().user.nickname + "！";
  } else if (hours >= 12 && hours < 18) {
    return "下午好，" + useUserStore().user.nickname + "！";
  } else if (hours >= 18 && hours < 24) {
    return "晚上好，" + useUserStore().user.nickname + "！";
  } else {
    return "夜深了，" + useUserStore().user.nickname + "，注意休息！";
  }
});

const duration = 5000;

// 销售额
const amount = ref(0);
const amountOutput = useTransition(amount, {
  duration: duration,
  transition: TransitionPresets.easeOutExpo,
});
amount.value = 128600;

// 访客数
const visitCount = ref(0);
const visitCountOutput = useTransition(visitCount, {
  duration: duration,
  transition: TransitionPresets.easeOutExpo,
});
visitCount.value = 1280;

// IP数
const dauCount = ref(0);
const dauCountOutput = useTransition(dauCount, {
  duration: duration,
  transition: TransitionPresets.easeOutExpo,
});
dauCount.value = 860;

// 订单量
const orderCount = ref(0);
const orderCountOutput = useTransition(orderCount, {
  duration: duration,
  transition: TransitionPresets.easeOutExpo,
});
orderCount.value = 356;

// 头像相关
const avatarDialogVisible = ref(false);
const avatarError = ref(false);
const uploading = ref(false);

function openAvatarDialog() {
  avatarDialogVisible.value = true;
}

function handleBeforeAvatarUpload(file: UploadRawFile) {
  const isImage = file.type.startsWith("image/");
  if (!isImage) {
    ElMessage.warning("请选择图片文件");
    return false;
  }
  if (file.size > 2 * 1024 * 1024) {
    ElMessage.warning("图片大小不能超过 2MB");
    return false;
  }
  return true;
}

async function handleAvatarUpload(options: UploadRequestOptions) {
  uploading.value = true;
  try {
    const { data: url } = await uploadCurrentUserAvatar(options.file);
    userStore.user.avatar = url;
    avatarError.value = false;
    avatarDialogVisible.value = false;
    ElMessage.success("头像更新成功");
  } catch (e) {
    ElMessage.error("头像上传失败，请重试");
  } finally {
    uploading.value = false;
  }
}
</script>

<style lang="scss" scoped>
.dashboard-container {
  position: relative;
  padding: 24px;
}

/* 顶部 Hero 横幅（藏青金主题） */
.dashboard-hero {
  display: flex;
  align-items: center;
  justify-content: space-between;
  gap: 24px;
  flex-wrap: wrap;
  padding: 32px 36px;
  margin-bottom: 20px;
  border-radius: 20px;
  background: linear-gradient(135deg, #081c2e 0%, #0f2a43 55%, #16375a 100%);
  color: #fff;

  .hero-left {
    display: flex;
    align-items: center;
    gap: 20px;
    flex: 1 1 300px;
  }

  .hero-greeting {
    margin: 0 0 8px;
    font-size: 26px;
    font-weight: 700;
    letter-spacing: 0.5px;
  }

  .hero-sub {
    margin: 0;
    font-size: 14px;
    color: rgba(255, 255, 255, 0.75);
  }

  .hero-stats {
    display: flex;
    gap: 32px;
    flex-shrink: 0;
  }

  .hero-stat {
    display: flex;
    flex-direction: column;
    align-items: center;
    gap: 4px;
  }

  .hero-stat-value {
    font-size: 28px;
    font-weight: 700;
    color: #d4a017;
  }

  .hero-stat-label {
    font-size: 12px;
    color: rgba(255, 255, 255, 0.75);
  }
}

/* 头像 */
.hero-avatar {
  position: relative;
  width: 64px;
  height: 64px;
  flex-shrink: 0;
  cursor: pointer;
  border-radius: 50%;
  overflow: visible;

  .avatar-img,
  .avatar-placeholder {
    width: 64px;
    height: 64px;
    border-radius: 50%;
    overflow: hidden;
    border: 2px solid rgba(255, 255, 255, 0.4);
  }

  .avatar-img {
    display: block;
    object-fit: cover;
  }

  .avatar-placeholder {
    display: flex;
    align-items: center;
    justify-content: center;
    font-size: 28px;
    color: #d4a017;
    background: rgba(255, 255, 255, 0.12);
  }

  .avatar-overlay {
    position: absolute;
    right: -2px;
    bottom: -2px;
    display: flex;
    align-items: center;
    justify-content: center;
    width: 22px;
    height: 22px;
    border-radius: 50%;
    color: #fff;
    background: #d4a017;
    border: 2px solid #0f2a43;
    transition: transform 0.2s;
  }

  &:hover .avatar-overlay {
    transform: scale(1.15);
  }
}

/* KPI 数据卡片 */
.kpi-row {
  margin-bottom: 20px;
}

.kpi-card {
  :deep(.el-card__body) {
    padding: 20px 22px;
  }
}

.kpi-head {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-bottom: 16px;
}

.kpi-label {
  font-size: 13px;
  color: var(--el-text-color-secondary);
}

.kpi-value {
  font-size: 32px;
  font-weight: 700;
  letter-spacing: -0.5px;
  color: var(--el-text-color-primary);
}

.kpi-foot {
  display: flex;
  align-items: center;
  justify-content: space-between;
  margin-top: 16px;
  padding-top: 12px;
  font-size: 12px;
  color: var(--el-text-color-secondary);
  border-top: 1px solid var(--el-border-color-lighter, #ebeef5);
}

.kpi-total {
  font-weight: 600;
  color: var(--el-text-color-regular);
}

/* 图表区域 */
.chart-col {
  margin-bottom: 16px;
}

/* 更换头像对话框 */
.avatar-dialog-body {
  display: flex;
  flex-direction: column;
  align-items: center;
  gap: 20px;
  padding: 8px 0 4px;
}

.avatar-preview {
  .avatar-preview-img,
  .avatar-preview-placeholder {
    width: 96px;
    height: 96px;
    border-radius: 50%;
    overflow: hidden;
  }

  .avatar-preview-img {
    display: block;
    object-fit: cover;
  }

  .avatar-preview-placeholder {
    display: flex;
    align-items: center;
    justify-content: center;
    color: #c0c4cc;
    background: var(--el-fill-color-light);
  }
}

.avatar-uploader {
  :deep(.el-upload) {
    display: flex;
    justify-content: center;
  }
}

.upload-tip {
  margin: 0;
  font-size: 12px;
  color: var(--el-text-color-secondary);
}
</style>
