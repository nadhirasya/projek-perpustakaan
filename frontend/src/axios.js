import axios from 'axios';
import router from './router';

const apiClient = axios.create({
  baseURL: 'http://localhost:8000/api', 
  headers: {
    'Content-Type': 'application/json',
    'Accept': 'application/json'
  }
});

apiClient.interceptors.request.use(
  (config) => {
    const token = localStorage.getItem('token');
    if (token) {
      config.headers.Authorization = `Bearer ${token}`;
    }
    return config;
  },
  (error) => {
    return Promise.reject(error);
  }
);

apiClient.interceptors.response.use(
  (response) => {
    if (response.data) {
      if (response.data.user && response.data.user.role) {
        localStorage.setItem('role', response.data.user.role);
      } 
      else if (response.data.role) {
        localStorage.setItem('role', response.data.role);
      }
    }
    return response;
  },
  (error) => {
    if (error.response && error.response.status === 401) {
      localStorage.removeItem('token');
      localStorage.removeItem('role');
      router.push('/login');
    }
    return Promise.reject(error);
  }
);

export default apiClient;