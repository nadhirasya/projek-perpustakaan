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
          <label for="role">Hak Akses (Role)</label>
          <select id="role" v-model="form.role" required>
            <option value="anggota">Anggota (Mahasiswa)</option>
            <option value="pustakawan">Pustakawan (Staff)</option>
            <option value="admin">Administrator</option>
          </select>
        </div>

        <div v-if="errorMessage" class="error-box">
          {{ errorMessage }}
        </div>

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
const isLoading = ref(false)

const form = ref({
  name: '',
  email: '',
  password: '',
  role: 'anggota'
})

const handleRegister = async () => {
  errorMessage.value = ''
  isLoading.value = true
  try {
    await axios.post('http://localhost:8000/api/auth/register', form.value)
    alert('Registrasi berhasil! Silakan login.')
    router.push('/login')
  } catch (error) {
    if (error.response && error.response.data) {
      errorMessage.value = error.response.data.message || 'Gagal mendaftar. Email mungkin sudah digunakan.'
    } else {
      errorMessage.value = 'Tidak dapat terhubung ke server backend.'
    }
  } finally {
    isLoading.value = false
  }
}
</script>

<style scoped>
.page-wrapper {
  min-height: 100vh;
  display: flex;
  align-items: center;
  justify-content: center;
  background: linear-gradient(135deg, #f5f7fa 0%, #e4e8f0 100%);
  font-family: 'Segoe UI', Tahoma, Geneva, Verdana, sans-serif;
}
.register-container {
  width: 100%; max-width: 440px; background-color: #ffffff; padding: 40px; border-radius: 16px; box-shadow: 0 10px 25px rgba(0, 0, 0, 0.05);
}
.register-header { text-align: center; margin-bottom: 25px; }
.register-header h2 { margin: 0; color: #2c3e50; font-size: 26px; font-weight: 700; }
.register-header p { margin: 5px 0 0; color: #7f8c8d; font-size: 13px; }
.register-form { display: flex; flex-direction: column; gap: 18px; }
.form-group { display: flex; flex-direction: column; gap: 6px; }
.form-group label { font-size: 13px; font-weight: 600; color: #34495e; }
input, select { padding: 12px 14px; font-size: 14px; border: 1.5px solid #e0e6ed; border-radius: 8px; background-color: #fafbfc; }
input:focus, select:focus { outline: none; border-color: #4CAF50; background-color: #ffffff; box-shadow: 0 0 0 4px rgba(76, 175, 80, 0.1); }
.btn-submit {
  margin-top: 10px; padding: 14px; background: linear-gradient(135deg, #4CAF50, #45a049); color: white; font-size: 15px; font-weight: bold; border: none; border-radius: 8px; cursor: pointer; display: flex; justify-content: center; align-items: center;
}
.btn-submit:hover:not(:disabled) { transform: translateY(-2px); box-shadow: 0 6px 15px rgba(76, 175, 80, 0.3); }
.btn-submit:disabled { background: #bdc3c7; cursor: not-allowed; }
.error-box { background-color: #fee2e2; color: #ef4444; padding: 10px; border-radius: 8px; font-size: 13px; text-align: center; border: 1px solid #fca5a5; }
.login-link-container { text-align: center; margin-top: 5px; }
.login-text { font-size: 13px; color: #7f8c8d; }
.login-link { color: #4CAF50; font-weight: 600; text-decoration: none; }
.login-link:hover { text-decoration: underline; }
.loader { border: 3px solid rgba(255,255,255,0.3); border-top: 3px solid white; border-radius: 50%; width: 18px; height: 18px; animation: spin 1s linear infinite; }
@keyframes spin { 0% { transform: rotate(0deg); } 100% { transform: rotate(360deg); } }
</style>