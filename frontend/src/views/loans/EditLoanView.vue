<template>
  <div class="form-container">
    <h2>Update Status Peminjaman</h2>
    <form @submit.prevent="updateData">
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Pilih Member</label>
          <select v-model="form.user_id" required disabled>
            <option v-for="user in users" :key="user.id" :value="user.id">{{ user.name }}</option>
          </select>
        </div>
        <div class="form-group flex-1">
          <label>Pilih Buku</label>
          <select v-model="form.book_id" required disabled>
            <option v-for="book in books" :key="book.id" :value="book.id">{{ book.title }}</option>
          </select>
        </div>
      </div>
      <div class="form-row">
        <div class="form-group flex-1">
          <label>Tanggal Pinjam</label>
          <input type="date" v-model="form.loan_date" required />
        </div>
        <div class="form-group flex-1">
          <label>Status Transaksi</label>
          <select v-model="form.status" required class="status-select">
            <option value="dipinjam">Sedang Dipinjam</option>
            <option value="dikembalikan">Sudah Dikembalikan</option>
          </select>
        </div>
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
const loanId = route.params.id
const goBack = () => { router.back() }

const users = ref([])
const books = ref([])
const form = ref({ user_id: '', book_id: '', loan_date: '', return_date: '', status: '' })

onMounted(async () => {
  try {
    const resUsers = await apiClient.get('/users')
    users.value = resUsers.data.data || resUsers.data
    const resBooks = await apiClient.get('/books')
    books.value = resBooks.data.data

    const resLoan = await apiClient.get(`/loans/${loanId}`)
    const loanData = resLoan.data.data
    form.value = { user_id: loanData.user_id, book_id: loanData.book_id, loan_date: loanData.loan_date, return_date: loanData.return_date, status: loanData.status }
  } catch (error) {
    alert('Gagal memuat data peminjaman.')
    goBack()
  }
})

const updateData = async () => {
  try {
    await apiClient.put(`/loans/${loanId}`, form.value)
    router.push('/loans')
  } catch (error) {
    alert('Gagal memperbarui data transaksi.')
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
.status-select { background-color: #fffde7; border-color: #fbc02d; font-weight: bold; color: #b45309; }
.form-actions { display: flex; gap: 12px; justify-content: flex-end; margin-top: 24px; }
.btn-cancel { padding: 10px 16px; background: #f3f4f6; color: #374151; text-decoration: none; border-radius: 8px; font-weight: bold; }
.btn-submit { padding: 10px 16px; background: #f59e0b; color: white; border: none; border-radius: 8px; cursor: pointer; font-weight: bold; }
</style>