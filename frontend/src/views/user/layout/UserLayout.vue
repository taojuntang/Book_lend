<template>
  <div class="user-layout">
    <!-- 顶部导航栏 -->
    <header class="top-bar">
      <span class="title">图书借阅系统</span>
    </header>

    <!-- 主内容区 -->
    <main class="content">
      <router-view></router-view>
    </main>

    <!-- 底部导航菜单 -->
    <nav class="nav-menu">
      <router-link to="/user/home">首页</router-link>
      <router-link to="/user/search">检索</router-link>
      <router-link to="/user/borrow">借阅</router-link>
      <router-link to="/user/profile">个人</router-link>
    </nav>
  </div>
</template>

<script setup>
</script>

<style>
.user-layout {
  min-height: 100vh;
  background: white;
  display: flex;
  flex-direction: column;
  margin: 0;
  padding: 0;
}

.top-bar {
  position: sticky;
  top: 0;
  height: 56px;
  color: black;
  display: flex;
  align-items: center;
  justify-content: center;
  padding: 0 16px;
  border-bottom: 1px solid #e5e7eb;
}

.title {
  font-size: 17px;
  font-weight: 600;
}

.content {
  flex: 1;
  padding: 16px;
  padding-bottom: 70px;
}

.nav-menu {
  position: sticky;
  bottom: 0;
  background: white;
  display: flex;
  justify-content: space-around;
  padding: 12px 8px;
  border-top: 1px solid #e5e7eb;
}

.nav-menu a {
  color: #6b7280;
  text-decoration: none;
  padding: 10px 16px;
  font-size: 14px;
  border-radius: 10px;
  transition: all 0.3s ease;
  text-align: center;
}

.nav-menu a:hover,
.nav-menu a.router-link-active {
  background: white;
  color: black;
  box-shadow: 0 4px 12px rgba(124, 126, 131, 0.4);
}

@media (min-width: 768px) {
  .top-bar {
    padding: 0 24px;
  }
  
  .title {
    font-size: 19px;
  }
  
  .content {
    padding: 24px;
    padding-bottom: 80px;
  }
  
  .nav-menu {
    padding: 12px 24px;
    gap: 16px;
  }
  
  .nav-menu a {
    padding: 12px 20px;
    font-size: 15px;
  }
}
</style>