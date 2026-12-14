<template>
  <!-- 顶部导航栏 -->
  <div class="navbar-container">
    <!-- 导航栏左侧 -->
    <NavbarLeft />
    <!-- 导航栏右侧 -->
    <NavbarRight />
  </div>
</template>

<style lang="scss" scoped>
.navbar-container {
  @apply flex-x-between;

  position: relative;
  height: $navbar-height;
  background: var(--el-bg-color);

  /* 顶部金色品牌细线 */
  &::before {
    position: absolute;
    top: 0;
    left: 0;
    right: 0;
    height: 2px;
    content: "";
    background: linear-gradient(90deg, #0f2a43 0%, #d4a017 50%, #0f2a43 100%);
  }
}
</style>
