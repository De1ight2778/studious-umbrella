// HTTP 客户端库
import axios from 'axios'

// 创建 axios 实例，统一 baseURL 和超时等配置
const request = axios.create({
  baseURL: '/api',           // 开发时由 Vite 代理到后端 8080
  timeout: 15000,              // 请求超时 15 秒
  withCredentials: true        // 携带 Cookie，与 Shiro Session 配合
})

// 响应拦截器：统一处理后端 Result 结构 { code, message, data }
request.interceptors.response.use(
  // 成功回调（HTTP 2xx）
  (response) => {
    const res = response.data
    // 业务码非 200 视为失败
    if (res.code !== 200) {
      return Promise.reject(new Error(res.message || '请求失败'))
    }
    // 直接返回整个 Result，调用方用 res.data 取数据
    return res
  },
  // 失败回调（网络错误或 HTTP 4xx/5xx）
  (error) => {
    const msg = error.response?.data?.message || error.message || '网络错误'
    return Promise.reject(new Error(msg))
  }
)

export default request
