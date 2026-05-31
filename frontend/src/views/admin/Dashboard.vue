<template>
  <div class="admin-container">
    <!-- 顶部导航栏 -->
    <div class="top-bar">
      <button class="menu-btn" @click="toggleMenu">
        <span></span>
        <span></span>
        <span></span>
      </button>
      <span class="title">图书管理</span>
    </div>

    <!-- 侧边导航 -->
    <div class="sidebar" :class="{ 'show': menuOpen }">
      <div class="sidebar-header">
        <h3>管理后台</h3>
        <button class="close-btn" @click="toggleMenu">×</button>
      </div>
      <nav class="sidebar-nav">
        <router-link to="/admin/dashboard" @click="toggleMenu">仪表盘</router-link>
        <router-link to="/admin/books" @click="toggleMenu">图书管理</router-link>
        <router-link to="/admin/users" @click="toggleMenu">用户管理</router-link>
        <router-link to="/admin/borrows" @click="toggleMenu">借阅管理</router-link>
        <router-link to="/admin/notifications" @click="toggleMenu">通知中心</router-link>
        <button class="logout" @click="handleLogout">退出登录</button>
      </nav>
    </div>

    <!-- 遮罩层 -->
    <div class="mask" :class="{ show: menuOpen }" @click="toggleMenu"></div>

    <!-- 主内容区 -->
    <main class="content">
      <h1>Dashboard</h1>
      <p>欢迎使用图书管理系统</p>
    </main>
  </div>
</template>

<script setup>
import { ref, onMounted, onUnmounted } from 'vue'
import { useRouter } from 'vue-router'
import { logout } from '../../utils/auth.js'

const router = useRouter()
const menuOpen = ref(false)

const toggleMenu = () => {
  menuOpen.value = !menuOpen.value
}

const handleLogout = () => {
  if (confirm('确定要退出登录吗？')) {
    logout()
    router.push('/login')
  }
}

const handleKeydown = (e) => {
  if (e.key === 'Escape' && menuOpen.value) {
    toggleMenu()
  }
}

onMounted(() => {
  document.addEventListener('keydown', handleKeydown)
})

onUnmounted(() => {
  document.removeEventListener('keydown', handleKeydown)
})
</script>

<style scoped>
.admin-container {
  min-height: 100vh;
  background: linear-gradient(135deg, #e8f4fc 0%, #f0f8ff 50%, #e0f2fe 100%);
  display: flex;
  flex-direction: column;
  position: relative;
  overflow: hidden;
}

.top-bar {
  height: 56px;
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
  color: white;
  display: flex;
  align-items: center;
  justify-content: flex-start;
  padding: 0 16px;
  box-shadow: 0 4px 15px rgba(59, 130, 246, 0.3);
}

.menu-btn {
  width: 44px;
  height: 44px;
  background: rgba(255, 255, 255, 0.2);
  border: none;
  border-radius: 10px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  cursor: pointer;
  margin-right: 12px;
  transition: all 0.3s ease;
}

.menu-btn:hover {
  background: rgba(255, 255, 255, 0.3);
}

.menu-btn span {
  width: 24px;
  height: 2px;
  background: white;
  margin: 3px 0;
}

.title {
  font-size: 17px;
  font-weight: 600;
}

.sidebar {
  position: absolute;
  top: 56px;
  left: -280px;
  width: 280px;
  height: calc(100vh - 56px);
  background: white;
  z-index: 100;
  transition: left 0.3s ease;
  overflow-y: auto;
  box-shadow: 0 4px 20px rgba(59, 130, 246, 0.15);
}

.sidebar.show {
  left: 0;
}

.sidebar-header {
  padding: 20px;
  border-bottom: 1px solid #e5e7eb;
  display: flex;
  justify-content: space-between;
  align-items: center;
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
}

.sidebar-header h3 {
  color: white;
  margin: 0;
  font-size: 18px;
}

.close-btn {
  background: rgba(255, 255, 255, 0.2);
  border: none;
  border-radius: 50%;
  color: white;
  font-size: 20px;
  cursor: pointer;
  width: 32px;
  height: 32px;
  display: flex;
  align-items: center;
  justify-content: center;
  transition: all 0.3s ease;
}

.close-btn:hover {
  background: rgba(255, 255, 255, 0.3);
}

.sidebar-nav {
  padding: 10px 0;
}

.sidebar-nav a {
  display: block;
  padding: 16px 20px;
  color: #6b7280;
  text-decoration: none;
  font-size: 16px;
  transition: all 0.3s ease;
  border-radius: 0 12px 12px 0;
  margin-right: 8px;
}

.sidebar-nav a:hover,
.sidebar-nav a.router-link-active {
  background: linear-gradient(135deg, #60a5fa 0%, #3b82f6 100%);
  color: white;
  box-shadow: 0 4px 12px rgba(59, 130, 246, 0.3);
}

.logout {
  width: calc(100% - 16px);
  margin-left: 8px;
  padding: 16px 20px;
  background: transparent;
  border: none;
  color: #6b7280;
  text-align: left;
  font-size: 16px;
  cursor: pointer;
  transition: all 0.3s ease;
  margin-top: 10px;
  border-top: 1px solid #e5e7eb;
  border-radius: 0 12px 12px 0;
}

.logout:hover {
  background: rgba(231, 76, 60, 0.1);
  color: #e74c3c;
}

.mask {
  position: absolute;
  top: 56px;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(59, 130, 246, 0.2);
  z-index: 99;
  display: none;
  backdrop-filter: blur(2px);
}

.mask.show {
  display: block;
}

.content {
  flex: 1;
  padding: 16px;
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
}

.content h1 {
  color: #1f2937;
  font-size: 28px;
  margin-bottom: 12px;
}

.content p {
  color: #6b7280;
  font-size: 16px;
}

@media (min-width: 768px) {
  .top-bar {
    padding: 0 24px;
  }
  
  .title {
    font-size: 19px;
  }
  
  .sidebar {
    width: 250px;
    left: -250px;
  }
  
  .content {
    padding: 24px;
  }
  
  .content h1 {
    font-size: 32px;
  }
}
</style>