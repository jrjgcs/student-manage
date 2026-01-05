<template>
  <!-- 路由出口：所有业务页面都将在这里渲染，无需额外内容 -->
  <router-view />
</template>

<script setup>
// 空脚本块，仅作为路由出口的载体，无需添加任何代码
</script>

<style>
/* 全局样式重置，避免不同浏览器布局差异，防止页面塌陷 */
* {
  margin: 0;
  padding: 0;
  box-sizing: border-box;
}

html, body {
  height: 100%;
  /* 禁止横向滚动条 */
  overflow-x: hidden;
  /* 设置默认字体，提升页面可读性 */
  font-family: "Microsoft YaHei", "Helvetica Neue", sans-serif;
}

/* 给Vue挂载节点设置宽高，确保布局充满整个页面 */
#app {
  height: 100%;
  width: 100%;
}
</style>