<template>
  <div class="modal-overlay" @click.self="$emit('close')">
    <div class="modal">
      <div class="modal-header">
        <h3 class="modal-title">{{ isEdit ? 'Edit Task' : 'Create Task' }}</h3>
        <button class="modal-close" @click="$emit('close')">✕</button>
      </div>

      <form @submit.prevent="handleSubmit">
        <div class="modal-body">
          <div class="form-group">
            <label class="form-label">Title *</label>
            <input
              id="task-title-input"
              class="form-input"
              v-model="form.title"
              placeholder="Enter task title"
              required
            />
          </div>

          <div class="form-group">
            <label class="form-label">Description</label>
            <textarea
              id="task-description-input"
              class="form-textarea"
              v-model="form.description"
              placeholder="Describe the task..."
            ></textarea>
          </div>

          <div style="display: grid; grid-template-columns: 1fr 1fr; gap: 16px;">
            <div class="form-group">
              <label class="form-label">Priority *</label>
              <select id="task-priority-select" class="form-select" v-model="form.priority" required>
                <option value="LOW">🟢 Low</option>
                <option value="MEDIUM">🟡 Medium</option>
                <option value="HIGH">🟠 High</option>
                <option value="CRITICAL">🔴 Critical</option>
              </select>
            </div>

            <div class="form-group">
              <label class="form-label">Story Points</label>
              <input
                id="task-points-input"
                class="form-input"
                v-model.number="form.storyPoints"
                type="number"
                min="1"
                max="21"
                placeholder="Points"
              />
            </div>
          </div>

          <div class="form-group">
            <label class="form-label">Deadline</label>
            <input
              id="task-deadline-input"
              class="form-input"
              v-model="form.deadline"
              type="date"
            />
          </div>

          <div class="form-group">
            <label class="form-label">Labels</label>
            <input
              id="task-labels-input"
              class="form-input"
              v-model="form.labels"
              placeholder="frontend, bug, urgent (comma separated)"
            />
          </div>

          <div class="form-group" v-if="members.length > 0">
            <label class="form-label">Assignee</label>
            <select id="task-assignee-select" class="form-select" v-model="form.assigneeId">
              <option :value="null">Unassigned</option>
              <option v-for="member in members" :key="member.id" :value="member.id">
                {{ member.fullName || member.username }}
              </option>
            </select>
          </div>

          <p v-if="error" class="auth-error">{{ error }}</p>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" @click="$emit('close')">Cancel</button>
          <button type="submit" class="btn btn-primary" :disabled="loading">
            {{ loading ? 'Saving...' : (isEdit ? 'Update Task' : 'Create Task') }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive, onMounted } from 'vue'

const props = defineProps({
  columnId: Number,
  task: Object,
  members: {
    type: Array,
    default: () => []
  }
})

const emit = defineEmits(['close', 'submit'])

const isEdit = !!props.task
const loading = ref(false)
const error = ref(null)

const form = reactive({
  title: props.task?.title || '',
  description: props.task?.description || '',
  priority: props.task?.priority || 'MEDIUM',
  storyPoints: props.task?.storyPoints || null,
  deadline: props.task?.deadline || '',
  labels: props.task?.labels || '',
  assigneeId: props.task?.assigneeId || null,
  columnId: props.task?.columnId || props.columnId
})

const handleSubmit = async () => {
  if (!form.title.trim()) {
    error.value = 'Title is required'
    return
  }
  loading.value = true
  error.value = null
  try {
    emit('submit', { ...form, taskId: props.task?.id })
  } catch (err) {
    error.value = err.message
  } finally {
    loading.value = false
  }
}
</script>
