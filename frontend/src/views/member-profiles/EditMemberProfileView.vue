<template>
  <div class="form-container">
    <h2>Edit Profil Member</h2>
    <form @submit.prevent="updateData">
      <div class="form-group">
        <label>Nama Akun User</label>
        <select v-model="form.user_id" disabled>
          <option v-for="user in users" :key="user.id" :value="user.id">{{ user.name }}</option>
        </select>
      </div>

      <div class="form-group">
        <label>Nomor Telepon / WhatsApp</label>
        <input type="text" v-model="form.phone" required />
      </div>

      <div class="form-group">
        <label>Alamat Lengkap</label>
        <textarea v-model="form.address" rows="3" required></textarea>
      </div>

      <div class="form-actions">
        <router-link to="/member-profiles" class="btn-cancel">Batal</router-link>
        <button type="submit" class="btn-submit">Update Profil</button>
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
const profileId = route.params.id

const users = ref([])
const form = ref({ user_id: '', phone: '', address: '' })

onMounted(async () => {
  try {
    const resUsers = await apiClient.get('/users')
    users.value = resUsers.data.data || resUsers.data

    const resProfile = await apiClient.get(`/member-profiles/${profileId}`)
    const dataProfile = resProfile.data.data || resProfile.data
    
    form.value.user_id = dataProfile.user_id
    form.value.phone = dataProfile.phone
    form.value.address = dataProfile.address
  } catch (error) {
    alert('Data tidak ditemukan!')
    router.push('/member-profiles')
  }
})

const updateData = async () => {
  try {
    await apiClient.put(`/member-profiles/${profileId}`, form.value)
    router.push('/member-profiles')
  } catch (error) {
    alert('Gagal mengupdate profil.')
  }
}
</script>

<style scoped>
/* Sama dengan AddMemberProfileView */
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select, textarea { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>