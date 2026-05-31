<template>
  <div class="home-content">
    <h1>Home</h1>
    <p>欢迎使用图书借阅系统</p>
  </div>
</template>

<script setup>
</script>

<style scoped>
.home-content {
  display: flex;
  flex-direction: column;
  align-items: center;
  justify-content: center;
  text-align: center;
  min-height: 200px;
  padding: 20px;
}

.home-content h1 {
  color: #1f2937;
  font-size: 28px;
  margin-bottom: 12px;
  font-weight: 600;
}

.home-content p {
  color: #6b7280;
  font-size: 16px;
}
</style>