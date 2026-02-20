import { defineStore } from 'pinia'
import { ref } from 'vue'
import api from '../api/axios'

export const useProjectStore = defineStore('project', () => {
    const projects = ref([])
    const currentProject = ref(null)
    const loading = ref(false)
    const error = ref(null)

    async function fetchProjects() {
        loading.value = true
        error.value = null
        try {
            const response = await api.get('/projects')
            projects.value = response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to load projects'
        } finally {
            loading.value = false
        }
    }

    async function fetchProject(id) {
        loading.value = true
        error.value = null
        try {
            const response = await api.get(`/projects/${id}`)
            currentProject.value = response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to load project'
        } finally {
            loading.value = false
        }
    }

    async function createProject(projectData) {
        loading.value = true
        error.value = null
        try {
            const response = await api.post('/projects', projectData)
            await fetchProjects()
            return response.data
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to create project'
            throw err
        } finally {
            loading.value = false
        }
    }

    async function deleteProject(id) {
        try {
            await api.delete(`/projects/${id}`)
            projects.value = projects.value.filter(p => p.id !== id)
        } catch (err) {
            error.value = err.response?.data?.error || 'Failed to delete project'
            throw err
        }
    }

    return {
        projects, currentProject, loading, error,
        fetchProjects, fetchProject, createProject, deleteProject
    }
})
