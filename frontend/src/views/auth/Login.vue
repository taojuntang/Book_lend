<template>
  <div class="login-container">
    <div class="login-wrapper">
      <!-- Logo和标题 -->
      <div class="logo-section">
        <div class="logo-icon">
          <i class="fa fa-book" aria-hidden="true"></i>
        </div>
        <h1 class="title">图书借阅管理系统</h1>
        <p class="subtitle">Library Management System</p>
      </div>

      <!-- 登录卡片 -->
      <div class="login-card">
        <!-- 登录类型切换 -->
        <div class="login-tabs">
          <button 
            class="tab-btn" 
            :class="{ active: loginType === 'user' }"
            @click="loginType = 'user'"
          >
            <i class="fa fa-user" aria-hidden="true"></i>
            用户
          </button>
          <button 
            class="tab-btn" 
            :class="{ active: loginType === 'admin' }"
            @click="loginType = 'admin'"
          >
            <i class="fa fa-user-circle" aria-hidden="true"></i>
            管理员
          </button>
        </div>

        <!-- 表单 -->
        <form class="login-form" @submit.prevent="handleLogin">
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-user-o" aria-hidden="true"></i>
            </label>
            <input 
              type="text" 
              v-model="form.username" 
              placeholder="请输入用户名"
              class="form-input"
            />
          </div>
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-lock" aria-hidden="true"></i>
            </label>
            <input 
              type="password" 
              v-model="form.password" 
              placeholder="请输入密码"
              class="form-input"
            />
          </div>
          <button type="submit" class="login-btn">
            登录
          </button>
          
          <!-- 链接按钮区域 -->
          <div class="button-links">
            <div class="register-link">
              <a href="#" @click.prevent="navigate('register')">立即注册</a>
            </div>
            <div class="forgot-link">
              <a href="#" @click.prevent="navigate('resetpwd')">忘记密码</a>
            </div>
          </div>
        </form>
      </div>

      <!-- 版权信息 -->
      <p class="copyright">© 2026 图书管理系统 版权所有</p>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { authApi } from '../../api/auth.js'
import { setToken, setUserInfo } from '../../utils/auth.js'

const router = useRouter()
const loginType = ref('user')

const form = reactive({
  username: '',
  password: ''
})

const handleLogin = async () => {
  if (!form.username || !form.password) {
    alert('请填写用户名和密码')
    return
  }
  
  const loginData = {
    username: form.username,
    password: form.password,
    type: loginType.value
  }
  
  try {
    const response = await authApi.login(loginData)
    const { data } = response.data
    
    // 保存用户信息（注意：后端返回的字段需要与 auth.js 工具函数兼容）
    const userInfo = {
      id: data.id,
      username: data.username,
      name: data.name,
      role: loginType.value === 'admin' ? 1 : 0
    }
    
    setToken(data.token)
    setUserInfo(userInfo)
    
    alert(`登录成功！\n用户类型: ${loginType.value === 'admin' ? '管理员' : '用户'}\n用户名: ${data.username}`)
    
    // 跳转到对应首页
    if (loginType.value === 'admin') {
      router.push('/admin/dashboard')
    } else {
      router.push('/user/home')
    }
  } catch (error) {
    const errorMessage = error.response?.data?.message || '登录失败'
    alert(errorMessage)
  }
}

const navigate = (page) => {
  if (page === 'register') {
    router.push('/register')
  } else if (page === 'resetpwd') {
    router.push('/resetpwd')
  }
}
</script>

<style scoped>
.login-container {
  min-height: calc(100% + 74px);
  margin-top: -74px;
  background: linear-gradient(135deg, #e8f4fc 0%, #f0f8ff 50%, #e0f2fe 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  padding-top: 94px;
}

.login-wrapper {
  display: flex;
  flex-direction: column;
  align-items: center;
  width: 100%;
}

.logo-section {
  text-align: center;
  margin-bottom: 30px;
}

.logo-icon {
  width: 80px;
  height: 80px;
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
  border-radius: 20px;
  display: flex;
  justify-content: center;
  align-items: center;
  margin: 0 auto 20px;
  box-shadow: 0 8px 25px rgba(59, 130, 246, 0.3);
}

.logo-icon i {
  font-size: 36px;
  color: white;
}

.title {
  font-size: 28px;
  font-weight: 600;
  color: #1f2937;
  margin: 0 0 8px;
}

.subtitle {
  font-size: 14px;
  color: #6b7280;
  margin: 0;
}

.login-card {
  width: 100%;
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
}

.login-tabs {
  display: flex;
  background: #f3f4f6;
  border-radius: 12px;
  padding: 4px;
  margin-bottom: 30px;
}

.tab-btn {
  flex: 1;
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 20px;
  border: none;
  border-radius: 10px;
  background: transparent;
  font-size: 14px;
  font-weight: 500;
  color: #6b7280;
  cursor: pointer;
  transition: all 0.3s ease;
}

.tab-btn.active {
  background: white;
  color: #3b82f6;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.06);
}

.tab-btn:hover:not(.active) {
  color: #374151;
}

.login-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  align-items: center;
  background: #f9fafb;
  border-radius: 12px;
  padding: 0 16px;
  border: 1px solid #e5e7eb;
  transition: all 0.3s ease;
}

.form-group:focus-within {
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.input-label {
  color: #9ca3af;
  font-size: 16px;
  margin-right: 12px;
}

.form-input {
  flex: 1;
  padding: 14px 0;
  border: none;
  background: transparent;
  font-size: 15px;
  color: #1f2937;
  outline: none;
}

.form-input::placeholder {
  color: #9ca3af;
}

.login-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 14px;
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
  border: none;
  border-radius: 12px;
  color: white;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(59, 130, 246, 0.4);
}

.login-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.5);
}
.button-links {
  display: flex;
  justify-content: space-between;
  margin-top: 16px;
}

.register-link {
  font-size: 14px;
  color: #6b7280;
}

.register-link a {
  color: #3b82f6;
  text-decoration: none;
  font-weight: 500;
}

.register-link a:hover {
  text-decoration: underline;
}

.forgot-link {
  font-size: 14px;
}

.forgot-link a {
  color: #6b7280;
  text-decoration: none;
  font-weight: 500;
}

.forgot-link a:hover {
  color: #3b82f6;
  text-decoration: underline;
}

.copyright {
  margin-top: 40px;
  font-size: 12px;
  color: #9ca3af;
}
</style>