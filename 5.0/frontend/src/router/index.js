// 从 vue-router 导入创建路由的函数
import { createRouter, createWebHistory } from 'vue-router'
// 登录页组件
import Login from '../views/Login.vue'
// 带顶栏的布局壳组件
import Layout from '../views/Layout.vue'
// 无人机列表页
import DroneList from '../views/DroneList.vue'

// 路由表：path 为前端路径（不含 /api）
const routes = [
  // 登录页，独立全屏
  { path: '/login', name: 'Login', component: Login },
  {
    // 根路径使用 Layout 包裹业务页
    path: '/',
    component: Layout,
    // 访问 / 时重定向到无人机列表
    redirect: '/drones',
    // 嵌套子路由，渲染在 Layout 内的 <router-view />
    children: [
      { path: 'drones', name: 'Drones', component: DroneList }
    ]
  }
]

// 创建路由实例，使用 HTML5 History 模式（无 # 号）
const router = createRouter({
  history: createWebHistory(),
  routes
})

// 全局前置守卫：每次跳转前检查是否已登录
router.beforeEach((to, from, next) => {
  // 从 sessionStorage 读取登录时保存的用户名
  const loggedIn = sessionStorage.getItem('username')
  // 未登录且目标不是登录页 → 强制去登录
  if (to.path !== '/login' && !loggedIn) {
    next('/login')
  // 已登录还访问登录页 → 直接去列表
  } else if (to.path === '/login' && loggedIn) {
    next('/drones')
  } else {
    // 其它情况放行
    next()
  }
})

// 导出供 main.js 使用
export default router
