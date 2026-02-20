<template>
  <div class="kanban-column" :id="`column-${column.id}`">
    <div class="kanban-column-header">
      <div class="column-title-group">
        <div class="column-indicator" :style="{ background: column.color }"></div>
        <span class="column-title">{{ column.name }}</span>
      </div>
      <span class="column-count">{{ column.tasks?.length || 0 }}</span>
    </div>

    <div
      class="kanban-column-body"
      :class="{ 'drag-over': isDragOver }"
      @dragover.prevent="isDragOver = true"
      @dragleave="isDragOver = false"
      @drop="handleDrop"
    >
      <TaskCard
        v-for="task in sortedTasks"
        :key="task.id"
        :task="task"
        draggable="true"
        @dragstart="handleDragStart($event, task)"
        @edit="$emit('edit-task', $event)"
        @delete="$emit('delete-task', $event)"
      />

      <button class="add-task-btn" @click="$emit('add-task', column.id)">
        + Add Task
      </button>
    </div>
  </div>
</template>

<script setup>
import { ref, computed } from 'vue'
import TaskCard from './TaskCard.vue'

const props = defineProps({
  column: {
    type: Object,
    required: true
  }
})

const emit = defineEmits(['add-task', 'edit-task', 'delete-task', 'move-task'])

const isDragOver = ref(false)

const sortedTasks = computed(() => {
  if (!props.column.tasks) return []
  return [...props.column.tasks].sort((a, b) => a.position - b.position)
})

const handleDragStart = (event, task) => {
  event.dataTransfer.setData('application/json', JSON.stringify({
    taskId: task.id,
    sourceColumnId: props.column.id
  }))
  event.dataTransfer.effectAllowed = 'move'
}

const handleDrop = (event) => {
  isDragOver.value = false
  const data = JSON.parse(event.dataTransfer.getData('application/json'))
  if (data.sourceColumnId !== props.column.id || true) {
    emit('move-task', {
      taskId: data.taskId,
      targetColumnId: props.column.id,
      newPosition: props.column.tasks?.length || 0
    })
  }
}
</script>
