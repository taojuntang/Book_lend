<template>
  <div class="book-search">
    <input type="text" v-model="keyword" placeholder="搜索图书..." />
    <button @click="search">搜索</button>
    <div class="book-list">
      <!-- 图书列表 -->
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
const keyword = ref('')
const search = () => {}
</script>