<!-- 登录后的主布局：顶栏 + 内容区 -->
<template>
  <div>
    <!-- 深色导航栏 -->
    <nav class="navbar navbar-expand-lg navbar-dark bg-dark">
      <span class="navbar-brand">无人机信息管理</span>
      <div class="ml-auto d-flex align-items-center text-white">
        <span class="mr-3 small">{{ username }}</span>
        <button class="btn btn-outline-light btn-sm" @click="handleLogout">退出</button>
      </div>
    </nav>
  <!-- 子路由页面（无人机列表）渲染在这里 -->
    <main class="container py-4">
      <router-view />
    </main>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { logout } from '../api/auth'

const router = useRouter()
// 显示当前登录用户名
const username = ref(sessionStorage.getItem('username') || '')

async function handleLogout() {
  try {
    await logout()  // 通知后端销毁 Shiro 会话
  } catch (_) { /* 忽略网络错误，仍清除本地状态 */ }
  sessionStorage.clear()
  router.push('/login')
}
</script>
