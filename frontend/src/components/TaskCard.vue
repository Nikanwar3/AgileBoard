<template>
  <div class="task-card" :id="`task-${task.id}`">
    <div class="task-actions">
      <button class="task-action-btn" @click.stop="$emit('edit', task)" title="Edit">✏️</button>
      <button class="task-action-btn delete" @click.stop="$emit('delete', task.id)" title="Delete">🗑️</button>
    </div>

    <div class="task-labels" v-if="task.labels">
      <span
        v-for="label in parsedLabels"
        :key="label"
        class="task-label"
        :style="{ background: getLabelColor(label), color: '#fff' }"
      >
        {{ label }}
      </span>
    </div>

    <div class="task-title">{{ task.title }}</div>

    <div class="task-description" v-if="task.description">
      {{ task.description }}
    </div>

    <div class="task-footer">
      <div class="task-meta">
        <div class="task-priority" :class="`priority-${task.priority}`">
          <span class="priority-dot"></span>
          {{ task.priority }}
        </div>

        <div
          v-if="task.deadline"
          class="task-deadline"
          :class="deadlineClass"
        >
          📅 {{ formatDate(task.deadline) }}
        </div>

        <div v-if="task.storyPoints" class="task-story-points">
          {{ task.storyPoints }}
        </div>
      </div>

      <div v-if="task.assigneeName" class="task-assignee" :title="task.assigneeName">
        {{ task.assigneeName.charAt(0).toUpperCase() }}
      </div>
    </div>
  </div>
</template>

<script setup>
import { computed } from 'vue'

const props = defineProps({
  task: {
    type: Object,
    required: true
  }
})

defineEmits(['edit', 'delete'])

const parsedLabels = computed(() => {
  if (!props.task.labels) return []
  return props.task.labels.split(',').map(l => l.trim()).filter(Boolean)
})

const deadlineClass = computed(() => {
  if (!props.task.deadline) return ''
  const deadline = new Date(props.task.deadline)
  const today = new Date()
  today.setHours(0, 0, 0, 0)
  const diff = (deadline - today) / (1000 * 60 * 60 * 24)
  if (diff < 0) return 'overdue'
  if (diff <= 2) return 'soon'
  return ''
})

const formatDate = (dateStr) => {
  const date = new Date(dateStr)
  return date.toLocaleDateString('en-US', { month: 'short', day: 'numeric' })
}

const getLabelColor = (label) => {
  const colors = [
    '#6c5ce7', '#00cec9', '#e17055', '#fdcb6e',
    '#0984e3', '#d63031', '#00b894', '#e84393'
  ]
  let hash = 0
  for (let i = 0; i < label.length; i++) {
    hash = label.charCodeAt(i) + ((hash << 5) - hash)
  }
  return colors[Math.abs(hash) % colors.length]
}
</script>
