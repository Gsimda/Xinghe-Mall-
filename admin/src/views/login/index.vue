<template>
  <div class="login-page">
    <!-- 顶部工具条 -->
    <div class="login-topbar">
      <el-switch
        v-model="isDark"
        inline-prompt
        :active-icon="Moon"
        :inactive-icon="Sunny"
        @change="toggleTheme"
      />
      <lang-select class="cursor-pointer" />
    </div>

    <!-- 左侧品牌区 -->
    <div class="login-brand">
      <div class="brand-inner">
        <div class="brand-logo">
          <img :src="logo" alt="星禾商城" />
        </div>
        <h1 class="brand-title">{{ defaultSettings.title }}</h1>
        <p class="brand-slogan">让每一次购物，都像收下一片星光</p>
        <div class="brand-points">
          <div class="brand-point">
            <span class="point-dot"></span>微服务架构，稳定可扩展
          </div>
          <div class="brand-point">
            <span class="point-dot"></span>前后端分离，多端一致体验
          </div>
          <div class="brand-point">
            <span class="point-dot"></span>安全鉴权，数据可靠可信
          </div>
        </div>
      </div>
      <div class="brand-deco brand-deco-1"></div>
      <div class="brand-deco brand-deco-2"></div>
    </div>

    <!-- 右侧表单区 -->
    <div class="login-panel">
      <div class="login-form-wrap">
        <div class="form-head">
          <h2 class="form-title">欢迎回来</h2>
          <p class="form-sub">登录星禾商城管理平台</p>
        </div>

        <el-form
          ref="loginFormRef"
          :model="loginData"
          :rules="loginRules"
          class="login-form"
        >
          <!-- 用户名 -->
          <el-form-item prop="username">
            <div class="input-wrap">
              <el-icon class="input-icon"><User /></el-icon>
              <el-input
                ref="username"
                v-model="loginData.username"
                :placeholder="$t('login.username')"
                name="username"
                size="large"
              />
            </div>
          </el-form-item>

          <!-- 密码 -->
          <el-tooltip
            :visible="isCapslock"
            content="Caps lock is On"
            placement="right"
          >
            <el-form-item prop="password">
              <div class="input-wrap">
                <el-icon class="input-icon"><Lock /></el-icon>
                <el-input
                  v-model="loginData.password"
                  :placeholder="$t('login.password')"
                  type="password"
                  name="password"
                  @keyup="checkCapslock"
                  @keyup.enter="handleLogin"
                  size="large"
                  show-password
                />
              </div>
            </el-form-item>
          </el-tooltip>

          <!-- 验证码 -->
          <el-form-item prop="captchaCode">
            <div class="input-wrap">
              <el-icon class="input-icon"><Key /></el-icon>
              <el-input
                v-model="loginData.captchaCode"
                auto-complete="off"
                size="large"
                class="captcha-input"
                :placeholder="$t('login.captchaCode')"
                @keyup.enter="handleLogin"
              />
              <el-image
                @click="getCaptcha"
                :src="captchaBase64"
                class="captcha-img"
              />
            </div>
          </el-form-item>

          <!-- 登录按钮 -->
          <el-button
            :loading="loading"
            type="primary"
            size="large"
            class="login-btn"
            @click.prevent="handleLogin"
            >{{ $t("login.login") }}
          </el-button>
        </el-form>

        <div class="form-footer">
          <span>{{ $t("login.username") }}: admin</span>
          <span class="dot">·</span>
          <span>{{ $t("login.password") }}: 123456</span>
        </div>
      </div>
    </div>

    <!-- 版权 -->
    <div class="login-copyright" v-show="icpVisible">
      Copyright © 2026 星禾商城 版权所有
    </div>
  </div>
</template>

<script setup lang="ts">
import { useSettingsStore, useUserStore, useAppStore } from "@/store";
import { getCaptchaApi } from "@/api/auth";
import { LoginData } from "@/api/auth/types";
import { Sunny, Moon, User, Lock, Key } from "@element-plus/icons-vue";
import { LocationQuery, LocationQueryValue, useRoute } from "vue-router";
import router from "@/router";
import defaultSettings from "@/settings";
import { ThemeEnum } from "@/enums/ThemeEnum";

// Stores
const userStore = useUserStore();
const settingsStore = useSettingsStore();
const appStore = useAppStore();

// logo
const logo = ref(new URL(`../../assets/logo.svg`, import.meta.url).href);

// Internationalization
const { t } = useI18n();

// Reactive states
const isDark = ref(settingsStore.theme === ThemeEnum.DARK);
const icpVisible = ref(true);
const loading = ref(false); // 按钮loading
const isCapslock = ref(false); // 是否大写锁定
const captchaBase64 = ref(); // 验证码图片Base64字符串
const loginFormRef = ref(ElForm); // 登录表单ref
const { height } = useWindowSize();

const loginData = ref<LoginData>({
  username: "admin",
  password: "123456",
});

const loginRules = computed(() => {
  const prefix = appStore.language === "en" ? "Please enter " : "请输入";
  return {
    username: [
      {
        required: true,
        trigger: "blur",
        message: `${prefix}${t("login.username")}`,
      },
    ],
    password: [
      {
        required: true,
        trigger: "blur",
        validator: (rule: any, value: any, callback: any) => {
          if (value.length < 6) {
            callback(new Error("The password can not be less than 6 digits"));
          } else {
            callback();
          }
        },
        message: `${prefix}${t("login.password")}`,
      },
    ],
    captchaCode: [
      {
        required: true,
        trigger: "blur",
        message: `${prefix}${t("login.captchaCode")}`,
      },
    ],
  };
});

/**
 * 获取验证码
 */
function getCaptcha() {
  getCaptchaApi().then(({ data }) => {
    loginData.value.captchaId = data.captchaId;
    captchaBase64.value = data.captchaBase64;
  });
}

/**
 * 登录
 */
const route = useRoute();
function handleLogin() {
  loginFormRef.value.validate((valid: boolean) => {
    if (valid) {
      loading.value = true;
      userStore
        .login(loginData.value)
        .then(() => {
          const query: LocationQuery = route.query;
          const redirect = (query.redirect as LocationQueryValue) ?? "/";
          const otherQueryParams = Object.keys(query).reduce(
            (acc: any, cur: string) => {
              if (cur !== "redirect") {
                acc[cur] = query[cur];
              }
              return acc;
            },
            {}
          );

          router.push({ path: redirect, query: otherQueryParams });
        })
        .catch(() => {
          getCaptcha();
        })
        .finally(() => {
          loading.value = false;
        });
    }
  });
}

/**
 * 主题切换
 */

const toggleTheme = () => {
  const newTheme =
    settingsStore.theme === ThemeEnum.DARK ? ThemeEnum.LIGHT : ThemeEnum.DARK;
  settingsStore.changeTheme(newTheme);
};
/**
 * 根据屏幕宽度切换设备模式
 */

watchEffect(() => {
  if (height.value < 600) {
    icpVisible.value = false;
  } else {
    icpVisible.value = true;
  }
});

/**
 * 检查输入大小写
 */
function checkCapslock(e: any) {
  isCapslock.value = e.getModifierState("CapsLock");
}

onMounted(() => {
  getCaptcha();
});
</script>

<style lang="scss" scoped>
.login-page {
  position: relative;
  display: flex;
  width: 100%;
  height: 100%;
  overflow: hidden;
  background: var(--el-bg-color, #fff);
}

/* 顶部工具条 */
.login-topbar {
  position: absolute;
  top: 20px;
  right: 28px;
  z-index: 10;
  display: flex;
  align-items: center;
  gap: 16px;
}

/* 左侧品牌区 */
.login-brand {
  position: relative;
  flex: 0 0 52%;
  display: flex;
  align-items: center;
  justify-content: center;
  overflow: hidden;
  background: linear-gradient(150deg, #081c2e 0%, #0f2a43 45%, #16375a 100%);
  color: #fff;
}

.brand-inner {
  position: relative;
  z-index: 2;
  padding: 40px 56px;
  max-width: 460px;
}

.brand-logo {
  width: 64px;
  height: 64px;
  margin-bottom: 24px;

  img {
    width: 100%;
    height: 100%;
    display: block;
  }
}

.brand-title {
  margin: 0 0 12px;
  font-size: 40px;
  font-weight: 700;
  letter-spacing: 2px;
  color: #fff;
}

.brand-slogan {
  margin: 0 0 40px;
  font-size: 16px;
  color: rgba(255, 255, 255, 0.85);
  letter-spacing: 1px;
}

.brand-points {
  display: flex;
  flex-direction: column;
  gap: 18px;
}

.brand-point {
  display: flex;
  align-items: center;
  gap: 12px;
  font-size: 14px;
  color: rgba(255, 255, 255, 0.9);

  .point-dot {
    width: 8px;
    height: 8px;
    border-radius: 50%;
    background: #ffd54f;
    flex-shrink: 0;
    box-shadow: 0 0 8px rgba(255, 213, 79, 0.7);
  }
}

/* 装饰圆 */
.brand-deco {
  position: absolute;
  border-radius: 50%;
  background: rgba(255, 255, 255, 0.06);
}

.brand-deco-1 {
  width: 360px;
  height: 360px;
  right: -120px;
  bottom: -120px;
}

.brand-deco-2 {
  width: 220px;
  height: 220px;
  left: -80px;
  top: -60px;
}

/* 右侧表单区 */
.login-panel {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 40px;
}

.login-form-wrap {
  width: 100%;
  max-width: 380px;
}

.form-head {
  margin-bottom: 32px;
}

.form-title {
  margin: 0 0 8px;
  font-size: 28px;
  font-weight: 700;
  color: var(--el-text-color-primary, #303133);
}

.form-sub {
  margin: 0;
  font-size: 14px;
  color: var(--el-text-color-secondary, #909399);
}

.login-form {
  .el-form-item {
    margin-bottom: 22px;
  }
}

.input-wrap {
  display: flex;
  align-items: center;
  width: 100%;
  border: 1px solid var(--el-border-color, #dcdfe6);
  border-radius: 8px;
  background: var(--el-bg-color, #fff);
  transition: border-color 0.2s, box-shadow 0.2s;

  &:focus-within {
    border-color: #d4a017;
    box-shadow: 0 0 0 3px rgba(212, 160, 23, 0.15);
  }

  .input-icon {
    margin-left: 14px;
    color: var(--el-text-color-secondary, #909399);
    font-size: 16px;
    flex-shrink: 0;
  }

  :deep(.el-input__wrapper) {
    padding: 0 14px 0 12px;
    background-color: transparent;
    box-shadow: none;
    height: 48px;

    &.is-focus,
    &:hover {
      box-shadow: none;
    }
  }

  :deep(input) {
    height: 48px;
    line-height: 48px;

    &:-webkit-autofill {
      transition: background-color 1000s ease-in-out 0s;
    }
  }

  .captcha-input {
    flex: 1;
  }

  .captcha-img {
    width: 110px;
    height: 46px;
    margin: 1px 1px 1px 0;
    border-radius: 0 6px 6px 0;
    cursor: pointer;
    flex-shrink: 0;
  }
}

.login-btn {
  width: 100%;
  height: 48px;
  margin-top: 8px;
  border-radius: 8px;
  font-size: 16px;
  letter-spacing: 4px;
  background: linear-gradient(135deg, #d4a017, #e8b53a);
  border: none;

  &:hover {
    background: linear-gradient(135deg, #b88914, #d4a017);
  }
}

.form-footer {
  margin-top: 28px;
  text-align: center;
  font-size: 13px;
  color: var(--el-text-color-secondary, #909399);

  .dot {
    margin: 0 8px;
  }
}

/* 版权 */
.login-copyright {
  position: absolute;
  bottom: 16px;
  left: 0;
  right: 0;
  z-index: 5;
  text-align: center;
  font-size: 12px;
  color: var(--el-text-color-secondary, #909399);
}

/* 响应式 */
@media (max-width: 768px) {
  .login-brand {
    display: none;
  }

  .login-panel {
    padding: 24px;
  }
}
</style>
