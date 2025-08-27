import React, { useEffect, useState } from 'react'
import api from '../lib/api'
import { TextField, Button, Stack, Typography } from '@mui/material'

export default function AdminBooks(){
  const [books, setBooks] = useState([])
  const [form, setForm] = useState({ title:'', price:0, stock:0, description:'' })

  const load = async () => { const { data } = await api.get('/books'); setBooks(data) }
  useEffect(()=>{ load() }, [])

  const create = async () => {
    const { data } = await api.post('/admin/books', form)
    setForm({ title:'', price:0, stock:0, description:'' })
    load()
  }
  const del = async (id) => { await api.delete(`/admin/books/${id}`); load() }

  return <Stack spacing={2}>
    <Typography variant="h5">Admin - Books</Typography>

    <Stack direction="row" spacing={1}>
      <TextField label="Title" value={form.title} onChange={e=>setForm({...form, title:e.target.value})} />
      <TextField label="Price" type="number" value={form.price} onChange={e=>setForm({...form, price:+e.target.value})} />
      <TextField label="Stock" type="number" value={form.stock} onChange={e=>setForm({...form, stock:+e.target.value})} />
      <Button variant="contained" onClick={create}>Create</Button>
    </Stack>

    {books.map(b => (
      <div key={b.id} style={{display:'flex', justifyContent:'space-between'}}>
        <div>{b.title} — {b.price} € — stock:{b.stock}</div>
        <div><Button onClick={()=>del(b.id)}>Delete</Button></div>
      </div>
    ))}
  </Stack>
}
