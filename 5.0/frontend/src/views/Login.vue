<!-- 登录页：全屏居中卡片 -->
<template>
  <div class="login-wrapper">
    <div class="card login-card">
      <div class="card-body p-4">
        <h4 class="card-title text-center mb-4">无人机信息管理系统</h4>
        <!-- @submit.prevent 阻止表单默认提交，改为调用 handleLogin -->
        <form @submit.prevent="handleLogin">
          <div class="form-group">
            <label>用户名</label>
            <!-- v-model 双向绑定 form.username -->
            <input v-model="form.username" type="text" class="form-control" required />
          </div>
          <div class="form-group">
            <label>密码</label>
            <input v-model="form.password" type="password" class="form-control" required />
          </div>
          <!-- 有错误信息时显示红色提示 -->
          <div v-if="error" class="alert alert-danger py-2">{{ error }}</div>
          <!-- :disabled 登录中禁用按钮；按钮文字随 loading 变化 -->
          <button type="submit" class="btn btn-primary btn-block" :disabled="loading">
            {{ loading ? '登录中...' : '登 录' }}
          </button>
          <p class="text-muted small mt-3 mb-0 text-center">默认账号 admin / admin123</p>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
// ref：创建响应式变量
import { ref } from 'vue'
// 编程式路由跳转
import { useRouter } from 'vue-router'
// 登录 API
import { login } from '../api/auth'

const router = useRouter()
// 表单默认值（方便演示）
const form = ref({ username: 'admin', password: 'admin123' })
const loading = ref(false)  // 是否正在请求
const error = ref('')       // 错误提示文案

async function handleLogin() {
  loading.value = true
  error.value = ''
  try {
    const res = await login(form.value)
    // 保存登录状态到 sessionStorage，供路由守卫判断
    sessionStorage.setItem('username', res.data.username)
    sessionStorage.setItem('token', res.data.token)
    router.push('/drones')
  } catch (e) {
    error.value = e.message
  } finally {
    loading.value = false
  }
}
</script>
