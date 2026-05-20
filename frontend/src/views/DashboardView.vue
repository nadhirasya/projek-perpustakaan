<template>
  <div class="dashboard-container">
    <div class="topbar">
      <h1>Sistem Perpustakaan</h1>
      <button @click="handleLogout" class="logout-btn">
        <span>Logout</span>
      </button>
    </div>

    <div class="welcome-card">
      <div class="avatar">{{ avatarInitial }}</div>
      <div class="welcome-text">
        <p class="welcome-name">Selamat datang kembali!</p>
        <p class="welcome-sub">Berhasil login ke sistem perpustakaan.</p>
        <span class="role-badge">{{ userRole }}</span>
      </div>
    </div>

    <div class="stats-container">
      <div class="stat-card">
        <p class="stat-label">Total Buku</p>
        <p class="stat-val">{{ totalBooks }}</p>
      </div>
      <div class="stat-card">
        <p class="stat-label">Total Peminjaman</p>
        <p class="stat-val">{{ totalLoans }}</p>
      </div>
      <div class="stat-card">
        <p class="stat-label">Total User</p>
        <p class="stat-val">{{ totalUsers }}</p>
      </div>
    </div>

    <p class="section-title">Menu</p>
    <div class="menu-container">
      
      <router-link v-if="userRole === 'admin' || userRole === 'pustakawan'" to="/member-profiles" class="menu-card">
        <div class="menu-icon">👤</div>
        <div>
          <p class="menu-label">Kelola Member</p>
          <p class="menu-desc">Lihat &amp; kelola profil anggota</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>
      
      <router-link to="/loans" class="menu-card">
        <div class="menu-icon">📚</div>
        <div>
          <p class="menu-label">Data Peminjaman</p>
          <p class="menu-desc">Transaksi pinjam buku</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>

      <router-link v-if="userRole === 'admin' || userRole === 'pustakawan'" to="/authors" class="menu-card">
        <div class="menu-icon">✍️</div>
        <div>
          <p class="menu-label">Kelola Penulis</p>
          <p class="menu-desc">Data profil penulis buku</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>
      
      <router-link v-if="userRole === 'admin' || userRole === 'pustakawan'" to="/categories" class="menu-card">
        <div class="menu-icon">🏷️</div>
        <div>
          <p class="menu-label">Kelola Kategori</p>
          <p class="menu-desc">Klasifikasi genre buku</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>

      <router-link to="/books" class="menu-card">
        <div class="menu-icon">📖</div>
        <div>
          <p class="menu-label">Katalog Buku</p>
          <p class="menu-desc">Koleksi buku perpustakaan</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>

      <router-link v-if="userRole === 'admin'" to="/users" class="menu-card">
        <div class="menu-icon">👥</div>
        <div>
          <p class="menu-label">Kelola Akun User</p>
          <p class="menu-desc">Pengaturan akses sistem</p>
        </div>
        <span class="menu-arrow">›</span>
      </router-link>

    </div>
  </div>
</template>

<script setup>
import { ref, computed, onMounted } from 'vue'
import { useRouter } from 'vue-router'
import apiClient from '../axios.js'

const router = useRouter()
const userRole = computed(() => localStorage.getItem('role') || 'user')
const avatarInitial = computed(() => {
  const name = localStorage.getItem('name') || 'U'
  return name.charAt(0).toUpperCase()
})

const totalBooks = ref(0)
const totalLoans = ref(0)
const totalUsers = ref(0)

const fetchStats = async () => {
  try {
    const [resBooks, resLoans, resUsers] = await Promise.all([
      apiClient.get('/books'),
      apiClient.get('/loans'),
      apiClient.get('/users')
    ])
    totalBooks.value = resBooks.data.data?.length || resBooks.data?.length || 0
    totalLoans.value = resLoans.data.data?.length || resLoans.data?.length || 0
    totalUsers.value = resUsers.data.data?.length || resUsers.data?.length || 0
  } catch (error) {
    console.error("Gagal memuat statistik", error)
  }
}

onMounted(() => {
  fetchStats()
})

const handleLogout = async () => {
  try {
    await apiClient.post('/auth/logout')
  } catch (e) { /* tetap logout meski error */ }
  localStorage.removeItem('token')
  localStorage.removeItem('role')
  localStorage.removeItem('name')
  router.push('/login')
}
</script>

<style scoped>
.dashboard-container { padding: 36px; background: #f4f6f9; min-height: 100vh; font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif; }
.topbar { display: flex; align-items: center; justify-content: space-between; margin-bottom: 28px; }
.topbar h1 { font-size: 22px; font-weight: 600; color: #2c3e50; }
.logout-btn { padding: 8px 18px; background: transparent; border: 1.5px solid #e0e6ed; border-radius: 8px; font-size: 14px; color: #7f8c8d; cursor: pointer; }
.logout-btn:hover { border-color: #e74c3c; color: #e74c3c; }
.welcome-card { background: white; border: 1px solid #e0e6ed; border-radius: 16px; padding: 24px 28px; margin-bottom: 24px; display: flex; align-items: center; gap: 16px; }
.avatar { width: 48px; height: 48px; border-radius: 50%; background: #d1fae5; display: flex; align-items: center; justify-content: center; font-size: 20px; font-weight: 700; color: #059669; flex-shrink: 0; }
.welcome-name { font-size: 16px; font-weight: 600; color: #2c3e50; }
.welcome-sub { font-size: 14px; color: #7f8c8d; margin-top: 2px; }
.role-badge { display: inline-block; margin-top: 6px; padding: 3px 10px; border-radius: 8px; font-size: 12px; background: #d1fae5; color: #065f46; text-transform: uppercase; }
.stats-container { display: grid; grid-template-columns: repeat(3, 1fr); gap: 16px; margin-bottom: 24px; }
.stat-card { background: #f0f4f8; border-radius: 12px; padding: 20px; text-align: center; }
.stat-label { font-size: 13px; color: #7f8c8d; margin-bottom: 8px; }
.stat-val { font-size: 28px; font-weight: 700; color: #2c3e50; }
.section-title { font-size: 13px; font-weight: 600; color: #7f8c8d; text-transform: uppercase; letter-spacing: 0.05em; margin-bottom: 12px; }
.menu-container { display: grid; grid-template-columns: repeat(auto-fit, minmax(280px, 1fr)); gap: 14px; }
.menu-card { background: white; border: 1px solid #e0e6ed; border-radius: 16px; padding: 20px; display: flex; align-items: center; gap: 14px; text-decoration: none; transition: border-color 0.2s; }
.menu-card:hover { border-color: #4CAF50; }
.menu-icon { width: 40px; height: 40px; border-radius: 10px; background: #d1fae5; display: flex; align-items: center; justify-content: center; font-size: 20px; flex-shrink: 0; }
.menu-label { font-size: 15px; font-weight: 600; color: #2c3e50; }
.menu-desc { font-size: 13px; color: #7f8c8d; margin-top: 2px; }
.menu-arrow { margin-left: auto; font-size: 22px; color: #bdc3c7; }
</style>