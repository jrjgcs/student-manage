<template>
    <!-- 登录页容器：居中布局 -->
    <div style="height: 100%; display: flex; justify-content: center; align-items: center; background: #f5f5f5;">
      <!-- 登录表单卡片 -->
      <div style="width: 400px; padding: 30px; background: white; border-radius: 8px; box-shadow: 0 2px 12px rgba(0,0,0,0.1);">
        <h2 style="text-align: center; margin-bottom: 30px; color: #409EFF;">学生管理系统 - 登录</h2>
        <!-- 登录表单 -->
        <el-form :model="loginForm" :rules="loginRules" ref="loginFormRef" label-width="80px">
          <el-form-item label="用户名" prop="username">
            <el-input v-model="loginForm.username" placeholder="请输入用户名" prefix-icon="User" />
          </el-form-item>
          <el-form-item label="密码" prop="password">
            <el-input v-model="loginForm.password" type="password" placeholder="请输入密码" prefix-icon="Lock" />
          </el-form-item>
          <el-form-item style="text-align: center;">
            <el-button type="primary" @click="handleLogin" style="width: 100%;">登录</el-button>
          </el-form-item>
        </el-form>
      </div>
    </div>
  </template>
  
  <script setup>
  // 导入Vue核心方法
  import { ref, reactive } from 'vue'
  // 导入Element Plus消息提示
  import { ElMessage } from 'element-plus'
  // 导入Vue Router
  import { useRouter, useRoute } from 'vue-router'
  // 导入Pinia用户仓库
  import { useUserStore } from '../../stores/user'
  // 导入全局挂载的axios（inject对应main.js的provide）
  import { inject } from 'vue'
  
  // 获取封装后的axios实例
  const $axios = inject('axios')
  
  // 初始化实例
  const userStore = useUserStore()
  const router = useRouter()
  const route = useRoute()
  
  // 表单相关配置
  const loginFormRef = ref(null) // 表单引用，用于校验
  const loginForm = reactive({ // 表单数据
    username: '',
    password: ''
  })
  const loginRules = reactive({ // 表单校验规则
    username: [{ required: true, message: '请输入用户名', trigger: 'blur' }],
    password: [{ required: true, message: '请输入密码', trigger: 'blur' }]
  })
  
  // 登录处理方法
  const handleLogin = async () => {
    // 表单前置校验，校验失败则终止
    if (!loginFormRef.value) return
    await loginFormRef.value.validate()
    
    try {
      // 调用后端登录接口（请求地址需和后端约定）
      const res = await $axios.post('/login', {
        username: loginForm.username,
        password: loginForm.password
      })
      
      // 登录成功：保存用户信息到Pinia
      userStore.setUserInfo(res.data)
      ElMessage.success('登录成功')
      
      // 跳转到之前想要访问的页面，默认跳转到用户管理页
      const redirect = route.query.redirect || '/user'
      router.push(redirect)
    } catch (error) {
      // 登录失败：打印错误日志（方便调试）
      console.error('登录失败：', error)
    }
  }
  </script>