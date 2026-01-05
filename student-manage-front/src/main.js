// 导入Vue核心方法
import { createApp, provide } from 'vue'
// 导入Element Plus UI库和样式
import ElementPlus from 'element-plus'
import 'element-plus/dist/index.css'
// 导入Element Plus所有图标
import * as ElementPlusIconsVue from '@element-plus/icons-vue'
// 导入根组件
import App from './App.vue'
// 导入路由配置
import router from './router'
// 导入Pinia状态管理
import { createPinia } from 'pinia'
// 导入封装后的axios工具
import axios from './utils/axios'

// 创建Vue应用实例
const app = createApp(App)

// 全局注册所有Element Plus图标（遍历所有图标组件）
for (const [key, component] of Object.entries(ElementPlusIconsVue)) {
  app.component(key, component)
}

// 安装所有插件（顺序无要求，确保全部挂载）
app.use(createPinia()) // 挂载Pinia
app.use(router) // 挂载路由
app.use(ElementPlus) // 挂载Element Plus

// 全局挂载axios（兼容两种Vue语法，方便组件内调用）
app.config.globalProperties.$axios = axios // 兼容选项式API（this.$axios）
app.provide('axios', axios) // 兼容<script setup>语法（inject('axios')）

// 将应用挂载到index.html中的#app节点（唯一挂载入口）
app.mount('#app')