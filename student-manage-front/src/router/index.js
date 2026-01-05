// 导入Vue Router核心方法
import { createRouter, createWebHistory } from 'vue-router'
// 导入Pinia用户状态仓库，用于登录校验
import { useUserStore } from '../stores/user'

// 懒加载页面组件（路径严格对应src/pages下的文件，确保文件存在）
const Login = () => import('../pages/login/Login.vue')
const Layout = () => import('../layout/Layout.vue')
const UserList = () => import('../pages/user/UserList.vue')
const RoleList = () => import('../pages/role/RoleList.vue')
const MajorList = () => import('../pages/major/MajorList.vue')
const StudentList = () => import('../pages/student/StudentList.vue')

// 定义路由规则（页面跳转映射关系）
const routes = [
  // 登录页路由（无需登录即可访问）
  {
    path: '/login',
    name: 'Login',
    component: Login,
    meta: { title: '登录' }
  },
  // 首页布局路由（需要登录才能访问）
  {
    path: '/',
    name: 'Layout',
    component: Layout,
    redirect: '/user', // 默认重定向到用户管理页
    meta: { requiresAuth: true }, // 标记：需要登录验证
    // 子路由（布局内的业务页面）
    children: [
      { path: 'user', name: 'UserList', component: UserList, meta: { title: '用户管理' } },
      { path: 'role', name: 'RoleList', component: RoleList, meta: { title: '角色管理' } },
      { path: 'major', name: 'MajorList', component: MajorList, meta: { title: '专业管理' } },
      { path: 'student', name: 'StudentList', component: StudentList, meta: { title: '学生管理' } }
    ]
  },
  // 404路由（匹配所有未定义路径，重定向到登录页）
  {
    path: '/:pathMatch(.*)*',
    redirect: '/login'
  }
]

// 创建路由实例（使用HTML5历史模式，无#号，更美观）
const router = createRouter({
  history: createWebHistory(),
  routes
})

// 路由守卫：全局前置守卫，用于校验登录状态
router.beforeEach((to, from, next) => {
  // 初始化Pinia用户仓库
  const userStore = useUserStore()
  
  // 设置浏览器标签页标题
  const pageTitle = to.meta.title || '学生管理系统'
  document.title = `${pageTitle} - 学生管理系统`
  
  // 无需登录的路由（如登录页），直接放行
  if (!to.meta.requiresAuth) {
    next()
    return
  }
  
  // 需要登录的路由：双重验证（Pinia状态 + 本地存储token），防止刷新页面状态丢失
  const isLogin = userStore.isLogin || localStorage.getItem('token')
  if (isLogin) {
    next() // 已登录，放行
  } else {
    // 未登录，跳转到登录页，并记录当前想要访问的路径（登录后可返回）
    next(`/login?redirect=${to.fullPath}`)
  }
})

// 导出路由实例，供main.js挂载
export default router