<template>
  <div class="authors-container">
    <div class="header-section">
      <h2>Manajemen Data Penulis</h2>
      <router-link to="/authors/add" class="btn-add" v-if="role === 'admin' || role === 'pustakawan'">
        + Tambah Penulis Baru
      </router-link>
    </div>

    <table class="modern-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nama Penulis</th>
          <th>Biografi Singkat</th>
          <th style="text-align: center;">Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="author in authors" :key="author.id">
          <td>#{{ author.id }}</td>
          <td><strong>{{ author.name }}</strong></td>
          <td>{{ author.bio || 'Tidak ada biografi resmi.' }}</td>
          <td class="action-cell">
            <button @click="goToDetail(author.id)" class="btn-action btn-view">Detail</button>
            <button @click="goToEdit(author.id)" class="btn-action btn-edit" v-if="role === 'admin' || role === 'pustakawan'">Edit</button>
            <button @click="deleteAuthor(author.id)" class="btn-action btn-delete" v-if="role === 'admin'">Hapus</button>
          </td>
        </tr>
        <tr v-if="authors.length === 0">
          <td colspan="4" style="text-align: center; color: #95a5a6; padding: 30px;">Belum ada data penulis di database.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import api from '../../axios.js'

const router = useRouter()
const authors = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')

const getAuthors = async () => {
  try {
    const response = await api.get('/authors')
    authors.value = response.data.data
  } catch (error) {
    console.error('Gagal mengambil data:', error)
  }
}

const goToDetail = (id) => router.push(`/authors/${id}`)
const goToEdit = (id) => router.push(`/authors/edit/${id}`)

const deleteAuthor = async (id) => {
  if (confirm('Apakah Anda yakin ingin menghapus penulis ini?')) {
    try {
      await api.delete(`/authors/${id}`)
      alert('Data penulis berhasil dihapus!')
      getAuthors()
    } catch (error) {
      alert('Gagal menghapus! Pastikan Anda memiliki akses Admin.')
    }
  }
}

onMounted(() => {
  getAuthors()
})
</script>

<style scoped>
.authors-container { padding: 30px; background: white; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.05); margin: 20px; }
.header-section { display: flex; justify-content: space-between; align-items: center; margin-bottom: 25px; }
h2 { margin: 0; color: #2c3e50; }
.btn-add { padding: 10px 20px; background-color: #4CAF50; color: white; border-radius: 8px; text-decoration: none; font-weight: bold; font-size: 14px; transition: 0.2s; }
.btn-add:hover { background-color: #45a049; }
.modern-table { width: 100%; border-collapse: collapse; }
.modern-table th { background-color: #f8f9fa; text-align: left; padding: 14px; color: #34495e; border-bottom: 2px solid #ecf0f1; }
.modern-table td { padding: 14px; border-bottom: 1px solid #f1f2f6; color: #2c3e50; }
.action-cell { display: flex; gap: 8px; justify-content: center; }
.btn-action { padding: 6px 14px; border: none; border-radius: 6px; font-size: 13px; font-weight: 600; cursor: pointer; }
.btn-view { background-color: #ebf5ff; color: #007bff; }
.btn-edit { background-color: #fef3c7; color: #d97706; }
.btn-delete { background-color: #fee2e2; color: #ef4444; }
</style>