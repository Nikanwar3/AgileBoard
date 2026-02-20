import { defineStore } from 'pinia'
import { ref } from 'vue'
import api from '../api/axios'

export const useTaskStore = defineStore('task', () => {
    const loading = ref(false)
    const error = ref(null)

    async function createTask(projectId, taskData) {
        loading.value = true
        error.value = null
        try {
            const response = await api.post(`/projects/${projectId}/tasks`, taskData)
            return response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to create task'
            throw err
        } finally {
            loading.value = false
        }
    }

    async function updateTask(taskId, taskData) {
        loading.value = true
        error.value = null
        try {
            const response = await api.put(`/tasks/${taskId}`, taskData)
            return response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to update task'
            throw err
        } finally {
            loading.value = false
        }
    }

    async function moveTask(taskId, targetColumnId, newPosition) {
        try {
            const response = await api.patch(`/tasks/${taskId}/move`, {
                targetColumnId,
                newPosition
            })
            return response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to move task'
            throw err
        }
    }

    async function deleteTask(taskId) {
        try {
            await api.delete(`/tasks/${taskId}`)
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to delete task'
            throw err
        }
    }

    async function getMyTasks() {
        loading.value = true
        try {
            const response = await api.get('/tasks/my')
            return response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to load tasks'
            return []
        } finally {
            loading.value = false
        }
    }

    return {
        loading, error,
        createTask, updateTask, moveTask, deleteTask, getMyTasks
    }
})
