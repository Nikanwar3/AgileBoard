<template>
  <div class="deadline-alerts" v-if="alerts.length > 0">
    <div
      v-for="(alert, index) in alerts"
      :key="alert.id"
      class="deadline-alert"
    >
      <span class="deadline-alert-icon">⚠️</span>
      <div class="deadline-alert-content">
        <div class="deadline-alert-title">{{ alert.title }}</div>
        <div class="deadline-alert-text">Due {{ alert.deadline }} — {{ alert.daysText }}</div>
      </div>
      <button class="deadline-alert-close" @click="dismissAlert(index)">✕</button>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useTaskStore } from '../store/task'

const taskStore = useTaskStore()
const alerts = ref([])

const checkDeadlines = async () => {
  try {
    const tasks = await taskStore.getMyTasks()
    const today = new Date()
    today.setHours(0, 0, 0, 0)

    const upcoming = tasks
      .filter(t => t.deadline)
      .map(t => {
        const deadline = new Date(t.deadline)
        const diff = Math.ceil((deadline - today) / (1000 * 60 * 60 * 24))
        return { ...t, diff }
      })
      .filter(t => t.diff <= 3)
      .map(t => ({
        id: t.id,
        title: t.title,
        deadline: new Date(t.deadline).toLocaleDateString('en-US', { month: 'short', day: 'numeric' }),
        daysText: t.diff < 0 ? `${Math.abs(t.diff)} day(s) overdue!` :
                  t.diff === 0 ? 'Due today!' :
                  `${t.diff} day(s) left`
      }))

    alerts.value = upcoming.slice(0, 5)
  } catch (err) {
    // Silently fail if not loaded
  }
}

const dismissAlert = (index) => {
  alerts.value.splice(index, 1)
}

onMounted(() => {
  setTimeout(checkDeadlines, 2000) // Check after initial load
})
</script>
