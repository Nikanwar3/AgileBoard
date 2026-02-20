import { defineStore } from 'pinia'
import { ref, computed } from 'vue'
import api from '../api/axios'

export const useAuthStore = defineStore('auth', () => {
    const token = ref(localStorage.getItem('token') || null)
    const user = ref(JSON.parse(localStorage.getItem('user') || 'null'))

    const isAuthenticated = computed(() => !!token.value)
    const currentUser = computed(() => user.value)

    async function login(username, password) {
        const response = await api.post('/auth/login', { username, password })
        token.value = response.data.token
        user.value = {
            id: response.data.userId,
            username: response.data.username,
            email: response.data.email,
            fullName: response.data.fullName,
            role: response.data.role
        }
        localStorage.setItem('token', token.value)
        localStorage.setItem('user', JSON.stringify(user.value))
        return response.data
    }

    async function register(username, email, password, fullName) {
        const response = await api.post('/auth/register', {
            username, email, password, fullName
        })
        token.value = response.data.token
        user.value = {
            id: response.data.userId,
            username: response.data.username,
            email: response.data.email,
            fullName: response.data.fullName,
            role: response.data.role
        }
        localStorage.setItem('token', token.value)
        localStorage.setItem('user', JSON.stringify(user.value))
        return response.data
    }

    function logout() {
        token.value = null
        user.value = null
        localStorage.removeItem('token')
        localStorage.removeItem('user')
    }

    return {
        token, user, isAuthenticated, currentUser,
        login, register, logout
    }
})
