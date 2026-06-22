import axios from 'axios'

// Base URL proxied through Vite to http://localhost:8080 (see vite.config.js)
const axiosInstance = axios.create({
  baseURL: '/api',
  headers: { 'Content-Type': 'application/json' },
  timeout: 10000,
})

// TODO: Add request interceptor here for auth token when JWT is implemented
// TODO: Add response interceptor here for global error handling

export default axiosInstance
