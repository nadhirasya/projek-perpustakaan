<template>
  <div class="form-container">
    <h2>Registrasi User Baru</h2>
    <form @submit.prevent="submitData">
      <div class="form-group">
        <label>Nama Lengkap</label>
        <input type="text" v-model="form.name" required placeholder="Masukkan nama" />
      </div>
      <div class="form-group">
        <label>Email Akses</label>
        <input type="email" v-model="form.email" required placeholder="contoh@perpus.com" />
      </div>
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Password</label>
          <input type="password" v-model="form.password" required placeholder="Minimal 6 karakter" />
        </div>
        <div class="form-group flex-1">
          <label>Hak Akses (Role)</label>
          <select v-model="form.role" required>
            <option value="anggota">Anggota</option>
            <option value="pustakawan">Pustakawan</option>
            <option value="admin">Admin Utama</option>
          </select>
        </div>
      </div>
      <div class="form-actions">
        <a href="#" @click.prevent="goBack" class="btn-cancel">Batal</a>
        <button type="submit" class="btn-submit">Simpan User</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../../axios.js'

const router = useRouter()
const goBack = () => { router.back() }
const form = ref({ name: '', email: '', password: '', role: 'anggota' })

const submitData = async () => {
  try {
    await apiClient.post('/users', form.value)
    router.push('/users')
  } catch (error) {
    alert('Gagal membuat user. Email mungkin sudah terpakai.')
  }
}
</script>

<style scoped>
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
.form-row { display: flex; gap: 16px; }
.flex-1 { flex: 1; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #4CAF50; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>