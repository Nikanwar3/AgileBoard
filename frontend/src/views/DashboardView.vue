<template>
  <div class="dashboard">
    <div class="dashboard-header">
      <div>
        <p class="dashboard-greeting">Good {{ timeOfDay }}, {{ authStore.currentUser?.fullName }} 👋</p>
        <h1 class="dashboard-title">Your Projects</h1>
      </div>
      <button class="btn btn-primary" @click="showCreateModal = true" id="create-project-btn">
        ➕ New Project
      </button>
    </div>

    <div v-if="projectStore.loading" class="loading-spinner">
      <div class="spinner"></div>
    </div>

    <div v-else-if="projectStore.projects.length === 0" class="empty-state">
      <div class="empty-icon">📋</div>
      <h2 class="empty-title">No projects yet</h2>
      <p class="empty-text">Create your first project to start tracking tasks with Kanban boards.</p>
      <button class="btn btn-primary" @click="showCreateModal = true">
        Create Your First Project
      </button>
    </div>

    <div v-else class="projects-grid">
      <div
        v-for="project in projectStore.projects"
        :key="project.id"
        class="project-card"
        :id="`project-${project.id}`"
        @click="goToProject(project.id)"
      >
        <span class="project-key">{{ project.projectKey }}</span>
        <h3 class="project-name">{{ project.name }}</h3>
        <p class="project-description">{{ project.description || 'No description' }}</p>
        <div class="project-meta">
          <div class="project-members">
            <div
              v-for="(member, i) in (project.members || []).slice(0, 4)"
              :key="member.id"
              class="project-member-avatar"
              :title="member.fullName || member.username"
              :style="{ background: getAvatarColor(i) }"
            >
              {{ (member.fullName || member.username).charAt(0).toUpperCase() }}
            </div>
            <div
              v-if="project.members?.length > 4"
              class="project-member-avatar"
              style="background: var(--bg-secondary); color: var(--text-secondary); font-size: 0.6rem;"
            >
              +{{ project.members.length - 4 }}
            </div>
          </div>
          <span class="project-date">
            {{ formatDate(project.createdAt) }}
          </span>
        </div>
      </div>
    </div>

    <CreateProjectModal
      v-if="showCreateModal"
      @close="showCreateModal = false"
      @submit="handleCreateProject"
    />
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { useAuthStore } from '../store/auth'
import { useProjectStore } from '../store/project'
import CreateProjectModal from '../components/CreateProjectModal.vue'

const router = useRouter()
const authStore = useAuthStore()
const projectStore = useProjectStore()
const showCreateModal = ref(false)

const timeOfDay = computed(() => {
  const hour = new Date().getHours()
  if (hour < 12) return 'morning'
  if (hour < 17) return 'afternoon'
  return 'evening'
})

const avatarColors = [
  'linear-gradient(135deg, #6c5ce7, #a29bfe)',
  'linear-gradient(135deg, #00cec9, #55efc4)',
  'linear-gradient(135deg, #fd79a8, #e84393)',
  'linear-gradient(135deg, #fdcb6e, #f0932b)'
]

const getAvatarColor = (index) => avatarColors[index % avatarColors.length]

const formatDate = (dateStr) => {
  if (!dateStr) return ''
  return new Date(dateStr).toLocaleDateString('en-US', {
    month: 'short', day: 'numeric', year: 'numeric'
  })
}

const goToProject = (id) => {
  router.push(`/project/${id}`)
}

const handleCreateProject = async (data) => {
  try {
    await projectStore.createProject(data)
    showCreateModal.value = false
  } catch (err) {
    // Error handled in store
  }
}

onMounted(() => {
  projectStore.fetchProjects()
})
</script>
