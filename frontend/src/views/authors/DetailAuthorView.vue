<template>
  <div class="detail-container">
    <h2>Informasi Detail Penulis</h2>
    <div v-if="author" class="card">
      <div class="row">
        <span class="label">ID Registrasi</span>
        <span class="value">#{{ author.id }}</span>
      </div>
      <div class="row">
        <span class="label">Nama Lengkap</span>
        <span class="value"><strong>{{ author.name }}</strong></span>
      </div>
      <div class="row">
        <span class="label">Biografi</span>
        <span class="value bio-text">{{ author.bio || 'Tidak ada keterangan biografi.' }}</span>
      </div>
      <div class="row">
        <span class="label">Daftar Buku Terkait</span>
        <span class="value">
          <ul v-if="author.books && author.books.length > 0">
            <li v-for="book in author.books" :key="book.id">{{ book.title }}</li>
          </ul>
          <p v-else style="color: #7f8c8d; margin: 0; font-size: 14px;">Belum ada buku yang terhubung dengan penulis ini.</p>
        </span>
      </div>
      <button @click="back" class="btn-back">Kembali ke Daftar</button>
    </div>
    <div v-else class="loading">Memuat data dari server...</div>
  </div>
</template>

<script setup>
import { ref, onMounted } from 'vue'
import { useRoute, useRouter } from 'vue-router'
import api from '../../axios.js'

const route = useRoute()
const router = useRouter()
const author = ref(null)

onMounted(async () => {
  try {
    const response = await api.get(`/authors/${route.params.id}`)
    author.value = response.data.data
  } catch (error) {
    alert('Gagal mengambil data penulis atau data tidak ditemukan.')
    router.push('/authors')
  }
})

const back = () => router.push('/authors')
</script>

<style scoped>
.detail-container { max-width: 650px; padding: 30px; background: white; border-radius: 12px; box-shadow: 0 4px 20px rgba(0,0,0,0.05); margin: 40px auto; }
.card { display: flex; flex-direction: column; gap: 20px; margin-top: 20px; }
.row { display: flex; flex-direction: column; gap: 4px; padding-bottom: 15px; border-bottom: 1px solid #f1f2f6; }
.label { font-size: 12px; color: #95a5a6; text-transform: uppercase; font-weight: bold; letter-spacing: 0.5px; }
.value { font-size: 16px; color: #2c3e50; }
.bio-text { line-height: 1.6; }
.btn-back { margin-top: 10px; padding: 12px; background: #007bff; color: white; border: none; border-radius: 8px; font-weight: bold; cursor: pointer; }
.loading { text-align: center; color: #7f8c8d; padding: 40px; }
</style>