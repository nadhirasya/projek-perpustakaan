<template>
  <div class="page-container">
    <div class="header-action">
      <h2>Data Peminjaman Buku</h2>
      <router-link v-if="role === 'admin' || role === 'pustakawan'" to="/loans/add" class="btn-tambah">
        + Catat Peminjaman Baru
      </router-link>
    </div>

    <table class="data-table">
      <thead>
        <tr>
          <th>ID</th>
          <th>Nama Peminjam</th>
          <th>Judul Buku</th>
          <th>Tgl Pinjam</th>
          <th>Status</th>
          <th>Aksi</th>
        </tr>
      </thead>
      <tbody>
        <tr v-for="(loan, index) in loans" :key="loan.id">
          <td>#{{ index + 1 }}</td>
          <td class="font-semibold">{{ loan.user?.name || 'Member' }}</td>
          <td>{{ loan.book?.title || 'Buku Tidak Diketahui' }}</td>
          <td>{{ loan.loan_date || '-' }}</td>
          <td>
            <span :class="loan.status === 'dikembalikan' ? 'badge-returned' : 'badge-borrowed'">
              {{ loan.status === 'dikembalikan' ? 'Selesai' : 'Dipinjam' }}
            </span>
          </td>
          <td class="action-buttons">
            <router-link :to="`/loans/${loan.id}`" class="btn-detail">Detail</router-link>
            <template v-if="role === 'admin' || role === 'pustakawan'">
              <router-link :to="`/loans/edit/${loan.id}`" class="btn-edit">Edit</router-link>
              <button @click="deleteLoan(loan.id)" class="btn-hapus">Hapus</button>
            </template>
          </td>
        </tr>
        <tr v-if="loans.length === 0">
          <td colspan="6" class="empty-state">Belum ada transaksi peminjaman.</td>
        </tr>
      </tbody>
    </table>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import apiClient from '../../axios.js'

const loans = ref([])
const role = ref(localStorage.getItem('role') || 'anggota')

const fetchLoans = async () => {
  try {
    const response = await apiClient.get('/loans')
    loans.value = response.data.data
  } catch (error) {
    console.error("Gagal mengambil data peminjaman:", error)
  }
}

const deleteLoan = async (id) => {
  if (confirm('Yakin ingin menghapus catatan peminjaman ini?')) {
    try {
      await apiClient.delete(`/loans/${id}`)
      fetchLoans()
    } catch (error) {
      alert('Gagal menghapus! Pastikan Anda memiliki akses Admin.')
    }
  }
}

onMounted(() => {
  fetchLoans()
})
</script>

<style scoped>
.page-container { padding: 20px; background: white; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.header-action { display: flex; justify-content: space-between; align-items: center; margin-bottom: 20px; }
.btn-tambah { background: #4CAF50; color: white; padding: 10px 16px; border-radius: 8px; text-decoration: none; font-weight: bold; }
.data-table { width: 100%; border-collapse: collapse; }
.data-table th, .data-table td { padding: 12px; border-bottom: 1px solid #eee; text-align: left; }
.font-semibold { font-weight: 600; color: #2c3e50; }
.action-buttons { display: flex; gap: 8px; }
.btn-detail { background: #3b82f6; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-edit { background: #f59e0b; color: white; padding: 6px 12px; border-radius: 6px; text-decoration: none; font-size: 13px; }
.btn-hapus { background: #ef4444; color: white; border: none; padding: 6px 12px; border-radius: 6px; cursor: pointer; font-size: 13px; }
.badge-returned { background: #e6f4ea; color: #137333; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; }
.badge-borrowed { background: #fff4ce; color: #b45309; padding: 4px 8px; border-radius: 6px; font-size: 12px; font-weight: 600; }
.empty-state { text-align: center; color: #999; padding: 20px; }
</style>