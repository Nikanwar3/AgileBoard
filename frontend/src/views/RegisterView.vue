<template>
  <div class="auth-page">
    <div class="auth-card">
      <div class="auth-header">
        <div class="auth-logo">AB</div>
        <h1 class="auth-title">Create Account</h1>
        <p class="auth-subtitle">Join AgileBoard and supercharge your workflow</p>
      </div>

      <form class="auth-form" @submit.prevent="handleRegister">
        <p v-if="error" class="auth-error">{{ error }}</p>

        <div class="form-group">
          <label class="form-label" for="reg-fullname">Full Name</label>
          <input
            id="reg-fullname"
            class="form-input"
            v-model="fullName"
            type="text"
            placeholder="John Doe"
            required
          />
        </div>

        <div class="form-group">
          <label class="form-label" for="reg-username">Username</label>
          <input
            id="reg-username"
            class="form-input"
            v-model="username"
            type="text"
            placeholder="johndoe"
            minlength="3"
            required
          />
        </div>

        <div class="form-group">
          <label class="form-label" for="reg-email">Email</label>
          <input
            id="reg-email"
            class="form-input"
            v-model="email"
            type="email"
            placeholder="john@example.com"
            required
          />
        </div>

        <div class="form-group">
          <label class="form-label" for="reg-password">Password</label>
          <input
            id="reg-password"
            class="form-input"
            v-model="password"
            type="password"
            placeholder="At least 6 characters"
            minlength="6"
            required
          />
        </div>

        <button type="submit" class="btn btn-primary" :disabled="loading">
          {{ loading ? 'Creating account...' : 'Create Account' }}
        </button>
      </form>

      <div class="auth-footer">
        Already have an account?
        <router-link to="/login">Sign in</router-link>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'

const router = useRouter()
const authStore = useAuthStore()

const fullName = ref('')
const username = ref('')
const email = ref('')
const password = ref('')
const loading = ref(false)
const error = ref(null)

const handleRegister = async () => {
  loading.value = true
  error.value = null
  try {
    await authStore.register(username.value, email.value, password.value, fullName.value)
    router.push('/dashboard')
  } catch (err) {
    error.value = err.response?.data?.error || 'Registration failed. Please try again.'
  } finally {
    loading.value = false
  }
}
</script>
