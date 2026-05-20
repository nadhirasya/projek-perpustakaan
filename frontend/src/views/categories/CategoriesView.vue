<template>
  <div class="page-container">
    <div class="header-action">
      <h2>Manajemen Kategori Buku</h2>
      <router-link v-if="role === 'admin' || role === 'pustakawan'" to="/categories/add" class="btn-tambah">
        + Tambah Kategori
      </router-link>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nama Kategori</th>
          <th>Deskripsi</th>
          <th>Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(cat, index) in categories" :key="cat.id">
          <td>#{{ index + 1 }}</td>
          <td>{{ cat.name }}</td>
          <td>{{ cat.description || '-' }}</td>
          <td class="action-buttons">
            <router-link :to="`/categories/${cat.id}`" class="btn-detail">Detail</router-link>
            <template v-if="role === 'admin' || role === 'pustakawan'">
              <router-link :to="`/categories/edit/${cat.id}`" class="btn-edit">Edit</router-link>
              <button @click="deleteCategory(cat.id)" class="btn-hapus">Hapus</button>
            </template>
          </td>
        </tr>
        <tr v-if="categories.length === 0">
          <td colspan="4" class="empty-state">Belum ada data kategori di database.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '../../axios.js'

const categories = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')

const fetchCategories = async () => {
  try {
    const response = await apiClient.get('/categories')
    categories.value = response.data.data
  } catch (error) {
    console.error("Gagal mengambil data:", error)
  }
}

const deleteCategory = async (id) => {
  if (confirm('Yakin ingin menghapus kategori ini?')) {
    try {
      await apiClient.delete(`/categories/${id}`)
      fetchCategories() // Refresh data setelah hapus
    } catch (error) {
      alert(error.response?.data?.message || 'Gagal menghapus! Pastikan Anda memiliki akses Admin.')
    }
  }
}

onMounted(() => {
  fetchCategories()
})
</script>

<style scoped>
.page-container { padding: 20px; background: white; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.header-action { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.btn-tambah { background: #4CAF50; color: white; padding: 10px 16px; border-radius: 8px; text-decoration: none; font-weight: bold; }
.data-table { width: 100%; border-collapse: collapse; }
.data-table th, .data-table td { padding: 12px; border-bottom: 1px solid #eee; text-align: left; }
.action-buttons { display: flex; gap: 8px; }
.btn-detail { background: #3b82f6; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-edit { background: #f59e0b; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-hapus { background: #ef4444; color: white; border: none; padding: 6px 12px; border-radius: 6px; cursor: pointer; font-size: 13px; }
.empty-state { text-align: center; color: #999; padding: 20px; }
</style>