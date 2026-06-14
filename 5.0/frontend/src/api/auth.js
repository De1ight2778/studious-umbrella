// 引入封装好的 axios 实例
import request from './request'

// 登录接口：POST /api/auth/login
export function login(data) {
  return request.post('/auth/login', data)
}

// 退出接口：POST /api/auth/logout
export function logout() {
  return request.post('/auth/logout')
}
