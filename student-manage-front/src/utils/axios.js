// 导入axios核心库
import axios from 'axios'
// 导入Element Plus消息提示组件，用于统一报错提示
import { ElMessage } from 'element-plus'

// 创建axios实例（配置全局默认参数）
const service = axios.create({
    // 格式：http://localhost:8080/上下文路径/接口统一前缀
    baseURL: 'http://localhost:8080/student_manage_backend2_war_exploded', 
    timeout: 5000,
    headers: {
      'Content-Type': 'application/json;charset=utf-8'
    }
  })

// 请求拦截器：请求发送前的处理（如添加token认证）
service.interceptors.request.use(
  (config) => {
    // 从本地存储中获取token，添加到请求头（后端用于接口认证）
    const token = localStorage.getItem('token')
    if (token) {
      config.headers['Authorization'] = token // 自定义请求头，需和后端约定
    }
    return config
  },
  (error) => {
    // 请求失败时，统一提示错误信息
    ElMessage.error('请求异常：' + error.message)
    return Promise.reject(error)
  }
)

// 响应拦截器：接口返回后的处理（如统一处理错误状态码）
service.interceptors.response.use(
  (response) => {
    // 提取后端返回的核心数据
    const res = response.data
    // 401状态码：未登录/登录过期，跳转登录页
    if (res.code === 401) {
      ElMessage.error('登录状态已过期，请重新登录')
      // 清除本地存储中的用户信息和token
      localStorage.removeItem('user')
      localStorage.removeItem('token')
      // 跳转到登录页
      window.location.href = '/login'
      return Promise.reject(res)
    }
    // 非200状态码：后端业务报错，统一提示
    if (res.code !== 200 && res.msg) {
      ElMessage.error(res.msg)
      return Promise.reject(res)
    }
    // 200状态码：请求成功，返回核心数据
    return res
  },
  (error) => {
    // 服务器错误（如500），统一提示
    ElMessage.error('服务器错误：' + (error.message || '请求失败'))
    return Promise.reject(error)
  }
)

// 导出axios实例，供组件内调用
export default service