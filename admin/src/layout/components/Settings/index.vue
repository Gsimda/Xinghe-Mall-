<template>
  <el-drawer v-model="settingsVisible" size="300" title="项目配置">
    <!-- 主题设置 -->
    <div class="settings-group">
      <p class="group-title">主题设置</p>
      <div class="settings-card">
        <div class="settings-row">
          <span class="row-label">深色模式</span>
          <el-switch
            v-model="isDark"
            :active-icon="Moon"
            :inactive-icon="Sunny"
            @change="changeTheme"
          />
        </div>
        <div class="settings-row">
          <span class="row-label">主题颜色</span>
          <ThemeColorPicker
            v-model="settingsStore.themeColor"
            @update:model-value="changeThemeColor"
          />
        </div>
      </div>
    </div>

    <!-- 界面设置 -->
    <div class="settings-group">
      <p class="group-title">界面设置</p>
      <div class="settings-card">
        <div class="settings-row">
          <span class="row-label">开启 Tags-View</span>
          <el-switch v-model="settingsStore.tagsView" />
        </div>
        <div class="settings-row">
          <span class="row-label">固定 Header</span>
          <el-switch v-model="settingsStore.fixedHeader" />
        </div>
        <div class="settings-row">
          <span class="row-label">侧边栏 Logo</span>
          <el-switch v-model="settingsStore.sidebarLogo" />
        </div>
        <div class="settings-row">
          <span class="row-label">开启水印</span>
          <el-switch v-model="settingsStore.watermarkEnabled" />
        </div>
      </div>
    </div>

    <!-- 导航设置 -->
    <div class="settings-group">
      <p class="group-title">导航设置</p>
      <div class="settings-card">
        <LayoutSelect
          v-model="settingsStore.layout"
          @update:model-value="changeLayout"
        />
      </div>
    </div>
  </el-drawer>
</template>

<script setup lang="ts">
import { useSettingsStore, usePermissionStore, useAppStore } from "@/store";
import { Sunny, Moon } from "@element-plus/icons-vue";
import { LayoutEnum } from "@/enums/LayoutEnum";
import { ThemeEnum } from "@/enums/ThemeEnum";

const route = useRoute();
const appStore = useAppStore();
const settingsStore = useSettingsStore();
const permissionStore = usePermissionStore();

const settingsVisible = computed({
  get() {
    return settingsStore.settingsVisible;
  },
  set() {
    settingsStore.settingsVisible = false;
  },
});

/**
 * 切换主题颜色
 */
function changeThemeColor(color: string) {
  settingsStore.changeThemeColor(color);
}

/**
 * 切换主题
 */
const isDark = ref<boolean>(settingsStore.theme === ThemeEnum.DARK);
const changeTheme = (val: any) => {
  isDark.value = val;
  settingsStore.changeTheme(isDark.value ? ThemeEnum.DARK : ThemeEnum.LIGHT);
};

/**
 * 切换布局
 */
function changeLayout(layout: string) {
  settingsStore.changeLayout(layout);
  if (layout === LayoutEnum.MIX) {
    route.name && againActiveTop(route.name as string);
  } else if (layout === LayoutEnum.TOP) {
    appStore.openSideBar();
  }
}

function againActiveTop(newVal: string) {
  const parent = findOutermostParent(permissionStore.routes, newVal);
  if (appStore.activeTopMenu !== parent.path) {
    appStore.activeTopMenu(parent.path);
  }
}

function findOutermostParent(tree: any[], findName: string) {
  let parentMap: any = {};

  function buildParentMap(node: any, parent: any) {
    parentMap[node.name] = parent;

    if (node.children) {
      for (let i = 0; i < node.children.length; i++) {
        buildParentMap(node.children[i], node);
      }
    }
  }

  for (let i = 0; i < tree.length; i++) {
    buildParentMap(tree[i], null);
  }

  let currentNode = parentMap[findName];
  while (currentNode) {
    if (!parentMap[currentNode.name]) {
      return currentNode;
    }
    currentNode = parentMap[currentNode.name];
  }

  return null;
}
</script>

<style lang="scss" scoped>
.settings-group {
  margin-bottom: 24px;

  .group-title {
    margin: 0 0 10px;
    padding: 0 6px;
    font-size: 13px;
    font-weight: 600;
    color: var(--el-text-color-secondary);
    letter-spacing: 0.5px;
  }
}

.settings-card {
  overflow: hidden;
  background: var(--el-fill-color-lighter, #f5f7fa);
  border-radius: 14px;
}

.settings-row {
  display: flex;
  align-items: center;
  justify-content: space-between;
  min-height: 48px;
  padding: 0 16px;

  & + .settings-row {
    border-top: 1px solid var(--el-border-color-lighter, #ebeef5);
  }

  .row-label {
    font-size: 14px;
    color: var(--el-text-color-primary);
  }
}
</style>
