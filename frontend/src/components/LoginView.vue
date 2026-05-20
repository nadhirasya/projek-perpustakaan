<template>
  <div class="page-wrapper">
    <div class="login-container">
      <div class="login-header">
        <h2>Sistem Perpustakaan</h2>
      </div>
      
      <form @submit.prevent="handleLogin" class="login-form">
        <div class="form-group">
          <label for="email">Email</label>
          <input 
            type="email" 
            id="email" 
            v-model="email" 
            placeholder="Masukkan email Anda" 
            required 
          />
        </div>

        <div class="form-group">
          <label for="password">Password</label>
          <input 
            type="password" 
            id="password" 
            v-model="password" 
            placeholder="Masukkan password Anda" 
            required 
          />
        </div>

        <div v-if="errorMessage" class="error-box">
          {{ errorMessage }}
        </div>

        <button type="submit" :disabled="isLoading" class="btn-submit">
          <span v-if="isLoading" class="loader"></span>
          <span v-else>Login</span>
        </button>

        <div class="register-link-container">
          <p class="register-text">
            Belum punya akun? 
            <router-link to="/register" class="register-link">
              Daftar di sini
            </router-link>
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

const email = ref('')
const password = ref('')
const errorMessage = ref('')
const isLoading = ref(false)

const router = useRouter()

const handleLogin = async () => {
  errorMessage.value = ''
  isLoading.value = true
  try {
    const response = await axios.post('http://localhost:8000/api/auth/login', {
      email: email.value,
      password: password.value
    })
    const data = response.data
    console.log("Isi data dari server:", data)

    // FIX: pakai access_token langsung, tanpa if
    localStorage.setItem('token', data.access_token)
    localStorage.setItem('role', data.user?.role ?? '')

    router.push('/dashboard')

  } catch (error) {
    if (error.response) {
      console.error('Detail Error Server:', error.response)
      errorMessage.value = `Server Error (${error.response.status}): Lihat Console F12`
    } else if (error.request) {
      errorMessage.value = 'Tidak bisa terhubung ke server (Network Error).'
    } else {
      errorMessage.value = error.message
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

.login-container {
  width: 100%;
  max-width: 420px;
  background-color: #ffffff;
  padding: 40px;
  border-radius: 16px;
  box-shadow: 0 10px 25px rgba(0, 0, 0, 0.05);
  margin: 20px;
}

.login-header {
  text-align: center;
  margin-bottom: 30px;
}

.login-header h2 {
  margin: 0;
  color: #2c3e50;
  font-size: 28px;
  font-weight: 700;
}

.login-header p {
  margin: 5px 0 0;
  color: #7f8c8d;
  font-size: 14px;
}

.login-form {
  display: flex;
  flex-direction: column;
  gap: 20px;
}

.form-group {
  display: flex;
  flex-direction: column;
  gap: 8px;
}

.form-group label {
  font-size: 14px;
  font-weight: 600;
  color: #34495e;
}

input {
  padding: 12px 16px;
  font-size: 15px;
  border: 1.5px solid #e0e6ed;
  border-radius: 8px;
  transition: all 0.3s ease;
  background-color: #fafbfc;
  color: #2c3e50;
}

input::placeholder {
  color: #a0aec0;
}

input:focus {
  outline: none;
  border-color: #4CAF50;
  background-color: #ffffff;
  box-shadow: 0 0 0 4px rgba(76, 175, 80, 0.1);
}

.btn-submit {
  margin-top: 10px;
  padding: 14px;
  background: linear-gradient(135deg, #4CAF50, #45a049);
  color: white;
  font-size: 16px;
  font-weight: bold;
  border: none;
  border-radius: 8px;
  cursor: pointer;
  transition: transform 0.2s, box-shadow 0.2s;
  display: flex;
  justify-content: center;
  align-items: center;
}

.btn-submit:hover:not(:disabled) {
  transform: translateY(-2px);
  box-shadow: 0 6px 15px rgba(76, 175, 80, 0.3);
}

.btn-submit:active:not(:disabled) {
  transform: translateY(0);
}

.btn-submit:disabled {
  background: #bdc3c7;
  cursor: not-allowed;
  transform: none;
  box-shadow: none;
}

.error-box {
  background-color: #fee2e2;
  color: #ef4444;
  padding: 12px;
  border-radius: 8px;
  font-size: 14px;
  text-align: center;
  border: 1px solid #fca5a5;
}

.loader {
  border: 3px solid rgba(255,255,255,0.3);
  border-top: 3px solid white;
  border-radius: 50%;
  width: 20px;
  height: 20px;
  animation: spin 1s linear infinite;
}

@keyframes spin {
  0% { transform: rotate(0deg); }
  100% { transform: rotate(360deg); }
}

/* Tambahan Styling untuk Link Register */
.register-link-container {
  text-align: center;
  margin-top: 10px;
}

.register-text {
  font-size: 14px;
  color: #7f8c8d;
  margin: 0;
}

.register-link {
  color: #4CAF50;
  font-weight: 600;
  text-decoration: none;
  transition: color 0.2s ease;
}

.register-link:hover {
  color: #45a049;
  text-decoration: underline;
}
</style>