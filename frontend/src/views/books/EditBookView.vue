<template>
  <div class="form-container">
    <h2>Edit Data Buku</h2>
    <form @submit.prevent="updateData">
      <div class="form-group">
        <label>Judul Buku</label>
        <input type="text" v-model="form.title" required />
      </div>
      <div class="form-group">
        <label>Deskripsi</label>
        <textarea v-model="form.description"></textarea>
      </div>
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Pilih Kategori</label>
          <select v-model="form.category_id" required>
            <option v-for="cat in categories" :key="cat.id" :value="cat.id">{{ cat.name }}</option>
          </select>
        </div>
        <div class="form-group flex-1">
          <label>Penulis</label>
          <input type="text" v-model="form.author" required />
        </div>
      </div>
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Tahun Terbit</label>
          <input type="number" v-model="form.year" required />
        </div>
        <div class="form-group flex-1">
          <label>Jumlah Stok</label>
          <input type="number" v-model="form.stock" required />
        </div>
      </div>
      
      <div class="form-actions">
        <a href="#" @click.prevent="goBack" class="btn-cancel">Batal</a>
        <button type="submit" class="btn-submit">Update Buku</button>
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
const bookId = route.params.id
const goBack = () => { router.back() }

const categories = ref([])
const form = ref({ 
  title: '', 
  description: '', 
  category_id: '', 
  author: '',
  stock: 0,
  year: 2026
})

onMounted(async () => {
  try {
    const resCat = await apiClient.get('/categories')
    categories.value = resCat.data.data

    const resBook = await apiClient.get(`/books/${bookId}`)
    const bookData = resBook.data.data
    
    // Mapping data lengkap
    form.value = { 
      title: bookData.title, 
      description: bookData.description,
      category_id: bookData.category_id, 
      author: bookData.author,
      stock: bookData.stock || 0,
      year: bookData.year || 2026
    }
  } catch (error) {
    alert('Gagal memuat data buku.')
    goBack()
  }
})

const updateData = async () => {
  try {
    await apiClient.put(`/books/${bookId}`, form.value)
    router.push('/books')
  } catch (error) {
    alert('Gagal memperbarui data. Pastikan database sudah terupdate.')
  }
}
</script>

<style scoped>
/* Style tetap sama */
.form-container { max-width: 700px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
.form-row { display: flex; gap: 16px; }
.flex-1 { flex: 1; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>