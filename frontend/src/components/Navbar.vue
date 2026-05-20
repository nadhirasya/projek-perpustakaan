<template>
  <nav class="glass-navbar">
    <div class="nav-container">
      <div class="brand">
        <span class="brand-text">Sistem Perpustakaan</span>
      </div>
      
      <div class="nav-links">
        <router-link to="/dashboard" class="nav-item" active-class="active">Dashboard</router-link>
        <router-link to="/authors" class="nav-item" active-class="active">Penulis</router-link>
        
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
const userRole = ref(localStorage.getItem('role') || 'Guest')

const handleLogout = () => {
  if (confirm('Yakin ingin keluar dari sistem?')) {
    // Hapus kunci dari browser
    localStorage.removeItem('token')
    localStorage.removeItem('role')
    
    // Lempar balik ke halaman login
    router.push('/login')
  }
}
</script>

<style scoped>
.glass-navbar {
  background: rgba(255, 255, 255, 0.8);
  backdrop-filter: blur(12px);
  -webkit-backdrop-filter: blur(12px);
  border-bottom: 1px solid rgba(0, 0, 0, 0.05);
  position: sticky;
  top: 0;
  z-index: 100;
  padding: 12px 0;
}

.nav-container {
  max-width: 1200px;
  margin: 0 auto;
  display: flex;
  justify-content: space-between;
  align-items: center;
  padding: 0 20px;
}

.brand-text {
  font-size: 18px;
  font-weight: 600;
  color: #1d1d1f;
  letter-spacing: -0.5px;
}

.nav-links {
  display: flex;
  gap: 24px;
}

.nav-item {
  text-decoration: none;
  color: #515154;
  font-size: 14px;
  font-weight: 500;
  padding: 6px 12px;
  border-radius: 16px;
  transition: all 0.2s ease;
}

.nav-item:hover {
  color: #1d1d1f;
  background: rgba(0, 0, 0, 0.04);
}

.nav-item.active {
  color: #1d1d1f;
  background: rgba(0, 0, 0, 0.08);
  font-weight: 600;
}

.nav-actions {
  display: flex;
  align-items: center;
  gap: 16px;
}

.role-badge {
  font-size: 12px;
  text-transform: uppercase;
  letter-spacing: 0.5px;
  background: #f5f5f7;
  padding: 4px 10px;
  border-radius: 12px;
  color: #86868b;
  font-weight: 600;
}

.btn-logout {
  background: #ef4444;
  color: white;
  border: none;
  padding: 6px 14px;
  border-radius: 16px;
  font-size: 13px;
  font-weight: 500;
  cursor: pointer;
  transition: background 0.2s ease;
}

.btn-logout:hover {
  background: #dc2626;
}
</style>