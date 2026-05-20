<template>
  <div class="detail-container">
    <h2>Informasi Akun User</h2>
    <div v-if="user" class="detail-card">
      <div class="detail-row">
        <span class="label">Nama Lengkap</span>
        <span class="value title-text">{{ user.name }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Alamat Email</span>
        <span class="value">{{ user.email }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Level Akses</span>
        <span class="value" style="text-transform: uppercase; font-weight: bold;">{{ user.role }}</span>
      </div>
      <div class="detail-row">
        <span class="label">Bergabung Sejak</span>
        <span class="value">{{ new Date(user.created_at).toLocaleDateString('id-ID') }}</span>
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
const user = ref(null)

onMounted(async () => {
  try {
    const response = await apiClient.get(`/users/${route.params.id}`)
    user.value = response.data.data || response.data
  } catch (error) {
    console.error('Gagal memuat detail user.')
  }
})
</script>

<style scoped>
.detail-container { max-width: 600px; margin: 0 auto; }
.detail-card { background: white; padding: 24px; border-radius: 12px; box-shadow: 0 4px 6px rgba(0,0,0,0.05); }
.detail-row { margin-bottom: 16px; border-bottom: 1px solid #f0f0f0; padding-bottom: 8px; }
.label { display: block; font-size: 11px; color: #888; margin-bottom: 4px; text-transform: uppercase; letter-spacing: 0.05em; }
.value { font-size: 16px; font-weight: 500; color: #333; }
.title-text { font-size: 20px; font-weight: 700; color: #2c3e50; }
.actions { margin-top: 24px; }
.btn-back { display: inline-block; padding: 8px 16px; background: #e5e7eb; color: #374151; border-radius: 8px; text-decoration: none; font-weight: 600; }
</style>