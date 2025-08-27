import React, { useState } from 'react'
import { TextField, Button, Stack, Typography } from '@mui/material'
import { useAuth } from '../state/AuthContext'
import { useNavigate } from 'react-router-dom'

export default function Register(){
  const [username, setU] = useState('')
  const [password, setP] = useState('')
  const [email, setE] = useState('')
  const { register } = useAuth()
  const nav = useNavigate()

  const submit = async () => { await register(username, password, email); nav('/') }
  return <Stack spacing={2} maxWidth={360}>
    <Typography variant="h5">Register</Typography>
    <TextField label="Username" value={username} onChange={e=>setU(e.target.value)} />
    <TextField label="Email" value={email} onChange={e=>setE(e.target.value)} />
    <TextField label="Password" type="password" value={password} onChange={e=>setP(e.target.value)} />
    <Button variant="contained" onClick={submit}>Create account</Button>
  </Stack>
}
