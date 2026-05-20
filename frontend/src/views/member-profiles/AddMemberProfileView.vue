<template>
  <div class="form-container">
    <h2>Lengkapi Profil Member</h2>
    <form @submit.prevent="submitData">
      <div class="form-group">
        <label>Pilih Akun User</label>
        <select v-model="form.user_id" required>
          <option value="" disabled>-- Pilih Akun --</option>
          <option v-for="user in users" :key="user.id" :value="user.id">
            {{ user.name }} ({{ user.email }})
          </option>
        </select>
      </div>

      <div class="form-group">
        <label>Nomor Telepon / WhatsApp</label>
        <input type="text" v-model="form.phone" required placeholder="Contoh: 08123456789" />
      </div>

      <div class="form-group">
        <label>Tanggal Lahir</label>
        <input type="date" v-model="form.date_of_birth" required />
      </div>

      <div class="form-group">
        <label>Alamat Lengkap</label>
        <textarea v-model="form.address" rows="3" required placeholder="Masukkan alamat domisili"></textarea>
      </div>

      <div class="form-actions">
        <router-link to="/member-profiles" class="btn-cancel">Batal</router-link>
        <button type="submit" class="btn-submit">Simpan Profil</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../../axios.js'

const router = useRouter()
const users = ref([])
// Tambahkan date_of_birth di sini
const form = ref({ user_id: '', phone: '', address: '', date_of_birth: '' })

onMounted(async () => {
  try {
    const res = await apiClient.get('/users')
    users.value = res.data.data || res.data
  } catch (error) {
    console.error('Gagal memuat data user.')
  }
})

const submitData = async () => {
  try {
    await apiClient.post('/member-profiles', form.value)
    router.push('/member-profiles')
  } catch (error) {
    alert('Gagal menyimpan profil. Cek kembali isian Anda.')
  }
}
</script>

<style scoped>
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select, textarea { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #4CAF50; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>