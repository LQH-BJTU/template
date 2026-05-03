<template>
  <div class="task-list">
    <div class="toolbar">
      <input
        v-model="searchKeyword"
        type="text"
        placeholder="搜索任务..."
        class="search-input"
        @input="handleSearch"
      />
      <button class="btn btn-primary" @click="showAddDialog">添加任务</button>
    </div>

    <div v-if="loading" class="loading">加载中...</div>
    <div v-else-if="error" class="error">{{ error }}</div>

    <table v-else class="task-table">
      <thead>
        <tr>
          <th>状态</th>
          <th>标题</th>
          <th>描述</th>
          <th>操作</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="task in tasks" :key="task.id">
          <td>
            <input
              type="checkbox"
              :checked="task.completed"
              @change="toggleTask(task)"
            />
          </td>
          <td :class="{ completed: task.completed }">{{ task.title }}</td>
          <td :class="{ completed: task.completed }">{{ task.description }}</td>
          <td>
            <button class="btn btn-small" @click="editTask(task)">编辑</button>
            <button class="btn btn-danger btn-small" @click="deleteTask(task.id)">删除</button>
          </td>
        </tr>
      </tbody>
    </table>

    <div v-if="!loading && tasks.length === 0" class="empty">
      暂无任务，点击"添加任务"创建一个
    </div>

    <div v-if="dialogVisible" class="dialog-overlay" @click.self="closeDialog">
      <div class="dialog">
        <h3>{{ isEditing ? '编辑任务' : '添加任务' }}</h3>
        <form @submit.prevent="saveTask">
          <div class="form-group">
            <label>标题</label>
            <input v-model="formData.title" type="text" required />
          </div>
          <div class="form-group">
            <label>描述</label>
            <textarea v-model="formData.description" rows="3"></textarea>
          </div>
          <div class="form-group">
            <label>
              <input v-model="formData.completed" type="checkbox" />
              已完成
            </label>
          </div>
          <div class="dialog-actions">
            <button type="button" class="btn" @click="closeDialog">取消</button>
            <button type="submit" class="btn btn-primary">保存</button>
          </div>
        </form>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import taskApi from '../api/task'

const tasks = ref([])
const loading = ref(false)
const error = ref('')
const searchKeyword = ref('')
const dialogVisible = ref(false)
const isEditing = ref(false)
const editingId = ref(null)
const formData = ref({
  title: '',
  description: '',
  completed: false
})

onMounted(() => {
  fetchTasks()
})

async function fetchTasks() {
  loading.value = true
  error.value = ''
  try {
    const response = await taskApi.getAllTasks()
    tasks.value = response.data
  } catch (e) {
    error.value = '获取任务列表失败'
  } finally {
    loading.value = false
  }
}

async function handleSearch() {
  if (!searchKeyword.value.trim()) {
    fetchTasks()
    return
  }
  loading.value = true
  try {
    const response = await taskApi.searchTasks(searchKeyword.value)
    tasks.value = response.data
  } catch (e) {
    error.value = '搜索失败'
  } finally {
    loading.value = false
  }
}

function showAddDialog() {
  isEditing.value = false
  editingId.value = null
  formData.value = { title: '', description: '', completed: false }
  dialogVisible.value = true
}

function editTask(task) {
  isEditing.value = true
  editingId.value = task.id
  formData.value = {
    title: task.title,
    description: task.description,
    completed: task.completed
  }
  dialogVisible.value = true
}

function closeDialog() {
  dialogVisible.value = false
}

async function saveTask() {
  try {
    if (isEditing.value) {
      await taskApi.updateTask(editingId.value, formData.value)
    } else {
      await taskApi.createTask(formData.value)
    }
    closeDialog()
    fetchTasks()
  } catch (e) {
    alert('保存失败')
  }
}

async function toggleTask(task) {
  try {
    await taskApi.updateTask(task.id, { ...task, completed: !task.completed })
    fetchTasks()
  } catch (e) {
    alert('更新状态失败')
  }
}

async function deleteTask(id) {
  if (!confirm('确定要删除这个任务吗？')) return
  try {
    await taskApi.deleteTask(id)
    fetchTasks()
  } catch (e) {
    alert('删除失败')
  }
}
</script>

<style scoped>
.toolbar {
  display: flex;
  justify-content: space-between;
  margin-bottom: 16px;
}

.search-input {
  padding: 8px 12px;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
  width: 300px;
}

.task-table {
  width: 100%;
  background: white;
  border-radius: 8px;
  overflow: hidden;
  box-shadow: 0 2px 8px rgba(0, 0, 0, 0.1);
}

.task-table th,
.task-table td {
  padding: 12px 16px;
  text-align: left;
  border-bottom: 1px solid #f0f0f0;
}

.task-table th {
  background: #fafafa;
  font-weight: 600;
}

.completed {
  text-decoration: line-through;
  color: #999;
}

.loading,
.error,
.empty {
  text-align: center;
  padding: 40px;
  color: #666;
}

.error {
  color: #ff4d4f;
}

.btn {
  padding: 8px 16px;
  border: none;
  border-radius: 4px;
  cursor: pointer;
  background: #f0f0f0;
}

.btn-primary {
  background: #1890ff;
  color: white;
}

.btn-danger {
  background: #ff4d4f;
  color: white;
}

.btn-small {
  padding: 4px 8px;
  font-size: 12px;
  margin-right: 8px;
}

.dialog-overlay {
  position: fixed;
  top: 0;
  left: 0;
  right: 0;
  bottom: 0;
  background: rgba(0, 0, 0, 0.5);
  display: flex;
  align-items: center;
  justify-content: center;
}

.dialog {
  background: white;
  padding: 24px;
  border-radius: 8px;
  width: 400px;
  max-width: 90%;
}

.dialog h3 {
  margin-bottom: 16px;
}

.form-group {
  margin-bottom: 12px;
}

.form-group label {
  display: block;
  margin-bottom: 4px;
}

.form-group input[type="text"],
.form-group textarea {
  width: 100%;
  padding: 8px;
  border: 1px solid #d9d9d9;
  border-radius: 4px;
}

.dialog-actions {
  display: flex;
  justify-content: flex-end;
  gap: 8px;
  margin-top: 16px;
}
</style>
