// 从 vue 包导入 createApp，用于创建 Vue 应用实例
import { createApp } from 'vue'
// 根组件
import App from './App.vue'
// 路由配置
import router from './router'
// Bootstrap 4 样式
import 'bootstrap/dist/css/bootstrap.min.css'
// jQuery（Bootstrap 4 依赖）
import $ from 'jquery'
// 将 jQuery 挂到全局，供 Bootstrap JS 使用
window.$ = window.jQuery = $
// Popper.js（Bootstrap 下拉、弹窗等定位依赖）
import 'popper.js'
// Bootstrap 4 JavaScript 组件
import 'bootstrap'
// 项目自定义全局样式
import './assets/main.css'

// 创建应用 → 注册路由 → 挂载到 index.html 的 #app 节点
createApp(App).use(router).mount('#app')
