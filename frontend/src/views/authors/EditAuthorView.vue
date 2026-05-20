<template>
  <div class="form-container">
    <h2>Edit Data Penulis</h2>
    <form @submit.prevent="handleUpdate">
      <div class="form-group">
        <label>Nama Penulis</label>
        <input type="text" v-model="form.name" required />
      </div>
      <div class="form-group">
        <label>Biografi</label>
        <textarea v-model="form.bio" rows="5"></textarea>
      </div>
      <div class="actions">
        <button type="submit" class="btn-update">Perbarui</button>
        <button type="button" @click="back" class="btn-cancel">Batal</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import api from '../../axios.js'

const route = useRoute()
const router = useRouter()
const form = ref({ name: '', bio: '' })

onMounted(async () => {
  try {
    const response = await api.get(`/authors/${route.params.id}`)
    form.value.name = response.data.data.name
    form.value.bio = response.data.data.bio || ''
  } catch (error) {
    alert('Gagal mengambil detail penulis!')
    router.push('/authors')
  }
})

const handleUpdate = async () => {
  try {
    await api.put(`/authors/${route.params.id}`, form.value)
    alert('Data penulis berhasil diperbarui!');
    router.push('/authors')
  } catch (error) {
    alert('Gagal memperbarui data!')
  }
}
const back = () => router.push('/authors')
</script>

<style scoped>
.form-container { max-width: 600px; padding: 30px; background: white; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.05); margin: 40px auto; }
.form-group { display: flex; flex-direction: column; gap: 8px; margin-bottom: 20px; }
label { font-weight: 600; color: #34495e; }
input, textarea { padding: 12px; border: 1.5px solid #e0e6ed; border-radius: 8px; }
.actions { display: flex; gap: 10px; }
.btn-update { padding: 12px 24px; background: #d97706; color: white; border: none; border-radius: 8px; font-weight: bold; cursor: pointer; }
.btn-cancel { padding: 12px 24px; background: #e2e8f0; color: #475569; border: none; border-radius: 8px; font-weight: bold; cursor: pointer; }
</style>