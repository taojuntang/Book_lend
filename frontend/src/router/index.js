import { createRouter, createWebHistory } from 'vue-router'
import { userRoutes } from './userRoutes'
import { adminRoutes } from './adminRoutes'
import Login from '../views/auth/Login.vue'
import Register from '../views/auth/Register.vue'
import ResetPwd from '../views/auth/ResetPwd.vue'
import UserLayout from '../views/user/layout/UserLayout.vue'
import AdminLayout from '../views/admin/layout/AdminLayout.vue'
import { getToken, isAdmin } from '../utils/auth'

const router = createRouter({
  history: createWebHistory(),
  routes: [
    { path: '/', redirect: '/login' },
    { path: '/login', component: Login },
    { path: '/register', component: Register },
    { path: '/resetpwd', component: ResetPwd },
    { 
      path: '/user', 
      component: UserLayout, 
      children: userRoutes,
      meta: { requiresAuth: true, role: 'user' }
    },
    { 
      path: '/admin', 
      component: AdminLayout, 
      children: adminRoutes,
      meta: { requiresAuth: true, role: 'admin' }
    }
  ]
})

// 路由守卫
router.beforeEach((to, from, next) => {
  const token = getToken()
  const requiresAuth = to.meta.requiresAuth
  const requiredRole = to.meta.role
  
  // 如果需要登录但没有token，跳转到登录页
  if (requiresAuth && !token) {
    next('/login')
    return
  }
  
  // 如果已登录且要去登录页，根据角色跳转到对应首页
  if (to.path === '/login' && token) {
    if (isAdmin()) {
      next('/admin/dashboard')
    } else {
      next('/user/home')
    }
    return
  }
  
  // 角色权限检查
  if (requiresAuth && requiredRole === 'admin' && !isAdmin()) {
    // 非管理员尝试访问管理员页面，跳转到用户首页
    next('/user/home')
    return
  }
  
  next()
})

export default router