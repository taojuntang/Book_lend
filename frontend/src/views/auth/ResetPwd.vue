<template>
  <div class="reset-container">
    <div class="reset-wrapper">
      <div class="logo-section">
        <div class="logo-icon">
          <i class="fa fa-book" aria-hidden="true"></i>
        </div>
        <h1 class="title">图书借阅管理系统</h1>
        <p class="subtitle">Library Management System</p>
      </div>

      <div class="reset-card">
        <div class="reset-title">
          <i class="fa fa-key" aria-hidden="true"></i>
          密码重置
        </div>

        <form v-if="!isVerified" class="reset-form" @submit.prevent="handleVerify">
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-user-o" aria-hidden="true"></i>
            </label>
            <input 
              type="text" 
              v-model="verifyForm.username" 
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
              v-model="verifyForm.email" 
              placeholder="请输入邮箱"
              class="form-input"
            />
          </div>
          <button type="submit" class="reset-btn">
            验证身份
          </button>
        </form>

        <form v-else class="reset-form" @submit.prevent="handleReset">
          <div class="success-message">
            <i class="fa fa-check-circle" aria-hidden="true"></i>
            身份验证成功，请设置新密码
          </div>
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-lock" aria-hidden="true"></i>
            </label>
            <input 
              type="password" 
              v-model="resetForm.newPassword" 
              placeholder="请输入新密码"
              class="form-input"
            />
          </div>
          <div class="form-group">
            <label class="input-label">
              <i class="fa fa-lock" aria-hidden="true"></i>
            </label>
            <input 
              type="password" 
              v-model="resetForm.confirmPassword" 
              placeholder="请确认新密码"
              class="form-input"
            />
          </div>
          <button type="submit" class="reset-btn">
            重置密码
          </button>
          <button type="button" class="back-btn" @click="goBack">
            返回重新验证
          </button>
        </form>

        <div class="login-link">
          <span>想起密码了？</span>
          <a href="#" @click.prevent="navigate('login')">返回登录</a>
        </div>
      </div>

      <p class="copyright">© 2026 图书管理系统 版权所有</p>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { useRouter } from 'vue-router'
import { authApi } from '../../api/auth.js'

const router = useRouter()
const isVerified = ref(false)

const verifyForm = reactive({
  username: '',
  email: ''
})

const resetForm = reactive({
  newPassword: '',
  confirmPassword: ''
})

const handleVerify = async () => {
  if (!verifyForm.username || !verifyForm.email) {
    alert('请填写用户名和邮箱')
    return
  }
  
  try {
    await authApi.verifyUser({
      username: verifyForm.username,
      email: verifyForm.email
    })
    isVerified.value = true
    alert('身份验证成功！')
  } catch (error) {
    const errorMessage = error.response?.data?.message || '身份验证失败，请检查用户名和邮箱'
    alert(errorMessage)
  }
}

const handleReset = async () => {
  if (!resetForm.newPassword || !resetForm.confirmPassword) {
    alert('请填写新密码')
    return
  }
  
  if (resetForm.newPassword !== resetForm.confirmPassword) {
    alert('两次输入的密码不一致')
    return
  }
  
  try {
    await authApi.resetPassword({
      username: verifyForm.username,
      email: verifyForm.email,
      newPassword: resetForm.newPassword
    })
    alert('密码重置成功！请使用新密码登录')
    router.push('/login')
  } catch (error) {
    const errorMessage = error.response?.data?.message || '密码重置失败'
    alert(errorMessage)
  }
}

const goBack = () => {
  isVerified.value = false
  resetForm.newPassword = ''
  resetForm.confirmPassword = ''
}

const navigate = (page) => {
  if (page === 'login') {
    router.push('/login')
  }
}
</script>

<style scoped>
.reset-container {
  min-height: calc(100% + 74px);
  margin-top: -74px;
  background: linear-gradient(135deg, #e8f4fc 0%, #f0f8ff 50%, #e0f2fe 100%);
  display: flex;
  justify-content: center;
  align-items: center;
  padding: 20px;
  padding-top: 94px;
}

.reset-wrapper {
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

.reset-card {
  width: 100%;
  background: white;
  border-radius: 20px;
  padding: 30px;
  box-shadow: 0 10px 40px rgba(0, 0, 0, 0.08);
}

.reset-title {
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

.reset-form {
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

.success-message {
  display: flex;
  align-items: center;
  justify-content: center;
  gap: 8px;
  padding: 12px;
  background: #d1fae5;
  border-radius: 12px;
  color: #065f46;
  font-size: 14px;
  font-weight: 500;
}

.reset-btn {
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

.reset-btn:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.5);
}

.back-btn {
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 14px;
  background: #f3f4f6;
  border: none;
  border-radius: 12px;
  color: #6b7280;
  font-size: 16px;
  font-weight: 600;
  cursor: pointer;
  transition: all 0.3s ease;
}

.back-btn:hover {
  background: #e5e7eb;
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