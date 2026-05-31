<template>
  <div class="profile">
    <h2>个人中心</h2>
    <form>
      <label>用户名：</label>
      <input type="text" readonly />
      <label>姓名：</label>
      <input type="text" />
      <label>邮箱：</label>
      <input type="email" />
      <button type="submit">保存</button>
    </form>
    <button class="logout-btn" @click="handleLogout">退出登录</button>
  </div>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { logout } from '../../utils/auth.js'

const router = useRouter()

const handleLogout = () => {
  if (confirm('确定要退出登录吗？')) {
    logout()
    router.push('/login')
  }
}
</script>

<style scoped>
.profile {
  padding: 16px;
}

.profile h2 {
  margin-bottom: 20px;
  font-size: 18px;
  color: #1f2937;
  font-weight: 600;
}

.profile form {
  display: flex;
  flex-direction: column;
  gap: 12px;
  background: white;
  padding: 24px;
  border-radius: 16px;
  box-shadow: 0 4px 15px rgba(59, 130, 246, 0.1);
}

.profile label {
  font-size: 14px;
  color: #6b7280;
  font-weight: 500;
}

.profile input {
  padding: 12px 14px;
  border: 1px solid #e5e7eb;
  border-radius: 10px;
  font-size: 14px;
  background: #f9fafb;
  transition: all 0.3s ease;
}

.profile input:focus {
  outline: none;
  border-color: #3b82f6;
  box-shadow: 0 0 0 3px rgba(59, 130, 246, 0.1);
}

.profile input[readonly] {
  background: #f3f4f6;
  color: #9ca3af;
}

.profile button[type="submit"] {
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
  color: white;
  border: none;
  padding: 14px;
  border-radius: 12px;
  font-size: 15px;
  font-weight: 600;
  cursor: pointer;
  margin-top: 12px;
  transition: all 0.3s ease;
  box-shadow: 0 4px 15px rgba(59, 130, 246, 0.4);
}

.profile button[type="submit"]:hover {
  transform: translateY(-2px);
  box-shadow: 0 6px 20px rgba(59, 130, 246, 0.5);
}

.logout-btn {
  width: 100%;
  background: transparent;
  border: 1px solid #e5e7eb;
  color: #6b7280;
  padding: 14px;
  border-radius: 12px;
  font-size: 15px;
  cursor: pointer;
  margin-top: 20px;
  transition: all 0.3s ease;
}

.logout-btn:hover {
  background: rgba(231, 76, 60, 0.08);
  border-color: #e74c3c;
  color: #e74c3c;
}
</style>