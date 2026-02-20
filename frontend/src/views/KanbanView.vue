<template>
  <div class="kanban-page">
    <div class="kanban-header">
      <div class="kanban-project-info">
        <router-link to="/dashboard" class="kanban-back-btn" title="Back to Dashboard">
          ←
        </router-link>
        <div>
          <h1 class="kanban-project-name">
            {{ projectStore.currentProject?.name || 'Loading...' }}
          </h1>
          <span class="project-key" v-if="projectStore.currentProject?.projectKey">
            {{ projectStore.currentProject.projectKey }}
          </span>
        </div>
      </div>

      <div style="display: flex; gap: 10px;">
        <div class="project-members" v-if="projectStore.currentProject?.members">
          <div
            v-for="(member, i) in projectStore.currentProject.members.slice(0, 5)"
            :key="member.id"
            class="project-member-avatar"
            :title="member.fullName || member.username"
            :style="{ background: getAvatarColor(i) }"
          >
            {{ (member.fullName || member.username).charAt(0).toUpperCase() }}
          </div>
        </div>
      </div>
    </div>

    <div v-if="projectStore.loading" class="loading-spinner">
      <div class="spinner"></div>
    </div>

    <div v-else class="kanban-board">
      <KanbanColumn
        v-for="column in projectStore.currentProject?.columns || []"
        :key="column.id"
        :column="column"
        @add-task="openCreateTask"
        @edit-task="openEditTask"
        @delete-task="handleDeleteTask"
        @move-task="handleMoveTask"
      />
    </div>

    <CreateTaskModal
      v-if="showTaskModal"
      :columnId="selectedColumnId"
      :task="selectedTask"
      :members="projectStore.currentProject?.members || []"
      @close="closeTaskModal"
      @submit="handleTaskSubmit"
    />
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute } from 'vue-router'
import { useProjectStore } from '../store/project'
import { useTaskStore } from '../store/task'
import KanbanColumn from '../components/KanbanColumn.vue'
import CreateTaskModal from '../components/CreateTaskModal.vue'

const route = useRoute()
const projectStore = useProjectStore()
const taskStore = useTaskStore()

const showTaskModal = ref(false)
const selectedColumnId = ref(null)
const selectedTask = ref(null)

const avatarColors = [
  'linear-gradient(135deg, #6c5ce7, #a29bfe)',
  'linear-gradient(135deg, #00cec9, #55efc4)',
  'linear-gradient(135deg, #fd79a8, #e84393)',
  'linear-gradient(135deg, #fdcb6e, #f0932b)',
  'linear-gradient(135deg, #0984e3, #74b9ff)'
]

const getAvatarColor = (index) => avatarColors[index % avatarColors.length]

const openCreateTask = (columnId) => {
  selectedColumnId.value = columnId
  selectedTask.value = null
  showTaskModal.value = true
}

const openEditTask = (task) => {
  selectedColumnId.value = task.columnId
  selectedTask.value = task
  showTaskModal.value = true
}

const closeTaskModal = () => {
  showTaskModal.value = false
  selectedColumnId.value = null
  selectedTask.value = null
}

const handleTaskSubmit = async (formData) => {
  const projectId = route.params.id
  try {
    if (formData.taskId) {
      await taskStore.updateTask(formData.taskId, formData)
    } else {
      await taskStore.createTask(projectId, formData)
    }
    closeTaskModal()
    await projectStore.fetchProject(projectId)
  } catch (err) {
    // Error handled in store
  }
}

const handleDeleteTask = async (taskId) => {
  if (confirm('Are you sure you want to delete this task?')) {
    try {
      await taskStore.deleteTask(taskId)
      await projectStore.fetchProject(route.params.id)
    } catch (err) {
      // Error handled in store
    }
  }
}

const handleMoveTask = async ({ taskId, targetColumnId, newPosition }) => {
  try {
    await taskStore.moveTask(taskId, targetColumnId, newPosition)
    await projectStore.fetchProject(route.params.id)
  } catch (err) {
    // Error handled in store
  }
}

onMounted(() => {
  projectStore.fetchProject(route.params.id)
})
</script>
