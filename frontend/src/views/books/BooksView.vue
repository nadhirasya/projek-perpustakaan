<template>
  <div class="page-container">
    <div class="header-action">
      <h2>Katalog Data Buku</h2>
      <router-link v-if="role === 'admin' || role === 'pustakawan'" to="/books/add" class="btn-tambah">
        + Tambah Buku Baru
      </router-link>
    </div>

    <div class="search-container">
      <input 
        type="text" 
        v-model="searchQuery" 
        placeholder="🔍 Cari judul buku, kategori, atau penulis..." 
        class="search-input"
      />
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Judul Buku</th>
          <th>Kategori</th>
          <th>Penulis</th>
          <th>Tahun</th> <th>Stok</th>
          <th>Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(book, index) in filteredBooks" :key="book.id">
          <td>#{{ index + 1 }}</td>
          <td class="font-semibold">{{ book.title }}</td>
          <td>{{ book.category?.name || 'Umum' }}</td>
          <td>{{ book.author?.name || '-' }}</td>
          <td>{{ book.year || '-' }}</td> <td>
            <span :class="book.stock > 0 ? 'badge-stock' : 'badge-empty'">
              {{ book.stock || 0 }} Eks
            </span>
          </td>
          <td class="action-buttons">
            <router-link :to="`/books/${book.id}`" class="btn-detail">Detail</router-link>
            <template v-if="role === 'admin' || role === 'pustakawan'">
              <router-link :to="`/books/edit/${book.id}`" class="btn-edit">Edit</router-link>
              <button @click="deleteBook(book.id)" class="btn-hapus">Hapus</button>
            </template>
          </td>
        </tr>
        <tr v-if="filteredBooks.length === 0">
          <td colspan="7" class="empty-state">
            {{ searchQuery ? 'Buku tidak ditemukan.' : 'Belum ada data buku di database.' }}
          </td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted, computed } from 'vue'
import apiClient from '../../axios.js'

const books = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')
const searchQuery = ref('')

const filteredBooks = computed(() => {
  if (!searchQuery.value) return books.value
  
  const query = searchQuery.value.toLowerCase()
  return books.value.filter(book => {
    return (
      book.title.toLowerCase().includes(query) ||
      (book.category?.name || '').toLowerCase().includes(query) ||
      (book.author?.name || '').toLowerCase().includes(query)
    )
  })
})

const fetchBooks = async () => {
  try {
    const response = await apiClient.get('/books')
    // Pastikan data buku yang masuk sudah termasuk 'year' dan 'stock'
    books.value = response.data.data
  } catch (error) {
    console.error("Gagal mengambil data buku:", error)
  }
}

const deleteBook = async (id) => {
  if (confirm('Yakin ingin menghapus buku ini?')) {
    try {
      await apiClient.delete(`/books/${id}`)
      fetchBooks()
    } catch (error) {
      alert('Gagal menghapus! Pastikan Anda memiliki akses.')
    }
  }
}

onMounted(() => {
  fetchBooks()
})
</script>

<style scoped>
.page-container { padding: 20px; background: white; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.header-action { display: flex; justify-content: space-between; align-items: center; margin-bottom: 16px; }
.btn-tambah { background: #4CAF50; color: white; padding: 10px 16px; border-radius: 8px; text-decoration: none; font-weight: bold; }

/* Style buat kotak pencarian */
.search-container { margin-bottom: 20px; }
.search-input { width: 100%; padding: 12px 16px; border: 1px solid #e0e6ed; border-radius: 8px; font-size: 14px; outline: none; transition: border-color 0.2s; background-color: #fafbfc; }
.search-input:focus { border-color: #3b82f6; background-color: #fff; }

.data-table { width: 100%; border-collapse: collapse; }
.data-table th, .data-table td { padding: 12px; border-bottom: 1px solid #eee; text-align: left; }
.font-semibold { font-weight: 600; color: #2c3e50; }
.action-buttons { display: flex; gap: 8px; }
.btn-detail { background: #3b82f6; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-edit { background: #f59e0b; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-hapus { background: #ef4444; color: white; border: none; padding: 6px 12px; border-radius: 6px; cursor: pointer; font-size: 13px; }
.badge-stock { background: #e6f4ea; color: #137333; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; }
.badge-empty { background: #fce8e6; color: #c5221f; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; }
.empty-state { text-align: center; color: #999; padding: 20px; }
</style>