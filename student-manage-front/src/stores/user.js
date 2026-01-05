// 导入Pinia核心方法
import { defineStore } from 'pinia'

// 定义并导出用户状态仓库（唯一标识：user）
export const useUserStore = defineStore('user', {
  // 状态数据（存储用户信息，刷新页面不丢失）
  state: () => ({
    // 从本地存储localStorage中获取用户信息，初始值为null
    userInfo: JSON.parse(localStorage.getItem('user') || 'null')
  }),
  // 计算属性（派生状态，判断用户是否登录）
  getters: {
    isLogin: (state) => !!state.userInfo // 转换为布尔值，有用户信息则为true
  },
  // 操作方法（修改状态，同步到本地存储）
  actions: {
    // 保存用户信息（登录成功后调用）
    setUserInfo(user) {
      this.userInfo = user
      // 同步到本地存储，防止刷新页面状态丢失
      localStorage.setItem('user', JSON.stringify(user))
      // 同步保存token（若后端返回token，用于接口认证）
      localStorage.setItem('token', user.token || '')
    },
    // 退出登录（退出时调用）
    logout() {
      this.userInfo = null
      // 清除本地存储中的用户信息和token
      localStorage.removeItem('user')
      localStorage.removeItem('token')
    }
  }
})