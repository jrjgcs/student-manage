<template>
    <!-- 布局容器：充满整个页面 -->
    <div style="height: 100%; display: flex; flex-direction: column;">
      <!-- 顶部导航栏 -->
      <header style="height: 60px; background: #409EFF; color: white; line-height: 60px; padding: 0 20px; font-size: 18px; box-shadow: 0 2px 4px rgba(0,0,0,0.1);">
        学生管理系统
        <!-- 退出登录按钮 -->
        <el-button 
          style="float: right; margin-top: 12px;" 
          type="text" 
          text-color="white"
          @click="handleLogout"
        >
          <el-icon><Logout /></el-icon> 退出登录
        </el-button>
      </header>
      <!-- 主体内容区域（渲染子路由页面） -->
      <main style="flex: 1; padding: 20px; overflow-y: auto; background: #f5f5f5;">
        <router-view />
      </main>
    </div>
  </template>
  
  <script setup>
  // 导入Element Plus图标
  import { Logout } from '@element-plus/icons-vue'
  // 导入Element Plus消息提示
  import { ElMessage } from 'element-plus'
  // 导入Pinia用户仓库
  import { useUserStore } from '../stores/user'
  // 导入Vue Router
  import { useRouter } from 'vue-router'
  
  // 初始化实例
  const userStore = useUserStore()
  const router = useRouter()
  
  // 退出登录方法
  const handleLogout = () => {
    // 调用Pinia的退出登录方法，清除状态和本地存储
    userStore.logout()
    // 提示退出成功
    ElMessage.success('退出登录成功')
    // 跳转到登录页
    router.push('/login')
  }
  </script>