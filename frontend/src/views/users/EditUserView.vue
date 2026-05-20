<template>
  <div class="form-container">
    <h2>Edit Data User</h2>
    <form @submit.prevent="updateData">
      <div class="form-group">
        <label>Nama Lengkap</label>
        <input type="text" v-model="form.name" required />
      </div>
      <div class="form-group">
        <label>Email Akses</label>
        <input type="email" v-model="form.email" required />
      </div>
      <div class="form-group">
        <label>Hak Akses (Role)</label>
        <select v-model="form.role" required>
          <option value="anggota">Anggota</option>
          <option value="pustakawan">Pustakawan</option>
          <option value="admin">Admin Utama</option>
        </select>
      </div>
      <div class="form-actions">
        <a href="#" @click.prevent="goBack" class="btn-cancel">Batal</a>
        <button type="submit" class="btn-submit">Update Data</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter, useRoute } from 'vue-router'
import apiClient from '../../axios.js'

const router = useRouter()
const route = useRoute()
const userId = route.params.id
const goBack = () => { router.back() }

const form = ref({ name: '', email: '', role: '' })

onMounted(async () => {
  try {
    const response = await apiClient.get(`/users/${userId}`)
    const dataUser = response.data.data || response.data
    form.value.name = dataUser.name
    form.value.email = dataUser.email
    form.value.role = dataUser.role
  } catch (error) {
    alert('Data tidak ditemukan!')
    goBack()
  }
})

const updateData = async () => {
  try {
    await apiClient.put(`/users/${userId}`, form.value)
    router.push('/users')
  } catch (error) {
    alert('Gagal mengupdate data.')
  }
}
</script>

<style scoped>
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>