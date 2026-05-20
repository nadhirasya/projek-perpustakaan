<template>
  <nav class="glass-navbar">
    <div class="nav-container">
      <div class="brand">
        <span class="brand-text">Sistem Perpustakaan</span>
      </div>

      <div class="nav-links">
        <router-link to="/dashboard" class="nav-item" active-class="active">Dashboard</router-link>

        <!-- Semua role bisa lihat menu ini -->
        <router-link to="/books" class="nav-item" active-class="active">Buku</router-link>
        <router-link to="/authors" class="nav-item" active-class="active">Penulis</router-link>
        <router-link to="/categories" class="nav-item" active-class="active">Kategori</router-link>

        <!-- Hanya admin & pustakawan yang bisa lihat Loans -->
        <router-link
          v-if="userRole === 'admin' || userRole === 'pustakawan'"
          to="/loans"
          class="nav-item"
          active-class="active"
        >Peminjaman</router-link>

        <!-- Hanya admin & pustakawan yang bisa lihat Member Profiles -->
        <router-link
          v-if="userRole === 'admin' || userRole === 'pustakawan'"
          to="/member-profiles"
          class="nav-item"
          active-class="active"
        >Profil Member</router-link>

        <!-- Hanya admin yang bisa kelola Users -->
        <router-link
          v-if="userRole === 'admin'"
          to="/users"
          class="nav-item"
          active-class="active"
        >Kelola User</router-link>
      </div>

      <div class="nav-actions">
        <div class="role-badge">{{ userRole }}</div>
        <button @click="handleLogout" class="btn-logout">Logout</button>
      </div>
    </div>
  </nav>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'

const router = useRouter()
const userRole = ref(localStorage.getItem('role') || 'user')

const handleLogout = () => {
  if (confirm('Yakin ingin keluar dari sistem?')) {
    localStorage.removeItem('token')
    localStorage.removeItem('role')
    localStorage.removeItem('name')
    router.push('/login')
  }
}
</script>

<style scoped>
.glass-navbar {
  background: rgba(255,255,255,0.9);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border-bottom: 1px solid rgba(0,0,0,0.05);
  position: sticky; top: 0; z-index: 100; padding: 12px 0;
}
.nav-container {
  max-width: 1200px; margin: 0 auto;
  display: flex; justify-content: space-between; align-items: center; padding: 0 24px;
}
.brand-text { font-size: 18px; font-weight: 700; color: #2c3e50; }
.nav-links { display: flex; gap: 4px; flex-wrap: wrap; }
.nav-item {
  text-decoration: none; color: #515154; font-size: 14px; font-weight: 500;
  padding: 6px 12px; border-radius: 16px; transition: all 0.2s ease;
}
.nav-item:hover { color: #1d1d1f; background: rgba(0,0,0,0.04); }
.nav-item.active { color: #2c3e50; background: #d1fae5; font-weight: 600; }
.nav-actions { display: flex; align-items: center; gap: 12px; }
.role-badge {
  font-size: 12px; text-transform: uppercase; letter-spacing: 0.5px;
  background: #f0f4f8; padding: 4px 10px; border-radius: 12px;
  color: #4CAF50; font-weight: 600; border: 1px solid #d1fae5;
}
.btn-logout {
  background: #ef4444; color: white; border: none; padding: 6px 14px;
  border-radius: 16px; font-size: 13px; font-weight: 500; cursor: pointer; transition: background 0.2s;
}
.btn-logout:hover { background: #dc2626; }
</style>