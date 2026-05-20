<template>
  <div class="form-container">
    <h2>Catat Peminjaman Baru</h2>
    <form @submit.prevent="submitData">
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Pilih Member (Peminjam)</label>
          <select v-model="form.user_id" required>
            <option value="" disabled>-- Pilih Member --</option>
            <option v-for="user in users" :key="user.id" :value="user.id">{{ user.name }}</option>
          </select>
        </div>
        <div class="form-group flex-1">
          <label>Pilih Buku</label>
          <select v-model="form.book_id" required>
            <option value="" disabled>-- Pilih Buku --</option>
            <option v-for="book in books" :key="book.id" :value="book.id">{{ book.title }} (Stok: {{ book.stock }})</option>
          </select>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Tanggal Pinjam</label>
          <input type="date" v-model="form.loan_date" required />
        </div>
        <div class="form-group flex-1">
          <label>Batas Tanggal Kembali</label>
          <input type="date" v-model="form.return_date" required />
        </div>
      </div>
      <div class="form-actions">
        <a href="#" @click.prevent="goBack" class="btn-cancel">Batal</a>
        <button type="submit" class="btn-submit">Simpan Transaksi</button>
      </div>
    </form>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../../axios.js'

const router = useRouter()
const goBack = () => { router.back() }
const users = ref([])
const books = ref([])
const form = ref({ user_id: '', book_id: '', loan_date: '', return_date: '', status: 'dipinjam' })

onMounted(async () => {
  try {
    const resUsers = await apiClient.get('/users')
    users.value = resUsers.data.data || resUsers.data
    const resBooks = await apiClient.get('/books')
    books.value = resBooks.data.data
  } catch (error) {
    console.error("Gagal memuat relasi data form:", error)
  }
})

const submitData = async () => {
  try {
    await apiClient.post('/loans', form.value)
    router.push('/loans')
  } catch (error) {
    alert('Gagal mencatat peminjaman. Cek kembali form Anda.')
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