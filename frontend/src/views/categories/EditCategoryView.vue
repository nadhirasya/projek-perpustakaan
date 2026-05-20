<template>
  <div class="form-container">
    <h2>Edit Kategori</h2>
    <form @submit.prevent="updateData">
      <div class="form-group">
        <label>Nama Kategori</label>
        <input type="text" v-model="form.name" required />
      </div>
      <div class="form-group">
        <label>Deskripsi</label>
        <textarea v-model="form.description" rows="4"></textarea>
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
const categoryId = route.params.id
const goBack = () => { router.back() }

const form = ref({ name: '', description: '' })

onMounted(async () => {
  try {
    const response = await apiClient.get(`/categories/${categoryId}`)
    form.value.name = response.data.data.name
    form.value.description = response.data.data.description
  } catch (error) {
    alert('Data tidak ditemukan!')
    goBack()
  }
})

const updateData = async () => {
  try {
    await apiClient.put(`/categories/${categoryId}`, form.value)
    router.push('/categories')
  } catch (error) {
    alert('Gagal mengupdate data.')
  }
}
</script>

<style scoped>
.form-container { max-width: 600px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
.form-group label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; }
.form-group input, .form-group textarea { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 20px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>