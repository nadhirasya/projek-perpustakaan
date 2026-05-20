<template>
  <div class="page-container">
    <div class="header-action">
      <h2>Manajemen Pengguna Sistem</h2>
      <router-link v-if="role === 'admin'" to="/users/add" class="btn-tambah">
        + Tambah User Baru
      </router-link>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nama Lengkap</th>
          <th>Email</th>
          <th>Role / Akses</th>
          <th>Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(user, index) in users" :key="user.id">
          <td>#{{ index + 1 }}</td>
          <td class="font-semibold">{{ user.name }}</td>
          <td>{{ user.email }}</td>
          <td>
            <span :class="'badge-' + user.role">
              {{ user.role }}
            </span>
          </td>
          <td class="action-buttons">
            <router-link :to="`/users/${user.id}`" class="btn-detail">Detail</router-link>
            <template v-if="role === 'admin'">
              <router-link :to="`/users/edit/${user.id}`" class="btn-edit">Edit</router-link>
              <button @click="deleteUser(user.id)" class="btn-hapus">Hapus</button>
            </template>
          </td>
        </tr>
        <tr v-if="users.length === 0">
          <td colspan="5" class="empty-state">Belum ada data user.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '../../axios.js'

const users = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')

const fetchUsers = async () => {
  try {
    const response = await apiClient.get('/users')
    users.value = response.data.data || response.data
  } catch (error) {
    console.error("Gagal mengambil data user:", error)
  }
}

const deleteUser = async (id) => {
  if (confirm('Yakin ingin menghapus akun user ini?')) {
    try {
      await apiClient.delete(`/users/${id}`)
      fetchUsers()
    } catch (error) {
      alert('Gagal menghapus! (Pastikan backend Laravel sudah ada rute DELETE untuk users)')
    }
  }
}

onMounted(() => {
  fetchUsers()
})
</script>

<style scoped>
.page-container { padding: 20px; background: white; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.header-action { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.btn-tambah { background: #4CAF50; color: white; padding: 10px 16px; border-radius: 8px; text-decoration: none; font-weight: bold; }
.data-table { width: 100%; border-collapse: collapse; }
.data-table th, .data-table td { padding: 12px; border-bottom: 1px solid #eee; text-align: left; }
.font-semibold { font-weight: 600; color: #2c3e50; }
.action-buttons { display: flex; gap: 8px; }
.btn-detail { background: #3b82f6; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-edit { background: #f59e0b; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-hapus { background: #ef4444; color: white; border: none; padding: 6px 12px; border-radius: 6px; cursor: pointer; font-size: 13px; }
.badge-admin { background: #fee2e2; color: #991b1b; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; text-transform: uppercase; }
.badge-pustakawan { background: #e0e7ff; color: #3730a3; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; text-transform: uppercase; }
.badge-anggota { background: #d1fae5; color: #065f46; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; text-transform: uppercase; }
.empty-state { text-align: center; color: #999; padding: 20px; }
</style>