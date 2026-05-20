<template>
  <div class="form-container">
    <h2>Tambah Penulis</h2>
    <form @submit.prevent="handleSubmit">
      <div class="form-group">
        <label>Nama Lengkap Penulis</label>
        <input type="text" v-model="form.name" placeholder="Contoh: Tere Liye" required />
      </div>
      <div class="form-group">
        <label>Biografi Resmi</label>
        <textarea v-model="form.bio" rows="5" placeholder="Tulis riwayat singkat penulis..."></textarea>
      </div>
      <div class="actions">
        <button type="submit" class="btn-save">Simpan Data</button>
        <button type="button" @click="back" class="btn-cancel">Batal</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import api from '../../axios.js'

const router = useRouter()
const form = ref({ name: '', bio: '' })

const handleSubmit = async () => {
  try {
    await api.post('/authors', form.value)
    alert('Penulis baru berhasil disimpan!')
    router.push('/authors')
  } catch (error) {
    alert('Gagal menyimpan data!')
  }
}
const back = () => router.push('/authors')
</script>

<style scoped>
.form-container { max-width: 600px; padding: 30px; background: white; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.05); margin: 40px auto; }
.form-group { display: flex; flex-direction: column; gap: 8px; margin-bottom: 20px; }
label { font-weight: 600; color: #34495e; font-size: 14px; }
input, textarea { padding: 12px; border: 1.5px solid #e0e6ed; border-radius: 8px; font-size: 14px; }
input:focus, textarea:focus { outline: none; border-color: #4CAF50; }
.actions { display: flex; gap: 10px; }
.btn-save { padding: 12px 24px; background: #4CAF50; color: white; border: none; border-radius: 8px; font-weight: bold; cursor: pointer; }
.btn-cancel { padding: 12px 24px; background: #e2e8f0; color: #475569; border: none; border-radius: 8px; font-weight: bold; cursor: pointer; }
</style>