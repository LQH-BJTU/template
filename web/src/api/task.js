import axios from 'axios'

const apiClient = axios.create({
  baseURL: '/api',
  timeout: 10000
})

export default {
  getAllTasks() {
    return apiClient.get('/tasks')
  },
  getTaskById(id) {
    return apiClient.get(`/tasks/${id}`)
  },
  searchTasks(keyword) {
    return apiClient.get('/tasks/search', { params: { keyword } })
  },
  createTask(task) {
    return apiClient.post('/tasks', task)
  },
  updateTask(id, task) {
    return apiClient.put(`/tasks/${id}`, task)
  },
  deleteTask(id) {
    return apiClient.delete(`/tasks/${id}`)
  }
}
