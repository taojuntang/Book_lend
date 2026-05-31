// 权限控制工具
export const getToken = () => {
  return localStorage.getItem('token')
}

export const setToken = (token) => {
  localStorage.setItem('token', token)
}

export const removeToken = () => {
  localStorage.removeItem('token')
}

export const removeUserInfo = () => {
  localStorage.removeItem('userInfo')
}

export const logout = () => {
  removeToken()
  removeUserInfo()
}

export const getUserInfo = () => {
  const info = localStorage.getItem('userInfo')
  return info ? JSON.parse(info) : null
}

export const setUserInfo = (info) => {
  localStorage.setItem('userInfo', JSON.stringify(info))
}

export const isAdmin = () => {
  const user = getUserInfo()
  return user && user.role === 1
}