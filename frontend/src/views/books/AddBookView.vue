<template>
  <div class="form-container">
    <h2>Tambah Buku Baru</h2>
    <form @submit.prevent="submitData">
      <div class="form-group">
        <label>Judul Buku</label>
        <input type="text" v-model="form.title" required placeholder="Masukkan judul lengkap" />
      </div>

      <div class="form-row">
        <div class="form-group flex-1">
          <label>Pilih Kategori</label>
          <select v-model="form.category_id" required>
            <option value="" disabled>-- Pilih Kategori --</option>
            <option v-for="cat in categories" :key="cat.id" :value="cat.id">
              {{ cat.name }}
            </option>
          </select>
        </div>

        <div class="form-group flex-1">
          <label>Pilih Penulis</label>
          <select v-model="form.author_id" required>
            <option value="" disabled>-- Pilih Penulis --</option>
            <option v-for="auth in authors" :key="auth.id" :value="auth.id">
              {{ auth.name }}
            </option>
          </select>
        </div>
      </div>

      <div class="form-row">
        <div class="form-group flex-1">
          <label>Tahun Terbit</label>
          <input type="number" v-model="form.year" required placeholder="Contoh: 2024" />
        </div>

        <div class="form-group flex-1">
          <label>Jumlah Stok</label>
          <input type="number" v-model="form.stock" required min="0" placeholder="Contoh: 10" />
        </div>
      </div>

      <div class="form-actions">
        <router-link to="/books" class="btn-cancel">Batal</router-link>
        <button type="submit" class="btn-submit">Simpan Buku</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../../axios.js'

const router = useRouter()
const categories = ref([])
const authors = ref([])

const form = ref({
  title: '',
  category_id: '',
  author_id: '',
  year: '',
  stock: 0
})

onMounted(async () => {
  try {
    // Ambil data kategori dan penulis untuk dropdown relasi
    const resCat = await apiClient.get('/categories')
    categories.value = resCat.data.data

    const resAuth = await apiClient.get('/authors')
    authors.value = resAuth.data.data
  } catch (error) {
    console.error("Gagal memuat relasi data form:", error)
  }
})

const submitData = async () => {
  try {
    await apiClient.post('/books', form.value)
    router.push('/books')
  } catch (error) {
    alert('Gagal menambahkan buku. Pastikan semua field terisi valid.')
  }
}
</script>

<style scoped>
.form-container { max-width: 700px; margin: 0 auto; background: white; padding: 30px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.form-group { margin-bottom: 16px; }
.form-row { display: flex; gap: 16px; }
.flex-1 { flex: 1; }
label { display: block; margin-bottom: 6px; font-weight: bold; color: #333; font-size: 14px; }
input, select { width: 100%; padding: 10px; border: 1px solid #ccc; border-radius: 8px; font-family: inherit; background-color: #fafbfc; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #4CAF50; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>