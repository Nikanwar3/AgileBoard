<template>
  <nav class="navbar">
    <router-link to="/dashboard" class="navbar-brand">
      <div class="navbar-logo">AB</div>
      <span class="navbar-title">AgileBoard</span>
    </router-link>

    <div class="navbar-actions">
      <button class="btn btn-ghost btn-icon" @click="$emit('toggle-dark')" :title="isDark ? 'Light Mode' : 'Dark Mode'">
        {{ isDark ? '☀️' : '🌙' }}
      </button>

      <div class="navbar-user" v-if="authStore.currentUser">
        <div class="navbar-avatar">
          {{ authStore.currentUser.fullName?.charAt(0)?.toUpperCase() }}
        </div>
        <span style="font-size: 0.85rem; font-weight: 500;">{{ authStore.currentUser.fullName }}</span>
      </div>

      <button class="btn btn-ghost btn-sm" @click="handleLogout">Logout</button>
    </div>
  </nav>
</template>

<script setup>
import { useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'

defineProps({
  isDark: Boolean
})

defineEmits(['toggle-dark'])

const router = useRouter()
const authStore = useAuthStore()

const handleLogout = () => {
  authStore.logout()
  router.push('/login')
}
</script>
