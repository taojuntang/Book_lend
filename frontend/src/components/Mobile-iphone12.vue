<template>
  <!-- 根据设备类型动态调整的移动框架 -->
  <div class="SplashContainer" :class="{ 'wrapped-box': !isRealMobile }">
    <div ref="dom" class="SplashWrapper" :class="{ 'simulated-device': !isRealMobile }">
      <!-- 顶部状态栏（仅在模拟模式下显示） -->
      <div class="status-bar" v-if="!isRealMobile">
        <div class="status-bar-left">
          <div class="status-time">{{ currentTime }}</div>
        </div>
        <div class="status-bar-center"></div>
        <div class="status-bar-right">
          <div class="status-icons">
            <div class="signal-icon">
              <span class="signal-bar"></span>
              <span class="signal-bar"></span>
              <span class="signal-bar"></span>
              <span class="signal-bar"></span>
            </div>
            <div class="battery-icon">
              <div class="battery-body">
                <div class="battery-level"></div>
              </div>
              <div class="battery-cap"></div>
            </div>
            <div class="battery-percent">100%</div>
          </div>
        </div>
      </div>
      
      <!-- 页面内容 -->
      <div class="mobile-content">
        <slot />
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'

const dom = ref(null)

// 检测是否为真实移动设备
const isRealMobile = ref(false)

// 获取当前时间
const currentTime = computed(() => {
  const now = new Date()
  const hours = now.getHours().toString().padStart(2, '0')
  const minutes = now.getMinutes().toString().padStart(2, '0')
  return `${hours}:${minutes}`
})

onMounted(() => {
  // 检测是否为真实移动设备
  isRealMobile.value = /Android|webOS|iPhone|iPad|iPod|BlackBerry|IEMobile|Opera Mini/i.test(navigator.userAgent)
  
  // 组件已加载完成
})
</script>

<style scoped>
/* 添加CSS变量来处理安全区 */
:root {
  --safe-area-inset-top: env(safe-area-inset-top, 0px);
  --safe-area-inset-bottom: env(safe-area-inset-bottom, 0px);
}

.SplashContainer {
  position: relative;
  width: 100%;
  height: 100vh;
  overflow: hidden;
  background-color: #f5f5f5;
}

/* 非移动设备时的居中包装样式 */
.SplashContainer.wrapped-box {
  display: flex;
  align-items: center;
  justify-content: center;
}

/* 基础包装器样式 */
.SplashWrapper {
  position: relative;
  width: 100%;
  height: 100%;
  background-color: #fff;
  overflow: hidden;
}

/* 模拟设备样式 */
.SplashWrapper.simulated-device {
  width: 420px;
  height: 874px;
  border: 5px solid #000;
  border-radius: 55px;
  box-shadow: 0 15px 35px rgba(0, 0, 0, 0.25);
  position: relative;
  overflow: hidden;
}

/* 状态栏样式 */
.status-bar {
  position: absolute;
  top: 0;
  left: 0;
  right: 0;
  height: 44px;
  background-color: #f8f8f8;
  z-index: 100;
  display: flex;
  align-items: center;
  padding: 0;
  font-size: 14px;
  font-weight: 600;
  color: #000;
}

.status-bar-left {
  width: 30%;
  padding-left: 25px;
  display: flex;
  justify-content: flex-start;
}

.status-bar-center {
  width: 30%;
}

.status-bar-right {
  width: 38%;
  padding-right: 15px;
  display: flex;
  justify-content: flex-end;
}

.status-time {
  font-family: -apple-system, BlinkMacSystemFont, 'SF Mono', 'Helvetica Neue', sans-serif;
  font-size: 15px;
  font-weight: 600;
  letter-spacing: -0.5px;
}

.status-icons {
  display: flex;
  gap: 6px;
  align-items: center;
}

/* 信号图标 - iPhone风格 */
.signal-icon {
  display: inline-flex;
  flex-direction: row;
  align-items: flex-end;
  gap: 1.5px;
  width: 18px;
  height: 10px;
}

.signal-bar {
  width: 3px;
  background-color: #000;
  border-radius: 1px;
}

.signal-bar:nth-child(1) { height: 3px; }
.signal-bar:nth-child(2) { height: 5px; }
.signal-bar:nth-child(3) { height: 7px; }
.signal-bar:nth-child(4) { height: 10px; }

/* 电池图标 - iPhone风格 */
.battery-icon {
  display: flex;
  align-items: center;
  width: 22px;
  height: 10px;
}

.battery-body {
  width: 19px;
  height: 10px;
  border: 1px solid #000;
  border-radius: 2px;
  position: relative;
  overflow: hidden;
}

.battery-level {
  position: absolute;
  top: 1px;
  left: 1px;
  right: 1px;
  bottom: 1px;
  background-color: #34c759;
  border-radius: 1px;
}

.battery-cap {
  width: 2px;
  height: 4px;
  background-color: #000;
  border-radius: 0 1px 1px 0;
  margin-left: 0.5px;
}

.battery-percent {
  font-size: 12px;
  font-weight: 600;
  margin-left: 4px;
  color: #333;
}

/* 页面内容样式 */
.mobile-content {
  width: 100%;
  height: 100%;
  padding-top: 44px;
  background-color: transparent;
  position: relative;
  overflow: hidden;
  z-index: 10;
}

/* 模拟设备时的底部Home条 */
.SplashWrapper.simulated-device::after {
  content: '';
  position: absolute;
  bottom: 12px;
  left: 50%;
  transform: translateX(-50%);
  width: 150px;
  height: 6px;
  background-color: rgba(0, 0, 0, 0.35);
  border-radius: 3px;
}

/* 模拟设备时的顶部刘海 */
.SplashWrapper.simulated-device::before {
  content: '';
  position: absolute;
  top: 0;
  left: 50%;
  transform: translateX(-50%);
  width: 160px;
  height: 30px;
  background-color: #000;
  border-radius: 0 0 22px 22px;
  z-index: 200;
}

/* 响应式调整 */
@media (max-width: 768px) {
  .SplashContainer.wrapped-box {
    display: block;
  }
  
  .SplashWrapper.simulated-device {
    width: 100%;
    height: 100vh;
    border: none;
    border-radius: 0;
    box-shadow: none;
  }
  
  .SplashWrapper.simulated-device::before,
  .SplashWrapper.simulated-device::after {
    display: none;
  }
}
</style>