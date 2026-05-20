<template>
  <div class="page-wrapper">
    <div class="register-container">
      <div class="register-header">
        <h2>Daftar Akun Baru</h2>
        <p>Sistem Perpustakaan Digital</p>
      </div>

      <form @submit.prevent="handleRegister" class="register-form">
        <div class="form-group">
          <label for="name">Nama Lengkap</label>
          <input type="text" id="name" v-model="form.name" placeholder="Masukkan nama lengkap Anda" required />
        </div>

        <div class="form-group">
          <label for="email">Email</label>
          <input type="email" id="email" v-model="form.email" placeholder="Masukkan alamat email" required />
        </div>

        <div class="form-group">
          <label for="password">Password</label>
          <input type="password" id="password" v-model="form.password" placeholder="Minimal 6 karakter" required />
        </div>

        <div class="form-group">
          <label for="password_confirmation">Konfirmasi Password</label>
          <input
            type="password"
            id="password_confirmation"
            v-model="form.password_confirmation"
            placeholder="Ulangi password Anda"
            required
          />
        </div>

        <div class="form-group">
          <label for="role">Hak Akses (Role)</label>
          <select id="role" v-model="form.role" required>
            <option value="user">User (Anggota)</option>
            <option value="pustakawan">Pustakawan</option>
            <option value="admin">Administrator</option>
          </select>
        </div>

        <div v-if="errorMessage" class="error-box">{{ errorMessage }}</div>
        <div v-if="successMessage" class="success-box">{{ successMessage }}</div>

        <button type="submit" :disabled="isLoading" class="btn-submit">
          <span v-if="isLoading" class="loader"></span>
          <span v-else>Registrasi Akun</span>
        </button>

        <div class="login-link-container">
          <p class="login-text">
            Sudah punya akun?
            <router-link to="/login" class="login-link">Login di sini</router-link>
          </p>
        </div>
      </form>
    </div>
  </div>
</template>

<script setup>
import { ref } from 'vue'
import { useRouter } from 'vue-router'
import axios from 'axios'

const router = useRouter()
const errorMessage = ref('')
const successMessage = ref('')
const isLoading = ref(false)

const form = ref({
  name: '',
  email: '',
  password: '',
  password_confirmation: '',
  role: 'user'
})

const handleRegister = async () => {
  errorMessage.value = ''
  successMessage.value = ''

  // Validasi client-side: password harus cocok
  if (form.value.password !== form.value.password_confirmation) {
    errorMessage.value = 'Password dan konfirmasi password tidak cocok!'
    return
  }

  isLoading.value = true
  try {
    await axios.post('http://localhost:8000/api/auth/register', {
      name: form.value.name,
      email: form.value.email,
      password: form.value.password,
      password_confirmation: form.value.password_confirmation,
      role: form.value.role
    })
    successMessage.value = 'Registrasi berhasil! Mengarahkan ke halaman login...'
    setTimeout(() => router.push('/login'), 1500)
  } catch (error) {
    if (error.response?.data?.errors) {
      errorMessage.value = Object.values(error.response.data.errors).flat().join(', ')
    } else {
      errorMessage.value = error.response?.data?.message || 'Gagal mendaftar. Email mungkin sudah digunakan.'
    }
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped>
.page-wrapper {
  min-height: 100vh; display: flex; align-items: center; justify-content: center;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e8f0 100%);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}
.register-container {
  width: 100%; max-width: 440px; background-color: #ffffff; padding: 40px;
  border-radius: 16px; box-shadow: 0 10px 25px rgba(0,0,0,0.05); margin: 20px;
}
.register-header { text-align: center; margin-bottom: 25px; }
.register-header h2 { margin: 0; color: #2c3e50; font-size: 26px; font-weight: 700; }
.register-header p { margin: 5px 0 0; color: #7f8c8d; font-size: 13px; }
.register-form { display: flex; flex-direction: column; gap: 16px; }
.form-group { display: flex; flex-direction: column; gap: 6px; }
.form-group label { font-size: 13px; font-weight: 600; color: #34495e; }
input, select {
  padding: 12px 14px; font-size: 14px; border: 1.5px solid #e0e6ed;
  border-radius: 8px; background-color: #fafbfc; color: #2c3e50; font-family: inherit;
}
input:focus, select:focus {
  outline: none; border-color: #4CAF50; background-color: #ffffff;
  box-shadow: 0 0 0 4px rgba(76,175,80,0.1);
}
.btn-submit {
  margin-top: 4px; padding: 14px;
  background: linear-gradient(135deg, #4CAF50, #45a049);
  color: white; font-size: 15px; font-weight: bold; border: none;
  border-radius: 8px; cursor: pointer; display: flex; justify-content: center; align-items: center;
  transition: transform 0.2s;
}
.btn-submit:hover:not(:disabled) { transform: translateY(-2px); box-shadow: 0 6px 15px rgba(76,175,80,0.3); }
.btn-submit:disabled { background: #bdc3c7; cursor: not-allowed; }
.error-box { background: #fee2e2; color: #ef4444; padding: 10px; border-radius: 8px; font-size: 13px; text-align: center; }
.success-box { background: #d1fae5; color: #059669; padding: 10px; border-radius: 8px; font-size: 13px; text-align: center; }
.login-link-container { text-align: center; }
.login-text { font-size: 13px; color: #7f8c8d; margin: 0; }
.login-link { color: #4CAF50; font-weight: 600; text-decoration: none; }
.login-link:hover { text-decoration: underline; }
.loader { border: 3px solid rgba(255,255,255,0.3); border-top: 3px solid white; border-radius: 50%; width: 18px; height: 18px; animation: spin 1s linear infinite; }
@keyframes spin { 0% { transform: rotate(0deg); } 100% { transform: rotate(360deg); } }
</style>