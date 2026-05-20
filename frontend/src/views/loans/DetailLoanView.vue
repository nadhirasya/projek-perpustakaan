<template>
  <div class="detail-container">
    <h2>Detail Transaksi Peminjaman</h2>
    <div v-if="loan" class="detail-card">
      <div class="detail-row">
        <span class="label">Nama Peminjam</span>
        <span class="value title-text">{{ loan.user?.name || '-' }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Judul Buku yang Dipinjam</span>
        <span class="value">{{ loan.book?.title || '-' }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Tanggal Peminjaman</span>
        <span class="value">{{ loan.loan_date }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Batas Tanggal Kembali</span>
        <span class="value">{{ loan.return_date }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Status Saat Ini</span>
        <span class="value">
          <span :class="loan.status === 'dikembalikan' ? 'txt-success' : 'txt-warning'">
            {{ loan.status === 'dikembalikan' ? 'Telah Dikembalikan' : 'Masih Dipinjam' }}
          </span>
        </span>
      </div>
      <div class="actions">
        <a href="#" @click.prevent="goBack" class="btn-back">← Kembali</a>
      </div>
    </div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import apiClient from '../../axios.js'

const route = useRoute()
const router = useRouter()
const goBack = () => { router.back() }
const loan = ref(null)

onMounted(async () => {
  try {
    const response = await apiClient.get(`/loans/${route.params.id}`)
    loan.value = response.data.data
  } catch (error) {
    console.error('Gagal mengambil data rinci peminjaman.')
  }
})
</script>

<style scoped>
.detail-container { max-width: 650px; margin: 0 auto; }
.detail-card { background: white; padding: 28px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.detail-row { margin-bottom: 18px; border-bottom: 1px solid #f3f4f6; padding-bottom: 10px; }
.label { display: block; font-size: 11px; color: #888; margin-bottom: 4px; text-transform: uppercase; letter-spacing: 0.05em; }
.value { font-size: 16px; font-weight: 500; color: #333; }
.title-text { font-size: 20px; font-weight: 700; color: #2c3e50; }
.txt-success { color: #111827; font-weight: bold; background: #e6f4ea; padding: 4px 8px; border-radius: 4px; }
.txt-warning { color: #b45309; font-weight: bold; background: #fff4ce; padding: 4px 8px; border-radius: 4px; }
.actions { margin-top: 28px; }
.btn-back { display: inline-block; padding: 10px 18px; background: #e5e7eb; color: #374151; border-radius: 8px; text-decoration: none; font-weight: 600; font-size: 14px; }
</style>