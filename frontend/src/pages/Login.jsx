import React, { useState } from 'react'
import { TextField, Button, Stack, Typography } from '@mui/material'
import { useAuth } from '../state/AuthContext'
import { useNavigate } from 'react-router-dom'

export default function Login(){
  const [username, setU] = useState('')
  const [password, setP] = useState('')
  const [error, setError] = useState('')
  const { login } = useAuth()
  const nav = useNavigate()

  const submit = async () => {
    try { await login(username, password); nav('/') } catch(e){ setError('Login failed') }
  }
  return <Stack spacing={2} maxWidth={360}>
    <Typography variant="h5">Login</Typography>
    <TextField label="Username" value={username} onChange={e=>setU(e.target.value)} />
    <TextField label="Password" type="password" value={password} onChange={e=>setP(e.target.value)} />
    {error && <Typography color="error">{error}</Typography>}
    <Button variant="contained" onClick={submit}>Login</Button>
  </Stack>
}
