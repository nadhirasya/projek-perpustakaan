<template>
  <div class="detail-container">
    <h2>Detail Informasi Buku</h2>
    <div v-if="book" class="detail-card">
      <div class="detail-row">
        <span class="label">Judul Buku</span>
        <span class="value title-text">{{ book.title }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Kategori</span>
        <span class="value">{{ book.category?.name || 'Umum' }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Penulis</span>
        <span class="value">{{ book.author?.name || 'Anonim' }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Tahun Terbit</span>
        <span class="value">{{ book.year }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Status Ketersediaan</span>
        <span class="value">
          <span :class="book.stock > 0 ? 'txt-success' : 'txt-danger'">
            {{ book.stock > 0 ? `Tersedia (${book.stock} Eks)` : 'Habis / Dipinjam Semuanya' }}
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
const book = ref(null)

onMounted(async () => {
  try {
    const response = await apiClient.get(`/books/${route.params.id}`)
    book.value = response.data.data
  } catch (error) {
    console.error('Gagal mengambil data rinci buku.')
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
.txt-success { color: #111827; font-weight: bold; background: #e6f4ea; padding: 2px 8px; border-radius: 4px; }
.txt-danger { color: #c5221f; font-weight: bold; background: #fce8e6; padding: 2px 8px; border-radius: 4px; }
.actions { margin-top: 28px; }
.btn-back { display: inline-block; padding: 10px 18px; background: #e5e7eb; color: #374151; border-radius: 8px; text-decoration: none; font-weight: 600; font-size: 14px; }
</style>