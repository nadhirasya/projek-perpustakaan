<template>
  <div class="form-container">
    <h2>Edit Profil Member</h2>
    <div v-if="isLoading" style="text-align:center;color:#7f8c8d;padding:20px;">Memuat data...</div>
    <form v-else @submit.prevent="updateData">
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
        <label>Tanggal Lahir</label>
        <input type="date" v-model="form.date_of_birth" />
      </div>

      <div class="form-group">
        <label>Alamat Lengkap</label>
        <textarea v-model="form.address" rows="3" required></textarea>
      </div>

      <div v-if="errorMsg" class="error-box">{{ errorMsg }}</div>
      <div v-if="successMsg" class="success-box">{{ successMsg }}</div>

      <div class="form-actions">
        <router-link to="/member-profiles" class="btn-cancel">Batal</router-link>
        <button type="submit" :disabled="isSaving" class="btn-submit">
          {{ isSaving ? 'Menyimpan...' : 'Update Profil' }}
        </button>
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
const form = ref({ user_id: '', phone: '', address: '', date_of_birth: '' })
const isLoading = ref(true)
const isSaving = ref(false)
const errorMsg = ref('')
const successMsg = ref('')

// Header Kelompok-1 wajib disertakan
const memberHeaders = { 'Kelompok-1': 'true' }

onMounted(async () => {
  try {
    const resUsers = await apiClient.get('/users')
    users.value = resUsers.data.data || resUsers.data

    const resProfile = await apiClient.get(`/member-profiles/${profileId}`, {
      headers: memberHeaders
    })
    const dataProfile = resProfile.data.data || resProfile.data

    form.value.user_id = dataProfile.user_id
    form.value.phone = dataProfile.phone
    form.value.address = dataProfile.address
    form.value.date_of_birth = dataProfile.date_of_birth || ''
  } catch (error) {
    alert('Data tidak ditemukan!')
    router.push('/member-profiles')
  } finally {
    isLoading.value = false
  }
})

const updateData = async () => {
  isSaving.value = true
  errorMsg.value = ''
  try {
    await apiClient.put(`/member-profiles/${profileId}`, form.value, {
      headers: memberHeaders
    })
    successMsg.value = 'Profil berhasil diperbarui!'
    setTimeout(() => router.push('/member-profiles'), 1200)
  } catch (error) {
    errorMsg.value = error.response?.data?.message || 'Gagal mengupdate profil.'
  } finally {
    isSaving.value = false
  }
}
</script>

<style scoped>
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select, textarea { width: 100%; padding: 10px; border: 1.5px solid #e0e6ed; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
input:focus, textarea:focus { outline: none; border-color: #4CAF50; }
select:disabled { background: #f0f0f0; color: #7f8c8d; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
.btn-submit:disabled { background: #bdc3c7; cursor: not-allowed; }
.error-box { background: #fee2e2; color: #ef4444; padding: 12px; border-radius: 8px; margin-bottom: 12px; }
.success-box { background: #d1fae5; color: #059669; padding: 12px; border-radius: 8px; margin-bottom: 12px; }
</style>