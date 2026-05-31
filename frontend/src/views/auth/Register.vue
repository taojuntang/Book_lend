<template>
  <div class="register-container">
    <div class="register-wrapper">
      <!-- Logo和标题 -->
      <div class="logo-section">
        <div class="logo-icon">
          <i class="fa fa-book" aria-hidden="true"></i>
        </div>
        <h1 class="title">图书借阅管理系统</h1>
        <p class="subtitle">Library Management System</p>
      </div>

      <!-- 注册卡片 -->
      <div class="register-card">
        <!-- 注册标题 -->
        <div class="register-title">
          <i class="fa fa-user" aria-hidden="true"></i>
          用户注册
        </div>

        <!-- 表单 -->
        <form class="register-form" @submit.prevent="handleRegister">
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
              <i class="fa fa-envelope-o" aria-hidden="true"></i>
            </label>
            <input 
              type="email" 
              v-model="form.email" 
              placeholder="请输入邮箱"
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
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-lock" aria-hidden="true"></i>
            </label>
            <input 
              type="password" 
              v-model="form.confirmPassword" 
              placeholder="请确认密码"
              class="form-input"
            />
          </div>
          <button type="submit" class="register-btn">
            注册
          </button>
        </form>

        <!-- 登录链接 -->
        <div class="login-link">
          <span>已有账号？</span>
          <a href="#" @click.prevent="navigate('login')">立即登录</a>
        </div>
      </div>

      <!-- 版权信息 -->
      <p class="copyright">© 2026 图书管理系统 版权所有</p>
    </div>
  </div>
</template>

<script setup>
import { reactive } from 'vue'
import { useRouter } from 'vue-router'
import { authApi } from '../../api/auth.js'

const router = useRouter()

const form = reactive({
  username: '',
  email: '',
  password: '',
  confirmPassword: ''
})

const navigate = (page) => {
  if (page === 'login') {
    router.push('/login')
  }
}

const handleRegister = async () => {
  if (!form.username || !form.email || !form.password || !form.confirmPassword) {
    alert('请填写所有必填项')
    return
  }
  
  if (form.password !== form.confirmPassword) {
    alert('两次输入的密码不一致')
    return
  }
  
  const registerData = {
    username: form.username,
    email: form.email,
    password: form.password
  }
  
  try {
    await authApi.register(registerData)
    alert(`注册成功！\n用户名: ${form.username}\n请登录`)
    router.push('/login')
  } catch (error) {
    const errorMessage = error.response?.data?.message || '注册失败'
    alert(errorMessage)
  }
}
</script>

<style scoped>
.register-container {
  min-height: calc(100% + 74px);
  margin-top: -74px;
  background: linear-gradient(135deg, #e8f4fc 0%, #f0f8ff 50%, #e0f2fe 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  padding-top: 94px;
}

.register-wrapper {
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

.register-card {
  width: 100%;
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
}

.register-title {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px 24px;
  background: white;
  border-radius: 16px;
  color: #3b82f6;
  font-size: 16px;
  font-weight: 600;
  margin-bottom: 30px;
  box-shadow: 0 2px 8px rgba(59, 130, 246, 0.15);
}

.register-form {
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

.register-btn {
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

.register-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.5);
}

.login-link {
  text-align: center;
  margin-top: 24px;
  font-size: 14px;
  color: #6b7280;
}

.login-link a {
  color: #3b82f6;
  text-decoration: none;
  font-weight: 500;
}

.login-link a:hover {
  text-decoration: underline;
}

.copyright {
  margin-top: 40px;
  font-size: 12px;
  color: #9ca3af;
}
</style>