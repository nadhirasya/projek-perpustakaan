<template>
  <div class="page-container">
    <div class="header-action">
      <h2>Data Profil Member</h2>
      <router-link v-if="role === 'admin' || role === 'pustakawan'" to="/member-profiles/add" class="btn-tambah">
        + Lengkapi Profil Member
      </router-link>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nama Akun</th>
          <th>Nomor Telepon</th>
          <th>Alamat</th>
          <th>Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(profile, index) in profiles" :key="profile.id">
          <td>#{{ index + 1 }}</td>
          <td class="font-semibold">{{ profile.user?.name || 'User Tidak Diketahui' }}</td>
          <td>{{ profile.phone || '-' }}</td>
          <td>{{ profile.address || '-' }}</td>
          <td class="action-buttons">
            <router-link :to="`/member-profiles/${profile.id}`" class="btn-detail">Detail</router-link>
            <template v-if="role === 'admin' || role === 'pustakawan'">
              <router-link :to="`/member-profiles/edit/${profile.id}`" class="btn-edit">Edit</router-link>
              <button @click="deleteProfile(profile.id)" class="btn-hapus">Hapus</button>
            </template>
          </td>
        </tr>
        <tr v-if="profiles.length === 0">
          <td colspan="5" class="empty-state">Belum ada data profil member yang dilengkapi.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '../../axios.js'

const profiles = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')

const fetchProfiles = async () => {
  try {
    const response = await apiClient.get('/member-profiles')
    profiles.value = response.data.data || response.data
  } catch (error) {
    console.error("Gagal mengambil data profil:", error)
  }
}

const deleteProfile = async (id) => {
  if (confirm('Yakin ingin menghapus data profil ini?')) {
    try {
      await apiClient.delete(`/member-profiles/${id}`)
      fetchProfiles()
    } catch (error) {
      alert('Gagal menghapus! Pastikan Anda Admin.')
    }
  }
}

onMounted(() => fetchProfiles())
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
.empty-state { text-align: center; color: #999; padding: 20px; }
</style>