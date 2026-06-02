import axios from 'axios'

const BASE_URL = 'http://localhost:8080/api/auth'

export const authApi = {
  login: (data) => {
    return axios.post(`${BASE_URL}/login`, data)
  },
  
  register: (data) => {
    return axios.post(`${BASE_URL}/register`, data)
  },
  
  verifyUser: (data) => {
    return axios.post(`${BASE_URL}/verify-user`, data)
  },
  
  resetPassword: (data) => {
    return axios.post(`${BASE_URL}/reset-password`, data)
  }
}