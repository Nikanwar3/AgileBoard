<template>
  <div id="agileboard-app" :class="{ 'dark-mode': isDarkMode }">
    <Navbar v-if="authStore.isAuthenticated" @toggle-dark="toggleDark" :isDark="isDarkMode" />
    <main class="app-main">
      <router-view />
    </main>
    <DeadlineAlert v-if="authStore.isAuthenticated" />
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useAuthStore } from './store/auth'
import Navbar from './components/Navbar.vue'
import DeadlineAlert from './components/DeadlineAlert.vue'

const authStore = useAuthStore()
const isDarkMode = ref(true)

const toggleDark = () => {
  isDarkMode.value = !isDarkMode.value
}
</script>

<style>
#agileboard-app {
  min-height: 100vh;
  background: var(--bg-primary);
  color: var(--text-primary);
  transition: background 0.3s ease, color 0.3s ease;
}

.app-main {
  padding-top: 64px;
}
</style>
