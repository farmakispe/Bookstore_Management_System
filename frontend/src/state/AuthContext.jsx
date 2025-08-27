import React, { createContext, useContext, useState } from 'react'
import api from '../lib/api'

const Ctx = createContext(null)
export function AuthProvider({children}){
  const [user, setUser] = useState(() => {
    const u = localStorage.getItem('user')
    return u ? JSON.parse(u) : null
  })
  const login = async (username, password) => {
    const { data } = await api.post('/auth/login', { username, password })
    localStorage.setItem('token', data.token)
    localStorage.setItem('user', JSON.stringify({ username: data.username, role: data.role }))
    setUser({ username: data.username, role: data.role })
  }
  const register = async (username, password, email) => {
    const { data } = await api.post('/auth/register', { username, password, email })
    localStorage.setItem('token', data.token)
    localStorage.setItem('user', JSON.stringify({ username: data.username, role: data.role }))
    setUser({ username: data.username, role: data.role })
  }
  const logout = () => { localStorage.clear(); setUser(null); }
  return <Ctx.Provider value={{user, login, register, logout}}>{children}</Ctx.Provider>
}
export const useAuth = () => useContext(Ctx)
