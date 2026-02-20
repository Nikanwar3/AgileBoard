<template>
  <div class="modal-overlay" @click.self="$emit('close')">
    <div class="modal">
      <div class="modal-header">
        <h3 class="modal-title">Create New Project</h3>
        <button class="modal-close" @click="$emit('close')">✕</button>
      </div>

      <form @submit.prevent="handleSubmit">
        <div class="modal-body">
          <div class="form-group">
            <label class="form-label">Project Name *</label>
            <input
              id="project-name-input"
              class="form-input"
              v-model="form.name"
              placeholder="My Awesome Project"
              required
            />
          </div>

          <div class="form-group">
            <label class="form-label">Project Key *</label>
            <input
              id="project-key-input"
              class="form-input"
              v-model="form.projectKey"
              placeholder="MAP"
              maxlength="10"
              style="text-transform: uppercase;"
              required
            />
            <small style="color: var(--text-muted); font-size: 0.75rem;">
              Unique 2-10 character identifier (e.g., MAP, PROJ)
            </small>
          </div>

          <div class="form-group">
            <label class="form-label">Description</label>
            <textarea
              id="project-desc-input"
              class="form-textarea"
              v-model="form.description"
              placeholder="What is this project about?"
            ></textarea>
          </div>

          <p v-if="error" class="auth-error">{{ error }}</p>
        </div>

        <div class="modal-footer">
          <button type="button" class="btn btn-secondary" @click="$emit('close')">Cancel</button>
          <button type="submit" class="btn btn-primary" :disabled="loading">
            {{ loading ? 'Creating...' : 'Create Project' }}
          </button>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'

const emit = defineEmits(['close', 'submit'])

const loading = ref(false)
const error = ref(null)

const form = reactive({
  name: '',
  projectKey: '',
  description: ''
})

const handleSubmit = async () => {
  if (!form.name.trim() || !form.projectKey.trim()) {
    error.value = 'Project name and key are required'
    return
  }
  if (form.projectKey.length < 2) {
    error.value = 'Project key must be at least 2 characters'
    return
  }
  loading.value = true
  error.value = null
  try {
    emit('submit', {
      name: form.name,
      projectKey: form.projectKey.toUpperCase(),
      description: form.description
    })
  } catch (err) {
    error.value = err.message
  } finally {
    loading.value = false
  }
}
</script>
