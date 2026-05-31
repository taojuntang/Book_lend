<template>
  <div class="book-management">
    <h2>图书管理</h2>
    <button @click="showAddModal = true">新增图书</button>
    <table>
      <thead>
        <tr><th>书名</th><th>作者</th><th>库存</th><th>操作</th></tr>
      </thead>
      <tbody>
        <!-- 图书列表 -->
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const showAddModal = ref(false)
</script>